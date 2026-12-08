// OAuth endpoint app: no pages or sections - only mappings {} and app-only definition keys
definition(name: "Endpoint", namespace: "jpage4500", author: "Joe Page", oauth: true, singleInstance: true)

mappings {
    path("/status") { action: [GET: "getStatus"] }
}

def getStatus() {
    return [status: "ok"]
}
