# rbp-automation

Portfolio project: UI and API test automation for the Restful Booker Platform (https://github.com/mwinteringham/restful-booker-platform). The owner is practicing automation skills; the UI layer is planned to move from Selenium to Playwright.

## Stack
Java 21, Maven, TestNG, Selenium (current UI layer), REST Assured, Allure. Playwright is planned, not present yet.

## Commands
- Run tests locally (the app must already be running from a local clone of the platform via `build_locally.sh`, site at `http://localhost:3003`):
  `mvn clean test -Dbooking.url=http://localhost:3003`
- Build the Allure report: `mvn allure:report` (output in `target/site/allure-maven-plugin`).
- Every key in `src/test/resources/config.properties` can be overridden with `-D` (`ConfigManager` checks system properties first), e.g. `-Dbrowser.headless=true`.

## CI (`.github/workflows/tests.yml`)
- Triggers: push to `main`, pull requests, manual run, nightly at 03:17 UTC.
- The app under test is pinned by commit in `RBP_REF`. Its jars are built with JDK 26, our tests run on JDK 21 (two `setup-java` steps, in that order).
- In Docker the site is on `http://localhost` (port 80); locally it is on port 3003. CI passes `-Dbooking.url=http://localhost -Dbrowser.headless=true`.
- Readiness is a retry loop with curl, not a fixed sleep. Plain `curl --retry` does not retry connection resets (exit code 56).
- Allure history lives in `history.jsonl` on the `gh-pages` branch, restored before and saved after each report build. The report is published to GitHub Pages from `main` only.
- Allure report version is pinned to 3.33.0 in `pom.xml`: the default 3.4.1 rendered blank test pages.
- Do not use `simple-elf/allure-report-action`: its Docker base image no longer exists.

## Code conventions
- New tests go into `com.eugen.rbp.ui.*` or `com.eugen.rbp.api.*` and extend `BaseUiTest` / `BaseApiTest`. `testng.xml` selects tests by package, so new classes need no registration.
- Every test needs `@Severity` and `@Description` for Allure.

## Git
- Commit messages in English with a type prefix: `feat`, `test`, `build`, `ci`, `docs`, `chore`.
- No `Co-Authored-By` or session-link trailers in new commits.
- Claude may commit locally. The owner pushes from IntelliJ IDEA.
- Line endings are LF (`.gitattributes`); CRLF warnings on Windows are expected.

## Known gaps
- Only one UI test (`HomePageTest`). It checks very little.
- `booking.url` in `config.properties` points to `localhost:3000/booking` (the booking API), not the UI at `3003`.

## Working with the owner
- Talk to the owner in Russian; code, commits and README stay in English.
- The owner is learning: say briefly what you change and why.
