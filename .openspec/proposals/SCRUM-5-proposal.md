### OpenSpec Proposal for SCRUM-5: Add GET /getContinents Endpoint

---

#### **1. Problem Statement**  
The existing system lacks a REST endpoint to retrieve a list of continents. Users require a simple and efficient way to access a predefined list of the 7 continents via a GET request. This feature will enhance the API's functionality and provide essential geographic data to consumers.

---

#### **2. Proposed Solution**  
Implement a new REST endpoint `GET /getContinents` in the `HelloController` class of the Spring Boot application. The endpoint will return a JSON array containing the names of the 7 continents. The response will have an HTTP status code of `200 OK`. The continent list will be hardcoded as a constant to ensure consistency and simplicity.

---

#### **3. Architecture Changes**  
- **Controller Layer**: Add a new method to `HelloController.java` to handle the `GET /getContinents` request.  
- **Response Structure**: The response will be a simple JSON array, serialized automatically by Spring's `@RestController` framework.  
- **No Database Changes**: Since the continent list is static, no database interaction is required.  

**Impact**: Minimal changes to the existing system, with no impact on other endpoints or services.

---

#### **4. Files to be Modified/Created**  

**Repository**: `https://github.com/a1994/dummy-springboot-app`  

**Files to Modify**:  
1. **`src/main/java/com/example/demo/controller/HelloController.java`**  
   - Add a new method `getContinents()` annotated with `@GetMapping("/getContinents")`.  

2. **`src/test/java/com/example/demo/controller/HelloControllerTest.java`**  
   - Add a test case to verify the `GET /getContinents` endpoint returns the correct JSON array and HTTP status code.  

**Files to Create (if not already present)**:  
- None. All changes are within existing files.  

---

#### **5. Dependencies**  
No new dependencies are required. The feature leverages existing Spring Boot and Spring MVC frameworks.  

---

#### **6. Risks & Considerations**  
1. **Hardcoded Data**: The continent list is hardcoded, which is acceptable for this use case. However, if the list needs to be dynamic in the future, a configuration file or database integration should be considered.  
2. **Performance**: The endpoint is lightweight and should not impact system performance.  
3. **Testing**: Ensure the new endpoint is covered by unit and integration tests to maintain reliability.  
4. **Backward Compatibility**: The addition of this endpoint does not break existing functionality.  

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

**Example Test Case for `HelloControllerTest.java`**:  
```java
package com.example.demo.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(HelloController.class)
public class HelloControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testGetContinents() throws Exception {
        mockMvc.perform(get("/api/getContinents"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$[0]").value("Asia"))
               .andExpect(jsonPath("$[1]").value("Africa"))
               .andExpect(jsonPath("$[2]").value("North America"))
               .andExpect(jsonPath("$[3]").value("South America"))
               .andExpect(jsonPath("$[4]").value("Antarctica"))
               .andExpect(jsonPath("$[5]").value("Europe"))
               .andExpect(jsonPath("$[6]").value("Australia"));
    }
}
```

---

### **Conclusion**  
This proposal outlines a straightforward implementation of the `GET /getContinents` endpoint with minimal impact on the existing system. The changes are localized to the controller layer, and the solution is efficient and easy to maintain. Testing ensures the endpoint functions as expected, meeting all acceptance criteria.