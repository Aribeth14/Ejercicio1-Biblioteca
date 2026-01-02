---
title: Módulo predeterminado
language_tabs:
  - shell: Shell
  - http: HTTP
  - javascript: JavaScript
  - ruby: Ruby
  - python: Python
  - php: PHP
  - java: Java
  - go: Go
toc_footers: []
includes: []
search: true
code_clipboard: true
highlight_theme: darkula
headingLevel: 2
generator: "@tarslib/widdershins v4.0.30"

---

# Módulo predeterminado

Base URLs:

# Authentication

# Default

## GET Get Lista

GET /libros

> Response Examples

> 200 Response

```json
[
  {
    "id": 1,
    "isbn": "978-142",
    "titulo": "Orgullo y Prejuicio",
    "autor": "Jane Austen",
    "anioPublicacion": 1813,
    "disponible": true
  },
  {
    "id": 2,
    "isbn": "978-345",
    "titulo": "It",
    "autor": "Stephen King",
    "anioPublicacion": 1986,
    "disponible": true
  },
  {
    "id": 3,
    "isbn": "978-024",
    "titulo": "El mundo de Avatar",
    "autor": "James Cameron",
    "anioPublicacion": 2009,
    "disponible": false
  }
]
```

### Responses

|HTTP Status Code |Meaning|Description|Data schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|none|Inline|

### Responses Data Schema

## POST  Post Agregar Libros

POST /libros

> Body Parameters

```json
{
  "isbn": "978-785",
  "titulo": "A todos los chicos de los que me enamoré",
  "autor": "Jenny Han",
  "anioPublicacion": 2014,
  "disponible": true
}
```

### Params

|Name|Location|Type|Required|Description|
|---|---|---|---|---|
|isbn|query|string| no |none|
|titulo|query|string| no |none|
|autor|query|string| no |none|
|anioPublicacion|query|number| no |none|
|disponible|query|boolean| no |none|
|body|body|object| yes |none|

> Response Examples

> 200 Response

```json
{
  "id": 4,
  "isbn": "978-785",
  "titulo": "A todos los chicos de los que me enamoré",
  "autor": "Jenny Han",
  "anioPublicacion": 2014,
  "disponible": true
}
```

### Responses

|HTTP Status Code |Meaning|Description|Data schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|none|Inline|

### Responses Data Schema

## GET Get ID 

GET /libros/2

> Response Examples

> 200 Response

```json
{}
```

### Responses

|HTTP Status Code |Meaning|Description|Data schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|none|Inline|

### Responses Data Schema

## GET Get Buscar AUTOR Y AÑO

GET /GET http://localhost:8080/libros/buscar

> Body Parameters

```json
{}
```

### Params

|Name|Location|Type|Required|Description|
|---|---|---|---|---|
|autor|query|array[string]| no |none|
|anio|query|string| no |none|
|body|body|object| yes |none|

> Response Examples

> 200 Response

```json
[]
```

### Responses

|HTTP Status Code |Meaning|Description|Data schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|none|Inline|

### Responses Data Schema

# Data Schema

