## Microservice

```mermaid
sequenceDiagram
    participant Client as 🌐 Client
    participant GW as API Gateway (8282 local / 8080 docker)
    participant US as User Service (8181 local / 8081 docker)
    participant PS as Product Service (8383 local / 8082 docker)

    Client->>GW: GET /users/get-all
    GW->>GW: RewritePath → /api/v1/users/get-all
    GW->>US: GET /api/v1/users/get-all
    US-->>GW: 200 OK [UserResponse list]
    GW-->>Client: 200 OK [UserResponse list]

    Client->>GW: GET /api/v1/products/get-all
    GW->>GW: StripPrefix=0 (no change)
    GW->>PS: GET /api/v1/products/get-all
    PS-->>GW: 200 OK [ProductResponse list]
    GW-->>Client: 200 OK [ProductResponse list]
```