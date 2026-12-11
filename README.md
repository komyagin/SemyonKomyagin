# SemyonKomyagin

Homework from the QA Automation bootcamp at EPAM Training Center — my work **as
a student** (2020). Nine assignments, each one a step up: from "what is a test
run" to a small test automation framework with BDD and API layers.

The same course later became [TestJobs](https://github.com/komyagin/TestJobs),
which I maintain as a teacher — this repository is where I sat on the other
side of the check.

## Homeworks

| # | Topic                              | What's inside                                        |
| - | ---------------------------------- | ---------------------------------------------------- |
| 1 | Test runs and project structure    | TestNG, JUnit, Maven; tests over a `calculator.jar`  |
| 2 | UI automation, Selenium, locators  | raw Selenium over the [JDI demo site][jdi]           |
| 3 | Page Objects, steps, best practices| page classes, DataProviders, soft asserts            |
| 4 | TAF architecture, design patterns  | layers, listeners, Allure `@Step` reporting          |
| 5 | CI with Jenkins, Allure reports    | the hw4 suite wired for CI, Allure lifecycle         |
| 6 | BDD, TDD, Cucumber                 | feature files + step definitions                     |
| 7 | JDI Light framework                | declarative pages and components                     |
| 8 | SOAP API with SoapUI               | `hw8/` — a SoapUI project file, no Java             |
| 9 | REST API with REST Assured         | [Yandex Speller][speller] API, data-driven           |

UI homeworks (2–7) run against the public [JDI demo site][jdi] in headless
Chrome; hw9 hits the live [Yandex Speller][speller] API.

## Running

Requirements: JDK 17+, Chrome. The driver binary is resolved by Selenium
Manager (bundled with Selenium).

One homework does not run today. hw7 is built on JDI Light 1.4.4, which
acquires its driver through the WebDriverManager it ships with (5.0.3); that
version asks `chromedriver.storage.googleapis.com/LATEST_RELEASE_*`, an endpoint
retired along with old Chrome, so every attempt 404s and the suite dies in
setUp with `Can't get WebDriver: chrome`. What does not fix it: pointing
`webdriver.chrome.driver` at a local binary (JDI does not consult it here),
setting JDI's own `driver.path`, or putting a current WebDriverManager on the
classpath (JDI 1.4.4 is compiled against the 5.0.3 API). JDI 1.6 would fix the
driver problem but does not initialize these page objects — see
[komyagin/TestJobs#18](https://github.com/komyagin/TestJobs/pull/18). So hw7 is
a record of how the framework was used in 2020, not a runnable suite; CI gates
hw1, hw9 and hw2 instead.

```bash
mvn test                       # hw1 — calculator, no browser, no network
mvn test -Phw2-all-tests       # any homework by profile
mvn test -Phw9-all-tests       # REST API homework
```

Profiles: `hw1-all-tests`, `hw1-addition-and-subtraction`,
`hw1-multiplication-and-division`, `hw2-all-tests`, `hw2-exercise1`,
`hw2-exercise2`, `hw3-all-tests`, `hw3-exercise1`, `hw3-exercise2`,
`hw4-all-tests`, `hw4-exercise1`, `hw4-exercise2`, `hw5-all-tests`,
`hw6-all-tests`, `hw7-all-tests`, `hw9-all-tests`.

CI compiles everything and runs the three suites that hold up on a shared runner:
hw1, hw9, and hw2 (headless Chrome, which GitHub runners already ship). The
heavier UI homeworks exercise a lot more of the demo site and are run locally.

## Tech notes

- Java 17, TestNG, Selenium 4, Cucumber 7, JDI Light 1.4, REST Assured 5, Allure 2.
- Selenium is pinned to 4.10.x with a small `selenium-opera-driver` 4.4.0
  dependency: JDI Light 1.4.4 instantiates `OperaOptions` on startup, and the
  artifact carrying it was removed from Selenium after 4.4.0.
- Surefire is pinned to 3.5.x: homework selection is one TestNG suite XML per
  Maven profile, and 3.6 dropped `suiteXmlFiles`.

## License

MIT — see [LICENSE](LICENSE).

[jdi]: https://jdi-testing.github.io/jdi-light/index.html
[speller]: https://yandex.com/dev/spellcheck/
