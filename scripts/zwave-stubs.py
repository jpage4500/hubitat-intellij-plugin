#!/usr/bin/env python3
"""
Generates the Z-Wave command class stubs (src/stubs/java) from Groovy stubs scraped from Hubitat's docs
(https://docs2.hubitat.com/developer/driver/zwave-classes): one folder per command class version, each with a
Commands.groovy holding its command classes, eg: hubitat/zwave/commands/batteryv1/Commands.groovy

    python3 scripts/zwave-stubs.py <dir with batteryv1/, switchmultilevelv3/, ..>

Writes, replacing what was there:
- src/stubs/java/hubitat/zwave/commands/<package>/<Class>.java: the command, extending hubitat.zwave.Command,
  its fields public (cmd.batteryLevel)
- src/stubs/java/com/jpage4500/hubitat/stubs/zwave/<Name>.java: what zwave.batteryV1 returns, a factory method
  per command: zwave.batteryV1.batteryGet(). Not a Hubitat class, so it lives with the plugin's API classes
- src/stubs/java/hubitat/zwave/Zwave.java: the zwave object, a field per command class version

The docs have some mistakes, fixed here: a list of bytes shows as a List of the class's own type
(List<AssociationReport> nodeId), and some types are lower case (short, map).
"""
import os
import re
import shutil
import sys

ROOT = os.path.join(os.path.dirname(os.path.abspath(__file__)), "..", "src", "stubs", "java")
COMMANDS_DIR = os.path.join(ROOT, "hubitat", "zwave", "commands")
FACTORY_DIR = os.path.join(ROOT, "com", "jpage4500", "hubitat", "stubs", "zwave")
FACTORY_PACKAGE = "com.jpage4500.hubitat.stubs.zwave"

CLASS_RE = re.compile(r"^class\s+([A-Za-z0-9_]+)\s*\{\s*$")
FIELD_RE = re.compile(r"^(static\s+)?(?:final\s+)?([A-Za-z][A-Za-z0-9_<>]*)\s+([A-Za-z_][A-Za-z0-9_]*)(?:\s*=\s*(.+))?$")
TYPES = {"short": "Short", "boolean": "Boolean", "map": "Map<String, Object>", "Map": "Map<String, Object>",
         "int": "Integer", "long": "Long"}

# commands that wrap another one: cmd.encapsulatedCommand(versions), zwave.xxx.yyyEncap(..).encapsulate(cmd)
EXTRA_WORDS = {"Grp", "Info", "Content", "Directory", "Md", "Climate", "Control", "Schedule", "Dcp", "Config",
               "Monitor", "Tbl", "Mtp", "Window", "Covering", "Rate", "Silence", "Alarm", "Sound", "Switch", "Tariff",
               "Transport", "Service"}
ENCAPSULATING = {"MultiChannelCmdEncap", "MultiInstanceCmdEncap", "SecurityMessageEncapsulation", "SupervisionGet"}


def parse_package(path):
    """{class name: [(static, type, name, value)]} of one Commands.groovy, in file order"""
    classes = {}
    fields = None
    with open(path, encoding="utf-8") as f:
        for line in f:
            line = line.strip()
            if not line or line.startswith("package ") or line.startswith("//"):
                continue
            m = CLASS_RE.match(line)
            if m:
                fields = classes.setdefault(m.group(1), [])
                continue
            if line == "}" or fields is None or "(" in line:
                # getPayload() / format() come from Command
                continue
            m = FIELD_RE.match(line)
            if not m:
                print(f"{path}: skipped: {line}", file=sys.stderr)
                continue
            fields.append((bool(m.group(1)), m.group(2), m.group(3), m.group(4)))
    return classes


def java_type(groovy_type, own_classes):
    m = re.match(r"^List<(\w+)>$", groovy_type)
    if m:
        item = m.group(1)
        if item in own_classes or item[0].islower():
            item = "Short"
        return f"List<{item}>"
    return TYPES.get(groovy_type, groovy_type)


def java_value(java_type_name, value):
    value = value.strip()
    if java_type_name == "Long" and re.match(r"^-?(0x[0-9A-Fa-f]+|\d+)$", value):
        return value + "L"
    return value


def words(name):
    """CamelCase words: SwitchMultilevelGet -> Switch, Multilevel, Get; Crc16Encap -> Crc16, Encap"""
    return re.findall(r"[A-Z][a-z0-9]*", name)


def property_name(package, vocabulary):
    """
    zwave.<property>: the package's name in camelCase (switchmultilevelv3 -> switchMultilevelV3), split using the
    words of the class names
    """
    m = re.match(r"^([a-z0-9]+?)v(\d+)$", package)
    base, version = (m.group(1), m.group(2)) if m else (package, "")
    # fewest words that spell the package name
    best = [None] * (len(base) + 1)
    best[0] = []
    for i in range(len(base)):
        if best[i] is None:
            continue
        for word in vocabulary:
            if base.startswith(word.lower(), i):
                j = i + len(word)
                if best[j] is None or len(best[j]) > len(best[i]) + 1:
                    best[j] = best[i] + [word]
    parts = best[len(base)]
    name = "".join(parts) if parts else base.capitalize()
    name = name[0].lower() + name[1:]
    return name + ("V" + version if version else "")


