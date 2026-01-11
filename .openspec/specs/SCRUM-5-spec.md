### OpenSpec Technical Specification for SCRUM-5: Add GET /getContinents Endpoint

#### **1. File-by-File Changes**

**File: `src/main/java/com/example/demo/controller/HelloController.java`**  
- **Line 10**: Add a `private static final List<String> CONTINENTS` field.  
- **Line 20**: Add a new method `getContinents()` annotated with `@GetMapping("/getContinents")`.  

**Exact Code Modifications**:  
```java
// Line 10
private static final List<String> CONTINENTS = Arrays.asList(
    "Asia", "Africa", "North America", "South America", "Antarctica", "Europe", "Australia"
);

// Line 20
@GetMapping("/getContinents")
public List<String> getContinents() {
    return CONTINENTS;
}
```

**File: `src/test/java/com/example/demo/controller/HelloControllerTest.java`**  
- **Line 30**: Add a new test method `testGetContinentsEndpoint()`.  

**Exact Code Modifications**:  
```java
// Line 30
@Test
public void testGetContinentsEndpoint() throws Exception {
    String[] expectedContinents = {
        "Asia", "Africa", "North America", "South America", "Antarctica", "Europe", "Australia"
    };

    mockMvc.perform(get("/api/getContinents"))
           .andExpect(status().isOk())
           .andExpect(jsonPath("$").isArray())
           .andExpect(jsonPath("$[0]").value(expectedContinents[0]))
           .andExpect(jsonPath("$[1]").value(expectedContinents[1]))
           .andExpect(jsonPath("$[2]").value(expectedContinents[2]))
           .andExpect(jsonPath("$[3]").value(expectedContinents[3]))
           .andExpect(jsonPath("$[4]").value(expectedContinents[4]))
           .andExpect(jsonPath("$[5]").value(expectedContinents[5]))
           .andExpect(jsonPath("$[6]").value(expectedContinents[6]));
}
```

---

#### **2. Function/Class Signatures**

**Class: `HelloController`**  
```java
@RestController
@RequestMapping("/api")
public class HelloController {

    private static final List<String> CONTINENTS = Arrays.asList(
        "Asia", "Africa", "North America", "South America", "Antarctica", "Europe", "Australia"
    );

    @GetMapping("/hello")
    public String hello();

    @GetMapping("/getContinents")
    public List<String> getContinents();
}
```

**Method Signature**:  
```java
@GetMapping("/getContinents")
public List<String> getContinents()
```

---

#### **3. Implementation Details**

**Logic**:  
- The `getContinents()` method returns the hardcoded `CONTINENTS` list.  
- The list is defined as a `private static final` field to ensure immutability and efficiency.  

**Algorithm**:  
1. Define the `CONTINENTS` list with the 7 continents.  
2. Annotate the `getContinents()` method with `@GetMapping("/getContinents")`.  
3. Return the `CONTINENTS` list directly.  

---

#### **4. Data Models**

**Data Model**: `List<String>`  
- Represents a list of continent names as strings.  
- Example: `["Asia", "Africa", "North America", "South America", "Antarctica", "Europe", "Australia"]`.  

---

#### **5. API Contracts**

**Endpoint**: `GET /api/getContinents`  
**Request Format**:  
- **Method**: `GET`  
- **URL**: `/api/getContinents`  
- **Headers**: None required.  

**Response Format**:  
- **Status Code**: `200 OK`  
- **Body**: JSON array of continent names.  
- **Example Response**:  
  ```json
  [
    "Asia",
    "Africa",
    "North America",
    "South America",
    "Antarctica",
    "Europe",
    "Australia"
  ]
  ```

---

#### **6. Test Cases**

**Unit Test**: `testGetContinentsEndpoint()`  
- **Purpose**: Verify the `GET /getContinents` endpoint returns the correct JSON array and HTTP status `200 OK`.  
- **Assertions**:  
  - Response status is `200 OK`.  
  - Response body is a JSON array.  
  - Each element in the array matches the expected continent name.  

**Test Code Snippet**:  
```java
mockMvc.perform(get("/api/getContinents"))
       .andExpect(status().isOk())
       .andExpect(jsonPath("$").isArray())
       .andExpect(jsonPath("$[0]").value("Asia"))
       .andExpect(jsonPath("$[1]").value("Africa"))
       .andExpect(jsonPath("$[2]").value("North America"))
       .andExpect(jsonPath("$[3]").value("South America"))
       .andExpect(jsonPath("$[4]").value("Antarctica"))
       .andExpect(jsonPath("$[5]").value("Europe"))
       .andExpect(jsonPath("$[6]").value("Australia"));
```

**Manual Test**:  
1. Start the Spring Boot application.  
2. Send a `GET` request to `/api/getContinents` using Postman or cURL.  
3. Verify the response matches the expected JSON array.  

**Integration Test**:  
- Ensure the new endpoint does not interfere with existing endpoints.  

---

#### **7. Edge Cases**

1. **Empty Response**:  
   - Not applicable since the list is hardcoded and non-empty.  

2. **Case Sensitivity**:  
   - Continent names are hardcoded with consistent casing (e.g., "North America").  

3. **Special Characters**:  
   - No special characters are present in the continent names.  

4. **Performance**:  
   - Test under load to ensure the endpoint remains efficient.  

---

#### **8. Final Deliverables**

1. Updated `HelloController.java` with the `getContinents()` endpoint.  
2. Updated `HelloControllerTest.java` with the `testGetContinentsEndpoint()` test case.  
3. Verified functionality via manual and automated tests.  
4. Changes committed and pushed to the repository with the message:  
   ```
   SCRUM-5: Add GET /getContinents endpoint to return a list of continents.
   ```

This specification is ready for implementation and ensures the feature is delivered with precision and quality.