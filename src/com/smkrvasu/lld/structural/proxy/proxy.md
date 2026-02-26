```mermaid
classDiagram
    direction LR
    class ProductService {
        <<interface>>
        +getName(id: int) String
    }
    class ProductServiceImpl {
        +getName(id: int) String
    }
    class ProductServiceLoggingProxy {
        -target: ProductService
        +ProductServiceLoggingProxy(target: ProductService)
        +getName(id: int) String
    }
%% is-a relationships
    ProductService <|.. ProductServiceImpl: "is-a"
    ProductService <|.. ProductServiceLoggingProxy: "is-a"
%% has-a relationship (composition/association)
    ProductServiceLoggingProxy o-- ProductService: "has-a"
```

```mermaid
sequenceDiagram
    autonumber
    actor Client
    participant Proxy as ProductServiceLoggingProxy
    participant Service as ProductServiceImpl
    Client ->> Proxy: getName(1)
    activate Proxy
    Note over Proxy: [LOG] Enter getName(1)
    Proxy ->> Service: getName(1)
    Service -->> Proxy: Product
    Note over Proxy: [LOG] Exit getName -> Product
    Proxy -->> Client: Product
    deactivate Proxy
```