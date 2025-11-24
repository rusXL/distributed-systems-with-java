# **Minimal Meeting Scheduler**

A minimal, OpenAPI-driven meeting scheduling service.  
It allows users to create a meeting poll, define possible time slots, publish the poll for voting, submit votes, and export aggregated results.

- Automatically generated server stubs (Spring)
- Automatically generated HTML documentation
- Integration tests for end-to-end validation

---

## **Commands I used**

### **Validate the OpenAPI specification**

```bash
openapi-generator-cli validate -i openapi.yaml
```

### **Generate HTML documentation**

```bash
openapi-generator-cli generate -i openapi.yaml -g html -o ./html-docs
```

### **Generate Spring server stub and run it**

```bash
openapi-generator-cli generate -i openapi.yaml -g spring -o ./stub

cd stub

mvn spring-boot:run
```

Integration tests were added to ensure correct behavior across key flows:  
meeting creation, slot management, publishing, voting, and export.

---

## **API Overview**

A quick summary of the available endpoints and their purpose:

### **`POST /meetings` — Create a meeting**

Creates a new meeting poll with a title, date, and optional description.

### **`GET /meetings` — List all meetings**

Returns all meeting IDs.

### **`GET /meetings/{meetingId}` — Get meeting details**

Retrieve title, date, description, and publication state.

### **`POST /meetings/{meetingId}/slots` — Add time slot**

Adds a non-overlapping time slot (HH:MM format) to a meeting.

### **`GET /meetings/{meetingId}/slots` — List slots**

Returns all created time slots for the meeting.

### **`DELETE /meetings/{meetingId}/slots/{slotId}` — Remove time slot**

Removes a time slot unless the meeting has been published.

### **`POST /meetings/{meetingId}/publish` — Publish meeting**

Marks a meeting as published so guests can submit votes.

### **`POST /meetings/{meetingId}/votes` — Submit votes**

Guests vote on one or more time slots using statuses: `yes`, `no`, or `maybe`.

### **`GET /meetings/{meetingId}/votes` — Export results**

Returns all votes grouped by slot. Only the creator is authorized.
