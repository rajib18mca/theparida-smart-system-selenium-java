# THE PARIDA Smart System · Selenium Java

Browser tests for the [Smart System public demonstration](https://www.theparida.com/smart-system/). The suite checks the interface and the simulated room readings shown to a user.

[View the test results](TEST_RESULTS.md) · [JUnit XML](TEST-SmartTest.xml)

## Run locally

Use JDK 17 or newer, Maven 3.9 and Google Chrome. Put a compatible ChromeDriver on PATH or let Selenium Manager locate one. Maven needs access to Maven Central on the first build.

From the directory containing pom.xml run the suite with `mvn test`. Each run starts a clean headless Chrome profile. Run the class in ID order with method parallelism disabled. The workspace and room transitions are shared between tests. Fresh results appear under target/surefire-reports. The report stored at the repository root is a dated snapshot.

| Test IDs | What they check |
| --- | --- |
| SS01–SS05 | Tour exit, navigation rail, tabs, fan and room switching |
| SS06–SS12 | Lighting, temperature, drapes, demo door and TV, moods and layers |
| SS13–SS16 | Energy, Security, Movie and Welcome scenes |
| SS17–SS20 | Office Work, Meeting, Presentation and After hours |
| SS21–SS22 | Floor navigation and tour re-entry |

## Scope and configuration

Use only an authorized demo without connected hardware. No login, account submission, pairing, microphone, physical device or gateway testing is included. Demo TV mode is checked before the screen power test. The suite does not measure animation quality or verify actual appliance behavior.

The default origin is https://www.theparida.com. Use `mvn test -Dbase=https://staging.example.org` only when the same demo is available under /smart-system/. Optional environment variables CHROME_BIN and QA_PROXY select the Chrome executable and HTTP proxy. Leave QA_CONTAINER unset on normal workstations. The isolated Linux test environment used QA_CONTAINER=yes, which disables Chrome sandboxing and accepts untrusted certificates. This run does not validate TLS.
