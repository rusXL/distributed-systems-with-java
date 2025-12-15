# **Minimal Meeting Scheduler**

A minimal, OpenAPI-driven meeting scheduling service built with **Spring**.  
It allows users to create meeting polls, define time slots, publish polls for voting, submit votes, and export results.

This project implements a RESTful HTTP API with **HATEOAS** principles.


### **Architecture**
```
┌─────────────────────────────────────────────────────────────┐
│                   MeetingsApiController                     │
│  (REST endpoints, HATEOAS link generation, HTTP responses)  │
└─────────────────────────┬───────────────────────────────────┘
                          │
┌─────────────────────────▼───────────────────────────────────┐
│                      MeetingService                         │
│  (Business logic, validation, in-memory storage)            │
└─────────────────────────────────────────────────────────────┘
```

### **Data Storage**
- **In-memory storage** using `ConcurrentHashMap` for thread safety
- **Auto-incrementing IDs** with `AtomicLong` for meetings and slots

### **HATEOAS Implementation**
All responses include `_links` for resource navigation:
- `self` — Link to current resource
- `slots` — Link to time slots collection
- `publish` — Available when meeting is unpublished
- `votes` — Available after meeting is published
- `meeting` — Navigate back to parent meeting
- `results` — Link to vote results after submission

### **Business Rules**
1. **Slot validation** — Time slots cannot overlap; start must be before end
2. **Publish lock** — Once published, slots cannot be added or deleted
3. **Vote gating** — Votes can only be submitted after meeting is published
4. **Vote statuses** — `true`, `false`, or `maybe`

### **Error Handling**
Custom exceptions mapped to HTTP status codes via `GlobalExceptionHandler`:
| Exception | HTTP Status |
|-----------|-------------|
| `NotFoundException` | 404 Not Found |
| `ConflictException` | 409 Conflict |
| `BadRequestException` | 400 Bad Request |

---

## **API Routes**

| Method | Endpoint | Description | Status Codes |
|--------|----------|-------------|--------------|
| `POST` | `/meetings` | Create a new meeting poll | 201, 400 |
| `GET` | `/meetings` | List all meeting IDs | 200 |
| `GET` | `/meetings/{id}` | Get meeting details with slots | 200, 404 |
| `POST` | `/meetings/{id}/slots` | Add a non-overlapping time slot | 201, 400, 404, 409 |
| `DELETE` | `/meetings/{id}/slots/{slotId}` | Remove a time slot | 204, 404, 409 |
| `POST` | `/meetings/{id}/publish` | Publish meeting for voting | 200, 404 |
| `POST` | `/meetings/{id}/votes` | Submit votes for time slots | 201, 404, 409 |
| `GET` | `/meetings/{id}/votes` | Export all votes grouped by slot | 200, 404 |

---

## **Commands**

### **Validate the OpenAPI specification**

```bash
openapi-generator-cli validate -i openapi.yaml
```

### **Generate HTML documentation**

```bash
openapi-generator-cli generate -i openapi.yaml -g html -o ./html-docs
```

### **Generate Spring server stub and run**

```bash
openapi-generator-cli generate -i openapi.yaml -g spring -o ./stub

cd stub

mvn spring-boot:run
```

### **Run integration tests**

```bash
cd stub
mvn test
```

---

## **Testing**

Integration tests in `OpenApiGeneratorApplicationTests.java` cover:

1. **Full meeting lifecycle** — Create → Add slots → Publish → Vote → Export
2. **Slot overlap validation** — Prevents adding overlapping time slots
3. **Publish lock enforcement** — Cannot delete slots after publishing
4. **Error handling** — Returns 404 for non-existent meetings

---

## **Example Flow**

```bash
# 1. Create a meeting
curl -X POST http://localhost:8080/meetings \
  -H "Content-Type: application/json" \
  -d '{"title": "Team Sync", "date": "2025-01-15"}'

# 2. Add time slots
curl -X POST http://localhost:8080/meetings/1/slots \
  -H "Content-Type: application/json" \
  -d '{"start": "10:00", "end": "11:00"}'

# 3. Publish for voting
curl -X POST http://localhost:8080/meetings/1/publish

# 4. Submit votes
curl -X POST http://localhost:8080/meetings/1/votes \
  -H "Content-Type: application/json" \
  -d '{"guestName": "Alice", "votes": [{"slotId": 1, "status": "true"}]}'

# 5. Export results
curl http://localhost:8080/meetings/1/votes
```
