# Release checklist

- [ ] Pin exact GeckoView version; remove dynamic `133.+`.
- [ ] Add and verify Gradle wrapper files.
- [ ] Run `./gradlew test`.
- [ ] Run `./gradlew assembleDebug` and install on a physical device.
- [ ] Implement and verify actual private-session isolation.
- [ ] Implement GPC/RFP and pass instrumented engine-level tests.
- [ ] Implement content blocking and prove it with network tests.
- [ ] Implement permission prompts and persistent/temporary grants.
- [ ] Implement download safety and lifecycle handling.
- [ ] Implement encrypted vault and biometric gating, if retained in scope.
- [ ] Implement session restore without restoring private data.
- [ ] Review privacy disclosures and threat model.
- [ ] Test supported Android versions and device sizes.
- [ ] Create release keystore outside source control.
- [ ] Run full regression suite before considering R8.
- [ ] Verify F-Droid GeckoView dependency policy with maintainers.
