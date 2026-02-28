# URL Shortener API

A simple REST API for shortening URLs and retrieving the original URLs via a short code.

---

## Base URL

```
http://localhost:8080
```

---

## Endpoints

### 1. Shorten a URL

**POST** `/api/shorten`

Creates a new shortened URL from the provided original URL.

#### Request Body

```json
{
  "originalUrl": "https://abusaeed2433.github.io/java-in-readme-site/"
   "validity": "2026-01-15T23:59:59"
}
```

#### Response — `200 OK`

```json
{
  "shortUrl": "http://localhost:8080/r/aB9xQ1",
  "originalUrl": "https://abusaeed2433.github.io/java-in-readme-site/",
  "expiresAt": "2026-01-15T23:59:59",
}
```



---

### 2. Retrieve Original URL

**GET** `/r/{shortUrl}`

Looks up and returns the original URL associated with a given short code.



#### Response — `200 OK` (active URL)

```json
{
  "originalUrl": "https://abusaeed2433.github.io/java-in-readme-site/",
  "expiresAt": "2026-01-15T23:59:59"
}
```

#### Response — `200 OK` (expired URL)

```json
{
  "message": "url expired"
}
```

#### Response — `404 Not Found` (URL does not exist)

```
Url not found
```

---

## Error Reference

| Status Code | Scenario |
|---|---|
| `200 OK` | URL found and active |
| `200 OK` | URL exists but has expired  |
| `404 Not Found` | No URL found for the given short code |
