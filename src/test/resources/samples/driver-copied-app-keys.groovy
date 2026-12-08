// driver whose definition was copied from an app: category / icon keys don't make it an app
metadata {
    definition(
        name: "Air Purifier",
        namespace: "someone",
        author: "Someone",
        description: "Controls an air purifier (beta)",
        category: "My Apps",
        iconUrl: "",
        iconX2Url: "")
    {
        capability "Switch"
        capability "FanControl"
    }
}
