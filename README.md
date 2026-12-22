# Common API Library

Shared interfaces for Fabric API models and persistence entities.

Provides common contracts for generic services, repositories,
mappers and utility methods.

## Installation

```xml
<dependency>
    <groupId>cz.kso.fabric.common</groupId>
    <artifactId>api</artifactId>
</dependency>
```

## Interfaces

| Interface | Description |
|---|---|
| `Identifiable<ID>` | Represents an object with a unique identifier. |
| `Named` | Represents an object with a name. |
| `Timestamped<T>` | Provides creation and modification timestamps. |
| `ListDTO<T>` | Represents a paginated API response. |
| `CreateRequest` | Marker interface for resource creation requests. |
| `UpdateRequest` | Marker interface for resource update requests. |

## Requirements

- Java 25
- No external dependencies
