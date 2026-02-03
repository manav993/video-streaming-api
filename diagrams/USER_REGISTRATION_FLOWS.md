# 📊 User Registration - Complete Flow Explanation

## Overview

This document explains **all possible scenarios** for user registration in the Video Streaming API.

---

## ✅ SCENARIO 1: SUCCESS (Happy Path)

### **Request:**
```json
POST /users
{
  "username": "johndoe",
  "email": "john@example.com",
  "password": "SecurePass123",
  "dateOfBirth": "1990-01-15",
  "creditCardNumber": "1234567812345678"
}
```

### **Flow (14 Steps):**

| Step | Component | Action | Result |
|------|-----------|--------|--------|
| **[1]** | Client → Controller | Send POST request | ✅ Request received |
| **[2]** | Controller → Service | Call `registerUser(request)` | ✅ Validation passed |
| **[3]** | Service → Utils | Sanitize inputs (trim, lowercase) | ✅ Inputs cleaned |
| **[4]** | Service | Check age: 2026 - 1990 = 36 | ✅ Age >= 18 (PASS) |
| **[5]** | Service → Mapper | Convert DTO → Entity | ✅ Mapping successful |
| **[6]** | Service → Utils | Hash password with BCrypt | ✅ Hash created |
| **[7]** | Service → Repository | Call `save(user)` | ✅ Ready to insert |
| **[8]** | Repository → Database | Execute INSERT INTO users | ✅ No constraint violations |
| **[9]** | Database → Repository | Return User (id=1, ...) | ✅ Saved successfully |
| **[10]** | Repository → Service | Return User entity | ✅ Database operation complete |
| **[11]** | Service → Mapper | Convert Entity → DTO | ✅ Mapping to response |
| **[12]** | Service → Utils | Mask credit card: "****5678" | ✅ Credit card masked |
| **[13]** | Service → Controller | Return UserResponse | ✅ Response ready |
| **[14]** | Controller → Client | Send 201 Created | ✅ **SUCCESS!** |

### **Response:**
```json
201 Created
{
  "id": 1,
  "username": "johndoe",
  "email": "john@example.com",
  "dateOfBirth": "1990-01-15",
  "creditCardNumber": "****5678"
}
```

### **Key Points:**
- ✅ All validations passed
- ✅ Age >= 18
- ✅ Unique username, email, credit card
- ✅ Password hashed with BCrypt
- ✅ Credit card masked in response
- ✅ User successfully registered

---

## ❌ SCENARIO 2: VALIDATION ERROR (400 Bad Request)

### **Request:**
```json
POST /users
{
  "username": "ab",              ❌ Too short (min 3)
  "email": "invalid-email",      ❌ Invalid format
  "password": "123",             ❌ Too short (min 8)
  "dateOfBirth": "2020-01-01"
}
```

### **Flow (4 Steps):**

| Step | Component | Action | Result |
|------|-----------|--------|--------|
| **[1]** | Client → Controller | Send POST request | ✅ Request received |
| **[2]** | Controller | `@Valid` triggers Jakarta Validation | ❌ **VALIDATION FAILED** |
| **[3]** | Controller → ExceptionHandler | Throw `MethodArgumentNotValidException` | ❌ Exception caught |
| **[4]** | ExceptionHandler → Client | Return 400 Bad Request | ❌ **ERROR!** |

### **Response:**
```json
400 Bad Request
{
  "message": "Validation failed",
  "errors": [
    "Username must be between 3 and 50 characters",
    "Email must be a valid email address",
    "Password must be between 8 and 100 characters"
  ]
}
```

### **Key Points:**
- ❌ Validation fails **before** reaching Service layer
- ❌ `@Valid` annotation triggers Jakarta Validation
- ❌ Multiple validation errors returned
- ❌ No database operation attempted
- ❌ Fast failure (fails early)

### **Validation Rules:**
```java
@Pattern(regexp = "^[a-zA-Z0-9_]{3,50}$")  // Username
@Email                                      // Email
@Size(min = 8, max = 100)                  // Password
@Past                                       // Date of birth
@Pattern(regexp = "^\\d{16}$")             // Credit card (16 digits)
```

---

## ❌ SCENARIO 3: UNDERAGE USER (403 Forbidden)

### **Request:**
```json
POST /users
{
  "username": "younguser",
  "email": "young@example.com",
  "password": "SecurePass123",
  "dateOfBirth": "2010-01-01"    ❌ Age = 16 (< 18)
}
```

### **Flow (7 Steps):**

| Step | Component | Action | Result |
|------|-----------|--------|--------|
| **[1]** | Client → Controller | Send POST request | ✅ Request received |
| **[2]** | Controller → Service | Call `registerUser(request)` | ✅ Validation passed |
| **[3]** | Service → Utils | Sanitize inputs | ✅ Inputs cleaned |
| **[4]** | Service | Check age: 2026 - 2010 = 16 | ❌ **Age < 18 (FAIL)** |
| **[5]** | Service | Throw `UnderageException` | ❌ Exception thrown |
| **[6]** | Service → ExceptionHandler | Exception caught | ❌ Exception handled |
| **[7]** | ExceptionHandler → Client | Return 403 Forbidden | ❌ **ERROR!** |

