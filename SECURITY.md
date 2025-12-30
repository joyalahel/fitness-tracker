# Security Policy

## 🔒 Security Best Practices

This document outlines the security measures implemented in this application and best practices for deployment.

## Implemented Security Features

### 1. **Environment-Based Configuration**

All sensitive data is externalized using environment variables:

- Database credentials
- JWT signing secrets
- API keys and tokens

**Never hardcode credentials in source code.**

### 2. **JWT Authentication**

- Tokens are signed with HS256 algorithm
- Secrets must be at least 256 bits (base64 encoded)
- Tokens are stored in HttpOnly cookies to prevent XSS attacks
- Token expiration is configurable (default: 24 hours)

### 3. **Password Security**

- Passwords are hashed using BCrypt
- No plain-text password storage
- Password validation should be implemented at registration

### 4. **Role-Based Access Control (RBAC)**

- User and Admin roles with specific permissions
- Granular permission system (read, create, update, delete)
- Protected endpoints require appropriate authorities

### 5. **Stateless Sessions**

- No server-side session storage
- JWT tokens contain all necessary authentication information
- Scalable and suitable for microservices architecture

## Security Checklist for Deployment

### Before Deploying to Production

- [ ] Generate a strong JWT secret using `openssl rand -base64 64`
- [ ] Use strong, unique database credentials
- [ ] Enable HTTPS/TLS for all communications
- [ ] Set secure cookie flags (HttpOnly, Secure, SameSite)
- [ ] Configure CORS properly for your frontend domain
- [ ] Implement rate limiting on authentication endpoints
- [ ] Enable database authentication and encryption
- [ ] Set up proper logging and monitoring (without logging sensitive data)
- [ ] Implement input validation and sanitization
- [ ] Keep dependencies up to date
- [ ] Configure proper error handling (don't expose stack traces)
- [ ] Set up database backups and disaster recovery
- [ ] Use a secrets management service (AWS Secrets Manager, HashiCorp Vault, etc.)

### Environment Variables Security

**Development:**
- Use `.env` files (never commit to git)
- Use `application-local.yaml` for local development

**Production:**
- Use platform-specific secret management (AWS Secrets Manager, Azure Key Vault, etc.)
- Use Kubernetes Secrets or Docker Secrets
- Rotate secrets regularly
- Implement least-privilege access

## Known Security Considerations

### CSRF Protection

CSRF protection is currently **disabled** in `SecurityConfig.java`:

```java
.csrf(csrf -> csrf.disable())
```

**Rationale:** This is acceptable for stateless JWT-based APIs where:
- Authentication is via JWT tokens in headers/cookies
- No session-based authentication is used
- All state-changing operations use POST/PUT/DELETE methods

**If you need CSRF protection:**
- Enable CSRF in SecurityConfig
- Implement CSRF token handling in your frontend
- Use Spring Security's CSRF token repository

### Cookie Security

Current cookie configuration in `JwtService.java`:

```java
.httpOnly(true)  // ✅ Prevents XSS attacks
.path("/api/v1") // ✅ Limits cookie scope
.maxAge(24 * 60 * 60) // ✅ 24-hour expiration
```

**For production, add:**

```java
.secure(true)           // Only send over HTTPS
.sameSite("Strict")     // CSRF protection
```

### Token Logging

**Security Fix Applied:** JWT tokens are no longer logged to console.

**Original Issue:**
```java
System.out.println("Generated Token: " + token);  // ❌ SECURITY RISK
```

**Fixed:**
```java
// Token logging removed for security - do not log JWT tokens in production
```

**Never log:**
- JWT tokens
- Passwords (plain or hashed)
- API keys
- Session IDs
- Personal Identifiable Information (PII)

## Dependency Security

### Current Dependencies

- Spring Boot 3.4.5
- Spring Security
- JJWT 0.11.5
- MongoDB Driver

### Recommendations

1. **Regular Updates:** Check for security updates monthly
2. **Vulnerability Scanning:** Use tools like:
   - OWASP Dependency-Check
   - Snyk
   - GitHub Dependabot
3. **Audit Dependencies:** Review transitive dependencies

### Known Vulnerabilities

Check for updates to JJWT library:
```bash
./mvnw versions:display-dependency-updates
```

## Reporting Security Vulnerabilities

If you discover a security vulnerability, please:

1. **DO NOT** open a public GitHub issue
2. Email security concerns to: [your-security-email@example.com]
3. Provide detailed information:
   - Description of the vulnerability
   - Steps to reproduce
   - Potential impact
   - Suggested fix (if available)

We will respond within 48 hours and work with you to address the issue.

## Security Updates

This section will be updated with security patches and advisories.

### Version History

- **v0.0.1-SNAPSHOT** (Current)
  - Initial secure configuration
  - Environment-based secrets
  - JWT authentication
  - RBAC implementation

## Additional Resources

- [OWASP Top 10](https://owasp.org/www-project-top-ten/)
- [Spring Security Documentation](https://spring.io/projects/spring-security)
- [JWT Best Practices](https://tools.ietf.org/html/rfc8725)
- [MongoDB Security Checklist](https://docs.mongodb.com/manual/administration/security-checklist/)

## Compliance

Consider implementing additional security measures based on your compliance requirements:

- **GDPR:** User data protection and privacy
- **HIPAA:** Healthcare data security (if applicable)
- **PCI DSS:** Payment card data security (if applicable)
- **SOC 2:** Security and availability controls

---

**Last Updated:** [Current Date]

**Security Contact:** [your-security-email@example.com]
