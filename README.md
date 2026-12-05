# RBP Automation

Test automation framework for the [Restful Booker Platform](https://github.com/mwinteringham/restful-booker-platform). A hands-on project for practicing UI and API test automation, CI/CD and test reporting.

[![Automated tests](https://github.com/eugustovskiy/rbp-automation/actions/workflows/tests.yml/badge.svg?branch=main)](https://github.com/eugustovskiy/rbp-automation/actions/workflows/tests.yml)
[![Allure report](https://img.shields.io/badge/Allure-live%20report-blueviolet)](https://eugustovskiy.github.io/rbp-automation/)

> Work in progress: the framework and the CI pipeline are in place, the test suite is growing.

## Tech stack

Java 21 · Maven · REST Assured · TestNG · Allure · Docker · GitHub Actions

UI layer: Selenium WebDriver today, migrating to Playwright.

## How it works

On every push to `main` and every pull request, GitHub Actions:

1. checks out the application under test, pinned to a specific commit;
2. builds it and starts it with Docker Compose;
3. waits until the application is ready;
4. runs the tests in headless Chrome;
5. builds an [Allure report](https://eugustovskiy.github.io/rbp-automation/) with test history and publishes it to GitHub Pages (`main` only).

## Run locally

Requirements: JDK 21, Maven, Chrome, and the application running locally (see the [application README](https://github.com/mwinteringham/restful-booker-platform#readme); the site is available at `http://localhost:3003`).

```
mvn clean test -Dbooking.url=http://localhost:3003
```

Any value from `src/test/resources/config.properties` can be overridden with `-D`, for example `-Dbrowser.headless=true`.

Generate the Allure report:

```
mvn allure:report
```

## Roadmap

- [ ] Migrate the UI tests from Selenium to Playwright (Java)
- [ ] API tests for the booking flow with REST Assured
- [ ] More meaningful UI scenarios (admin login, room booking)
