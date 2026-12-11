# Security

## Status

This repository is an early functional browser shell. It is not yet ready for a security-sensitive production release.

## Reporting

Replace the placeholder project contact with a monitored security contact before public release. Do not publish private vulnerability details in public issue trackers.

## Release requirements

- Pin exact dependency versions and review dependency provenance.
- Keep R8 disabled until GeckoView keep rules and a complete regression pass are verified.
- Verify GPC and RFP in instrumented tests against the shipped GeckoView version.
- Implement and test download restrictions, site permissions, encrypted storage, and profile isolation.
- Never commit signing keys or credentials.
- Track GeckoView security releases and update promptly.
