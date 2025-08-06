package org.example.MISC.actions;

import static com.sun.beans.introspect.PropertyInfo.Name.description;
import static org.testng.AssertJUnit.assertEquals;
import io.restassured.response.Response;

public class AssertActions {

    public void verifyStatuscode(Response response) {
        assertEquals(String.valueOf(String.valueOf(response.getStatusCode()).startsWith("20")),
                true, "value of status code is" + response.getStatusCode());
    }
        public void verifyResponseBody (String actual, String expected, String description) {
            assertEquals(actual, expected, description);
        }
            public void verifyResponseBody ( float actual, float expected, String description) {
                assertEquals(description, expected, actual);
            }
                public void ResponseBody ( int actual, int expected, String description) {
                    assertEquals(String.valueOf(actual), expected, description);
                }
                    public void ResponseBody ( double actual, double expected, String description) {
                        assertEquals(description, expected, actual);
                    }

                    }

