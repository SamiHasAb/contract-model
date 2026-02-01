# JSON Schema to POJO Generator

## Overview

This project demonstrates how to convert **JSON Schema definitions** into **Java POJOs** using **jsonschema2pojo**.

Instead of manually writing and maintaining Java model classes, we define the data structure once using **JSON Schema** and automatically generate strongly-typed Java classes from it.

This approach provides:
- A single source of truth for data models
- Consistent validation and serialization
- Reduced boilerplate code
- Easier model evolution

---

## What is jsonschema2pojo?

[jsonschema2pojo](https://www.jsonschema2pojo.org) is a Java library that generates Java classes (POJOs) from:
- JSON Schema
- JSON documents
- YAML (via JSON Schema)

It is commonly used in **schema-first** or **contract-first** development.

### Why use it?
- JSON Schema already defines structure, types, and constraints
- Java models stay aligned with schemas
- Ideal for APIs, contracts, messaging, and domain models
- Eliminates repetitive manual coding

---

## How this project uses jsonschema2pojo

This project uses **programmatic generation** instead of the Maven plugin.

### High-level flow

1. JSON Schemas are stored under:
`src/main/resources/`

2. A Java `main` class (`JSONtoPOJO`) loads the schemas

3. jsonschema2pojo generates Java classes into: `src/main/java/`

4. Generated classes are enriched with Lombok annotations

---

## JSON Schemas Converted

The following schemas are converted into Java POJOs:

| JSON Schema | Generated Package |
|------------|------------------|
| `actor.json` | `org.example.contractmodel.actor` |
| `lightActor.json` | `org.example.contractmodel.lightactor` |
| `product.json` | `org.example.contractmodel.product` |
| `lightProduct.json` | `org.example.contractmodel.lightproduct` |

---

## How to Run the Generator

### Prerequisites
- Java 11+ (Java 17 recommended)
- Maven
- Lombok enabled in your IDE

### Steps

1. Ensure all JSON schema files are located in:`src/main/resources/`

2. Run the `main` method in:`org.example.JSONtoPOJO`

3. Generated POJOs will be created under:`src/main/java/`

No additional configuration is required.

---

## Implementation Details

### Source Type Configuration

The generator is configured to use JSON Schema as input:

```java
@Override
public SourceType getSourceType() {
 return SourceType.JSONSCHEMA;
}


