### OpenSpec Proposal for SCRUM-5: Add GET /getContinents Endpoint

---

#### **1. Problem Statement**  
The existing system lacks a REST endpoint to retrieve a list of continents. Users require a simple and efficient way to fetch a predefined list of the 7 continents via a GET request. This feature will enhance the API's functionality and provide essential geographic data to clients.

---

#### **2. Proposed Solution**  
Implement a new REST endpoint `GET /getContinents` in the `HelloController` class of the Spring Boot application. The endpoint will return a JSON array containing the names of the 7 continents. The response will have an HTTP status of `200 OK`. The continent list will be hardcoded as a constant to ensure consistency and simplicity.

---

#### **3. Architecture Changes**  
- **Controller Layer**: Add a new method to `HelloController.java` to handle the `GET /getContinents` request.  
- **Response Structure**: The response will be a simple JSON array, serialized automatically by Spring's `@RestController` framework.  
- **No Database Changes**: Since the continent list is static, no database interaction is required.  

**Impact**: Minimal changes to the existing system. The new endpoint will be seamlessly integrated into the current controller without affecting other functionalities.

---

#### **4. Files to be Modified/Created**  
**Repository**: `https://github.com/a1994/dummy-springboot-app`  

**Files to Modify**:  
1. **`src/main/java/com/example/demo/controller/HelloController.java`**  
   - Add a new method `getContinents()` annotated with `@GetMapping("/getContinents")`.  

2. **`src/test/java/com/example/demo/controller/HelloControllerTest.java`** (Optional)  
   - Add a test case to verify the `GET /getContinents` endpoint returns the correct JSON array and HTTP status.  

**Files to Create**:  
None. All changes will be made to existing files.

---

#### **5. Dependencies**  
No new dependencies are required. The feature leverages existing Spring Boot capabilities (`@RestController`, `@GetMapping`, and JSON serialization).

---

#### **6. Risks & Considerations**  
1. **Hardcoded Data**: The continent list is hardcoded, which is acceptable for this use case. However, if the list needs to be dynamic in the future, a configuration file or database integration should be considered.  
2. **Performance**: The endpoint is lightweight and should not impact system performance.  
3. **Testing**: Ensure the new endpoint is covered by unit tests to validate the response format and status code.  
4. **Backward Compatibility**: The addition of this endpoint does not break existing functionality or APIs.  

---

### **Implementation Details**  
**Code Example for `HelloController.java`**:  
```java
package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api")
public class HelloController {

    private static final List<String> CONTINENTS = Arrays.asList(
        "Asia", "Africa", "North America", "South America", "Antarctica", "Europe", "Australia"
    );

    @GetMapping("/getContinents")
    public List<String> getContinents() {
        return CONTINENTS;
    }
}
```

**Expected Response**:  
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

This proposal ensures the feature is implemented efficiently, with minimal impact on the existing system, and adheres to the acceptance criteria outlined in the JIRA ticket.