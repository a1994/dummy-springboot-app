### OpenSpec Technical Specification for SCRUM-5: Add GET /getContinents Endpoint

#### **1. File-by-File Changes**

**File: `src/main/java/com/example/demo/controller/HelloController.java`**  
- **Line 10**: Add a `private static final List<String> CONTINENTS` field.  
- **Line 15**: Add the `getContinents()` method annotated with `@GetMapping("/getContinents")`.  

**Code Snippet**:  
```java
// Line 10
private static final List<String> CONTINENTS = Arrays.asList(
    "Asia", "Africa", "North America", "South America", "Antarctica", "Europe", "Australia"
);

// Line 15
@GetMapping("/getContinents")
public List<String> getContinents() {
    return CONTINENTS;
}
```

**File: `src/test/java/com/example/demo/controller/HelloControllerTest.java`**  
- **Line 30**: Add the `testGetContinents()` method to verify the endpoint.  

**Code Snippet**:  
```java
// Line 30
@Test
public void testGetContinents() throws Exception {
    mockMvc.perform(get("/getContinents"))
           .andExpect(status().isOk())
           .andExpect(jsonPath("$[0]").value("Asia"))
           .andExpect(jsonPath("$[1]").value("Africa"))
           .andExpect(jsonPath("$[2]").value("North America"))
           .andExpect(jsonPath("$[3]").value("South America"))
           .andExpect(jsonPath("$[4]").value("Antarctica"))
           .andExpect(jsonPath("$[5]").value("Europe"))
           .andExpect(jsonPath("$[6]").value("Australia"));
}
```

---

#### **2. Function/Class Signatures**

**Class**: `HelloController`  
**Method Signature**:  
```java
@GetMapping("/getContinents")
public List<String> getContinents();
```

---

#### **3. Implementation Details**

**Logic**:  
- The `getContinents()` method simply returns the hardcoded `CONTINENTS` list.  
- No additional business logic is required.  

**Algorithm**:  
1. Retrieve the `CONTINENTS` list.  
2. Return the list as the response.  

---

#### **4. Data Models**

**Response Schema**:  
The endpoint returns a JSON array of strings representing the continents.  

**Example Response**:  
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

#### **5. API Contracts**

**Endpoint**: `GET /getContinents`  

**Request**:  
- **Method**: `GET`  
- **Path**: `/getContinents`  
- **Headers**: None required  
- **Query Parameters**: None  

**Response**:  
- **Status Code**: `200 OK`  
- **Body**: JSON array of continent names  

**Error Handling**:  
- **404 Not Found**: If the endpoint is accessed incorrectly (e.g., `/getContinent`).  

---

#### **6. Test Cases**

**Unit Tests**:  
- **Test Case**: `testGetContinents()`  
  - **Objective**: Verify the `getContinents()` method returns the correct list.  
  - **Implementation**: Directly call `getContinents()` and assert the returned list matches the expected continents.  

**Integration Tests**:  
- **Test Case**: `testGetContinents()`  
  - **Objective**: Verify the endpoint returns the correct JSON response and HTTP status code.  
  - **Implementation**: Use `MockMvc` to perform a `GET` request to `/getContinents` and assert the response.  

**Edge Case Tests**:  
- **Test Case**: `testIncorrectEndpoint()`  
  - **Objective**: Verify accessing an incorrect endpoint returns a `404 Not Found`.  
  - **Implementation**: Use `MockMvc` to perform a `GET` request to `/getContinent` and assert the status code is `404`.  

**Code Snippet for Edge Case Test**:  
```java
@Test
public void testIncorrectEndpoint() throws Exception {
    mockMvc.perform(get("/getContinent"))
           .andExpect(status().isNotFound());
}
```

---

#### **7. Validation Steps**

1. **Local Testing**:  
   - Run the application locally.  
   - Use Postman or `curl` to send a `GET` request to `/getContinents`.  
   - Verify the response is a JSON array with the 7 continents.  

2. **Automated Tests**:  
   - Run `HelloControllerTest.java` to ensure all test cases pass.  

3. **Code Review**:  
   - Submit changes for peer review, ensuring adherence to coding standards.  

4. **Deployment**:  
   - Deploy to a staging environment.  
   - Verify the endpoint works as expected in the staging environment.  

---

This specification provides a detailed, implementable plan for adding the `GET /getContinents` endpoint, including precise code changes, function signatures, implementation details, data models, API contracts, and test cases.