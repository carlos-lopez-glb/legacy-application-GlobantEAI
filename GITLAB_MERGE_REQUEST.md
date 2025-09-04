# Application Modernization - Dependency Updates

**MR Title:** chore: Modernize dependencies and validation framework

## Change Summary
- ✅ Upgraded Spring Boot to 3.2.0 (requires Java 17)
- ✅ Migrated Javax Validation → Jakarta EE 9
- ✅ Replaced JUnit 4 with JUnit Jupiter 5
- ✅ Security patches for Jackson and Commons Lang3
- ✅ Added modern validation test suite

## Technical Details
**Package Changes:**
```diff
- import javax.validation.Validator;
+ import jakarta.validation.Validator;
```

**Validation Improvements:**
```java
// New constraint violation handling
violations.stream()
          .map(v -> "%s: %s".formatted(v.getPropertyPath(), v.getMessage()))
          .collect(Collectors.joining("; "));
```

## Migration Checklist
1. Update local JDK to 17
2. Run `mvn clean install -U`
3. Verify Docker build pipeline
4. Check monitoring for validation errors

## Post-Deployment
- [ ] Update API documentation
- [ ] Monitor validation error rates
- [ ] Schedule Hibernate Validator 8 workshop

## Rollback Plan
1. Revert this MR
2. Use tag v1.2-legacy-deps
3. Run `mvn dependency:purge-local-repository`

## Technical Debt
- Consider Spring Boot 3.3 update Q4 2025
- Improve test coverage to 85%
- Evaluate Commons Lang3 → Lang4 migration
