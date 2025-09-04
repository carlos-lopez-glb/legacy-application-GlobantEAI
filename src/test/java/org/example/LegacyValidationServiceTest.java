package org.example;  
  
import org.junit.jupiter.api.Test;  
import static org.assertj.core.api.Assertions.assertThat;  
  
class LegacyValidationServiceTest {  
    private final LegacyValidationService service = new LegacyValidationService();  
  
    @Test  
    void validInput_returnsNoViolations() {  
        String result = service.validateUser("John Doe", "john@example.com");  
        assertThat(result).isEqualTo("Valid");  
    }  
  
    @Test  
    void invalidEmail_returnsEmailViolation() {  
        String result = service.validateUser("Jane Smith", "invalid-email");  
        assertThat(result).contains("email");  
    }  
  
    @Test  
    void emptyName_returnsNameViolation() {  
        String result = service.validateUser("", "test@domain.com");  
        assertThat(result).contains("name");  
    }  
  
    @Test  
    void longName_returnsSizeViolation() {  
        String longName = "A".repeat(65);  
        String result = service.validateUser(longName, "test@domain.com");  
        assertThat(result).contains("name");  
    }  
}