def write(path, text):
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with open(path, "w", encoding="utf-8") as f:
        f.write(text)


def command_class(package, name, fields, own_classes):
    imports = set()
    body = []
    for static, groovy_type, field, value in fields:
        t = java_type(groovy_type, own_classes)
        if t.startswith("List<"):
            imports.add("java.util.List")
        if t.startswith("Map<"):
            imports.add("java.util.Map")
        for big in ("BigInteger", "BigDecimal"):
            if re.search(r"\b" + big + r"\b", t):
                imports.add("java.math." + big)
        if static:
            body.append(f"    public static final {t} {field} = {java_value(t, value)};")
        else:
            body.append(f"    public {t} {field};")
    if name in ENCAPSULATING:
        imports.add("java.util.Map")
        body.append("")
        body.append("    /** the command inside, parsed with these command class versions: [0x20: 1, 0x25: 1] */")
        body.append("    public Command encapsulatedCommand(Map<Integer, Integer> commandClassVersions) {\n        return null;\n    }")
        body.append("")
        body.append("    public Command encapsulatedCommand() {\n        return null;\n    }")
        body.append("")
        body.append("    /** wraps a command in this one */")
        body.append(f"    public {name} encapsulate(Command command) {{\n        return this;\n    }}")
    out = [f"package hubitat.zwave.commands.{package};", "", "import hubitat.zwave.Command;"]
    if imports:
        out.append("")
        out += [f"import {i};" for i in sorted(imports)]
    out.append("")
    out.append(f"public class {name} extends Command {{")
    out += body
    out.append("}")
    return "\n".join(out) + "\n"


def factory_class(package, prop, classes):
    name = prop[0].upper() + prop[1:]
    out = [f"package {FACTORY_PACKAGE};", ""]
    out += [f"import hubitat.zwave.commands.{package}.{c};" for c in sorted(classes)]
    out += ["", "import java.util.Map;", "",
            f"/** zwave.{prop}: the commands of Z-Wave command class {package}, eg: zwave.{prop}."
            f"{lower_first(sorted(classes)[0])}() */",
            f"public abstract class {name} {{"]
    for c in sorted(classes):
        out.append(f"    public abstract {c} {lower_first(c)}();")
        out.append("")
        out.append(f"    public abstract {c} {lower_first(c)}(Map<String, Object> properties);")
        out.append("")
    if out[-1] == "":
        out.pop()
    out.append("}")
    return name, "\n".join(out) + "\n"


def lower_first(s):
    return s[0].lower() + s[1:]


def zwave_class(properties):
    out = ["package hubitat.zwave;", ""]
    out += [f"import {FACTORY_PACKAGE}.{p[0].upper() + p[1:]};" for p in sorted(properties)]
    out += ["", "import java.util.List;", "import java.util.Map;", "",
            "/** The zwave object in a driver: zwave.batteryV1.batteryGet().format(), zwave.parse(description) */",
            "public abstract class Zwave {"]
    for p in sorted(properties):
        out.append(f"    public {p[0].upper() + p[1:]} {p};")
    out += ["",
            "    /** a Z-Wave message from parse(String description), as a command for zwaveEvent() */",
            "    public abstract Command parse(String description);",
            "",
            "    /** parse(description, [0x20: 1, 0x25: 1]): command class versions to parse with */",
            "    public abstract Command parse(String description, Map<Integer, Integer> commandClassVersions);",
            "",
            "    public abstract Command getCommand(Short commandClass, Short command, List<Short> payload);",
            "",
            "    public abstract Command getCommand(Short commandClass, Short command, List<Short> payload, Integer version);",
            "}"]
    return "\n".join(out) + "\n"


def main():
    if len(sys.argv) != 2:
        sys.exit(__doc__)
    source = sys.argv[1]
    packages = {}
    for package in sorted(os.listdir(source)):
        path = os.path.join(source, package, "Commands.groovy")
        if os.path.isfile(path):
            packages[package] = parse_package(path)
    if not packages:
        sys.exit(f"no <package>/Commands.groovy in {source}")

    # words of package names that no class name has, eg: associationgrpinfo -> associationGrpInfo
    vocabulary = sorted({w for classes in packages.values() for c in classes for w in words(c)} | EXTRA_WORDS)

    for d in (COMMANDS_DIR, FACTORY_DIR):
        shutil.rmtree(d, ignore_errors=True)

    properties = []
    count = 0
    for package, classes in packages.items():
        for name, fields in classes.items():
            write(os.path.join(COMMANDS_DIR, package, name + ".java"), command_class(package, name, fields, classes))
            count += 1
        prop = property_name(package, vocabulary)
        properties.append(prop)
        factory, text = factory_class(package, prop, classes)
        write(os.path.join(FACTORY_DIR, factory + ".java"), text)
    write(os.path.join(ROOT, "hubitat", "zwave", "Zwave.java"), zwave_class(properties))
    print(f"{count} commands in {len(packages)} command classes")


if __name__ == "__main__":
    main()
