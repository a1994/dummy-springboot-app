### OpenSpec Task Breakdown for SCRUM-5: Add GET /getContinents Endpoint

---

#### **1. Task Breakdown**  
**Step-by-Step Implementation Plan:**

1. **Update `HelloController.java`**:  
   - Add a new method `getContinents()` annotated with `@GetMapping("/getContinents")`.  
   - Define a `private static final List<String> CONTINENTS` containing the 7 continents.  
   - Ensure the method returns the `CONTINENTS` list.  

2. **Update `HelloControllerTest.java` (Optional but Recommended)**:  
   - Add a new test case to verify the `GET /getContinents` endpoint.  
   - Assert that the response is a JSON array with the correct continent names and HTTP status `200 OK`.  

3. **Build and Test the Application**:  
   - Run the application locally to ensure the new endpoint is accessible.  
   - Use a tool like Postman or cURL to manually test the endpoint.  

4. **Commit and Push Changes**:  
   - Commit changes to the repository with a descriptive commit message.  
   - Push changes to the `main` or `develop` branch as per the project's workflow.  

5. **Documentation Update (Optional)**:  
   - Update API documentation (e.g., Swagger or OpenAPI) to include the new endpoint.  

---

#### **2. Implementation Order**  
1. Modify `HelloController.java` to add the new endpoint.  
2. Add corresponding test cases in `HelloControllerTest.java`.  
3. Test the application locally.  
4. Commit and push changes.  
5. Update documentation (if applicable).  

---

#### **3. File-Level Changes**  
**File: `src/main/java/com/example/demo/controller/HelloController.java`**  
- **Changes**:  
  - Add the `CONTINENTS` constant list.  
  - Add the `getContinents()` method with `@GetMapping("/getContinents")`.  

**Example Code**:  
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

    @GetMapping("/hello")
    public String hello() {
        return "Hello, World!";
    }

    @GetMapping("/getContinents")
    public List<String> getContinents() {
        return CONTINENTS;
    }
}
```

**File: `src/test/java/com/example/demo/controller/HelloControllerTest.java`**  
- **Changes**:  
  - Add a new test method ` testGetContinentsEndpoint()` to verify the response.  

**Example Code**:  
```java
package com.example.demo.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.Arrays;

@WebMvcTest(HelloController.class)
public class HelloControllerTest {

    @Autowired
    private MockMvc mockMvc;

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
}
```

---

#### **4. Testing Strategy**  
1. **Unit Testing**:  
   - Use `HelloControllerTest.java` to verify the endpoint returns the correct JSON array and HTTP status `200 OK`.  

2. **Manual Testing**:  
   - Start the Spring Boot application locally.  
   - Use Postman or cURL to send a `GET` request to `/api/getContinents`.  
   - Verify the response matches the expected JSON array.  

3. **Integration Testing**:  
   - Ensure the endpoint works seamlessly with the existing application without breaking other functionalities.  

---

#### **5. Edge Cases**  
1. **Empty Response**:  
   - Verify that the endpoint always returns a non-empty array (since the list is hardcoded, this should not occur).  

2. **Case Sensitivity**:  
   - Ensure the continent names are consistent in casing (e.g., "North America" vs. "north america").  

3. **Special Characters**:  
   - Ensure no special characters or unexpected formatting are present in the response.  

4. **Performance**:  
   - Test the endpoint under load to ensure it performs efficiently (though this is a low-risk scenario due to the simplicity of the endpoint).  

---

#### **6. Final Deliverables**  
- Updated `HelloController.java` with the new endpoint.  
- Updated `HelloControllerTest.java` with test cases for the new endpoint.  
- Verified functionality via manual and automated tests.  
- Changes committed and pushed to the repository.  

This breakdown ensures the feature is implemented systematically, tested thoroughly, and integrated smoothly into the existing system.