# Common API Library

[![Validation](https://img.shields.io/github/actions/workflow/status/kso-fabric/lib-common-api/validate.yml?event=pull_request&label=validation&style=flat&logo=githubactions&logoColor=white)](https://github.com/kso-fabric/lib-common-api/actions/workflows/validate.yml) [![Release](https://img.shields.io/github/actions/workflow/status/kso-fabric/lib-common-api/release.yml?branch=main&label=release&style=flat&logo=githubactions&logoColor=white)](https://github.com/kso-fabric/lib-common-api/actions/workflows/release.yml) [![Release version](https://img.shields.io/github/v/tag/kso-fabric/lib-common-api?sort=semver&filter=v%2A.%2A.%2A&label=version&color=b91c1c&style=flat)](https://github.com/kso-fabric/lib-common-api/tags) ![Java: 25](https://img.shields.io/badge/Java-25-b45309?style=flat) ![Build: Maven](https://img.shields.io/badge/Build-Maven-b91c1c?style=flat&logo=apachemaven&logoColor=white)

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
| `StorageDirectoryAware` | Represents an entity associated with a dedicated Fabric Storage directory.|
| `ListDTO<T>` | Represents a paginated API response. |
| `Timestamped<T>` | Provides creation and modification timestamps. |
| `CreateRequest` | Marker interface for resource creation requests. |
| `UpdateRequest` | Marker interface for resource update requests. |

## Requirements

- Java 25
- No external dependencies
