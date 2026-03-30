# Security Policy

## Reporting a Vulnerability

Please do **NOT** open a public issue for security vulnerabilities.

Instead, please report security vulnerabilities by emailing:
- **Security Team**: security@yourorg.example.com
- Or use GitHub's [Security Advisory](https://docs.github.com/en/code-security/security-advisories/guidance-on-reporting-and-writing-information-about-vulnerabilities)

When reporting a vulnerability, please include:
- Description of the vulnerability
- Steps to reproduce
- Impact assessment
- Potential fix (if available)

We request that you give us reasonable time to address the vulnerability before public disclosure.

## Security Guidelines

For security best practices and guidelines related to using this engine, see [SECURITY.md](../SECURITY.md).

## Supported Versions

| Version | Supported |
|---------|-----------|
| 1.0.x   | ✅ Yes    |
| < 1.0   | ❌ No     |

## Security Updates

Security patches will be released as soon as possible and announced in our [Security Advisories](https://github.com/YOUR_USERNAME/2D_GAME_ENGINE/security/advisories).

## Dependencies

We use several open-source dependencies. Check for vulnerabilities:

```bash
./gradlew dependencyCheckAnalyze
```

Keep up-to-date with dependency updates shown in Dependabot alerts.

## Additional Security Resources

- [OWASP Java Security](https://cheatsheetseries.owasp.org/cheatsheets/Java_Security_Cheat_Sheet.html)
- [Java Security Best Practices](https://www.oracle.com/java/technologies/security/)