### **Response:**
```json
403 Forbidden
{
  "message": "User must be at least 18 years old"
}
```

### **Key Points:**
- ❌ Validation passes (format is correct)
- ❌ Business rule violation (age < 18)
- ❌ Caught in **Service layer** (business logic)
- ❌ No database operation attempted
- ❌ Custom exception: `UnderageException`

### **Age Calculation:**
```java
int age = Period.between(dateOfBirth, LocalDate.now()).getYears();
if (age < 18) {
    throw new UnderageException("User must be at least 18 years old");
}
```

---

## ❌ SCENARIO 4: DUPLICATE USERNAME (409 Conflict)

### **Request:**
```json
POST /users
{
  "username": "johndoe",         ❌ Already exists!
  "email": "different@example.com",
  "password": "SecurePass123",
  "dateOfBirth": "1990-01-01"
}
```

### **Assumption:**
User "johndoe" already exists in database (from Scenario 1).

### **Flow (13 Steps):**

| Step | Component | Action | Result |
|------|-----------|--------|--------|
| **[1]** | Client → Controller | Send POST request | ✅ Request received |
| **[2]** | Controller → Service | Call `registerUser(request)` | ✅ Validation passed |
| **[3]** | Service → Utils | Sanitize inputs | ✅ Inputs cleaned |
| **[4]** | Service | Check age: 36 | ✅ Age >= 18 (PASS) |
| **[5]** | Service → Mapper | Convert DTO → Entity | ✅ Mapping successful |
| **[6]** | Service → Utils | Hash password | ✅ Hash created |
| **[7]** | Service → Repository | Call `save(user)` | ✅ Attempting to insert |
| **[8]** | Repository → Database | Execute INSERT INTO users | ❌ **CONSTRAINT VIOLATION!** |
| **[9]** | Database → Repository | Throw `DataIntegrityViolationException` | ❌ Constraint violated |
| **[10]** | Repository → Service | Exception bubbles up | ❌ Exception propagates |
| **[11]** | Service → ExceptionHandler | Exception caught | ❌ Exception handled |
| **[12]** | ExceptionHandler | Parse error message | ❌ Identify constraint |
| **[13]** | ExceptionHandler → Client | Return 409 Conflict | ❌ **ERROR!** |

### **Response:**
```json
409 Conflict
{
  "message": "Username already exists"
}
```

### **Key Points:**
- ✅ All validations passed
- ✅ Age check passed
- ✅ Password hashed
- ❌ Database rejects INSERT (unique constraint)
- ❌ Caught at **Database layer**
- ❌ Exception: `DataIntegrityViolationException`
- ❌ Constraint: `uq_users_username`

### **Database Constraint:**
```sql
CONSTRAINT uq_users_username UNIQUE (username)
```

### **Exception Handler Logic:**
```java
@ExceptionHandler(DataIntegrityViolationException.class)
public ResponseEntity<ApiError> handleIntegrity(DataIntegrityViolationException ex) {
    String message = ex.getMostSpecificCause().getMessage();
    
    if (message.contains("uq_users_username")) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new ApiError("Username already exists"));
    }
    // ... other constraints
}
```

---

## 📊 Summary Table

| Scenario | HTTP Status | Error Type | Where Caught | Database Hit? |
|----------|-------------|------------|--------------|---------------|
| **✅ Success** | 201 Created | - | - | ✅ Yes (INSERT) |
| **❌ Validation Error** | 400 Bad Request | Input validation | Controller | ❌ No |
| **❌ Underage User** | 403 Forbidden | Business rule | Service | ❌ No |
| **❌ Duplicate Username** | 409 Conflict | Database constraint | Database | ✅ Yes (rejected) |
| **❌ Duplicate Email** | 409 Conflict | Database constraint | Database | ✅ Yes (rejected) |
| **❌ Duplicate Credit Card** | 409 Conflict | Database constraint | Database | ✅ Yes (rejected) |

---

## 🎯 Error Handling Layers

```
┌─────────────────────────────────────────┐
│  1. Controller Layer                    │
│     @Valid → Jakarta Validation         │
│     ❌ 400 Bad Request                  │
└─────────────────────────────────────────┘
              ↓
┌─────────────────────────────────────────┐
│  2. Service Layer                       │
│     Business Logic (Age check)          │
│     ❌ 403 Forbidden                    │
└─────────────────────────────────────────┘
              ↓
┌─────────────────────────────────────────┐
│  3. Database Layer                      │
│     Unique Constraints                  │
│     ❌ 409 Conflict                     │
└─────────────────────────────────────────┘
```

---

## 📁 Diagram Files

| Scenario | File |
|----------|------|
| ✅ Success | `component-diagram-success.puml` |
| ❌ Validation Error | `component-diagram-error.puml` |
| ❌ Underage User | `component-diagram-error2.puml` |
| ❌ Duplicate Username | `component-diagram-error3.puml` |

---

## 🚀 How to View Diagrams

1. Go to http://www.plantuml.com/plantuml/uml/
2. Copy content from any `.puml` file
3. Paste and view the diagram
4. Download as PNG/SVG for presentation

---

**Perfect for your demo!** 🎉

