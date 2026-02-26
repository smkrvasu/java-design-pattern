```mermaid
classDiagram
    direction LR

    class HttpRequest {
        -String url
        -String method
        -String body
        -String headers
    }
    class Builder {
        -String url
        -String method
        -String body
        -String headers
        +Builder(String url, String method)
        +setBody(String body) Builder
        +setHeaders(String headers) Builder
        +build() HttpRequest
    }
    HttpRequest <-- Builder : "creates"
```
```mermaid
sequenceDiagram
    autonumber
    actor Client
    participant Builder as Builder
    participant HttpRequest as HttpRequest
    Client ->> Builder: new HttpRequest.Builder("https://api.example.com/data", "POST")
    Client ->> Builder: setHeaders("Content-Type: application/json")
    Client ->> Builder: setBody("{\"id\":123}")
    Client ->> Builder: build()
    Builder ->> HttpRequest: create instance
    Builder -->> Client: return HttpRequest
```