# Smart System · Selenium test results

**22 passed · 0 failed · 0 errors · 0 skipped**

Completed 22 December 2026 at 02:21 PM IST. JUnit suite time was 25.414 seconds, including setup. Per-case times below exclude browser startup.

[Live public demo](https://www.theparida.com/smart-system/) · Chrome for Testing 159.0.8154.112 on Linux · Java 21 · Selenium 4.29.0 · JUnit 5.11.4

This run checked simulated controls in a fresh browser. It did not exercise physical devices, account authentication, voice input or remote pairing.

| Case | Action | Verified outcome | Result | Seconds |
| --- | --- | --- | --- | ---: |
| SS01 | Exit the introductory tour | Living Room, Sign in and Register are visible | Pass | 0.176 |
| SS02 | Expand and collapse navigation | The expanded state switches on and off | Pass | 0.588 |
| SS03 | Choose Climate then Airflow | Selection follows the chosen tab | Pass | 0.39 |
| SS04 | Move fan slider to both limits | Fan reads Off then Level 5 | Pass | 0.338 |
| SS05 | Navigate forward and back | Office opens then Living Room returns | Pass | 1.046 |
| SS06 | Move simulated lighting to both limits | Brightness reads 0% then 100% | Pass | 0.297 |
| SS07 | Move simulated AC to both limits | Temperature reads 16°C then 30°C | Pass | 0.331 |
| SS08 | Open and close the drapes | The room preview shows both positions | Pass | 0.636 |
| SS09 | Lock and unlock the simulated door | Secured disables door motion and Unlocked enables it | Pass | 0.533 |
| SS10 | Check simulation mode and toggle TV power | Real TV stays unselected at entry, then Standby and Playing appear | Pass | 0.482 |
| SS11 | Select Day, Night and Sunset | Exactly one mood is pressed each time | Pass | 0.434 |
| SS12 | Remove and restore demo layers | All five layer buttons update their pressed states | Pass | 0.466 |
| SS13 | Apply Energy | Lights 25%, AC 27°C, fan level 1 and media standby | Pass | 0.202 |
| SS14 | Apply Security | Door secured, fan and AC off, drapes closed | Pass | 0.157 |
| SS15 | Apply Movie | Lights 15%, media playing, AC 24°C and drapes closed | Pass | 0.223 |
| SS16 | Apply Welcome | Lights 80%, door unlocked, media standby and drapes open | Pass | 0.186 |
| SS17 | Choose Office Work | Lights 100%, AC 24°C and fan level 3 | Pass | 1.942 |
| SS18 | Choose Office Meeting | Lights 70%, blinds half open and fan level 2 | Pass | 2.017 |
| SS19 | Choose Office Presentation | Lights 35%, AC 23°C and blinds closed | Pass | 1.877 |
| SS20 | Choose Office After hours | Lighting and AC off, media standby | Pass | 2.004 |
| SS21 | Cycle through the three setups | Office, Floor and Living Room open in sequence | Pass | 2.563 |
| SS22 | Reopen and exit the tour | Tour entry appears and workspace launch control returns | Pass | 0.266 |

[JUnit XML](TEST-SmartTest.xml) · [Java tests](src/test/java/SmartTest.java)
