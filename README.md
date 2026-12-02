# CampCare Core

![CI](https://github.com/tsahyoun-art/campcare-ci/actions/workflows/ci.yml/badge.svg)

Core business rules of **CampCare**, our Software Engineering team project (Group 4):

- `FamilyRegistry` – registers families and rejects a second registration with the same ID number; search by ID, name or phone.
- `TentAllocator` – assigns families to tents without exceeding capacity and reports occupancy (free / occupied / full).
- `DistributionService` – records received aid, prevents double aid and rejects non-eligible families.

## Run locally

```bash
mvn checkstyle:check   # code style
mvn verify             # tests + coverage check (fails below 70%)
mvn package            # builds target/campcare-core-1.0.0.jar
```

The coverage report is written to `target/site/jacoco/index.html`.

## CI/CD Pipeline

The pipeline is defined in `.github/workflows/ci.yml` and runs with **GitHub Actions**.

**Triggers:** every `push` to `main` and every `pull_request` targeting `main`.

**Jobs (in order, using `needs`):**

| # | Job | What it does | Runs after |
|---|-----|--------------|------------|
| 1 | **lint** | Runs Checkstyle (`config/checkstyle.xml`): unused imports, naming, braces, line length 120 | – |
| 2 | **test** | Runs all JUnit 5 tests with `mvn verify`; JaCoCo fails the build if line coverage is below **70%**; uploads the coverage report | lint |
| 3 | **build** | Packages the JAR with `mvn package` and uploads it as an artifact | test |

- **Matrix:** the test job runs on Java 17 and Java 21.
- **Cache:** `actions/setup-java` with `cache: maven` caches `~/.m2`, so dependencies are not downloaded on every run.
- **Artifacts:** coverage report (`coverage-report-java-17/21`) and the JAR (`campcare-core-jar`) can be downloaded from the run page.
- **Team rule:** keep `main` green – a red pipeline is fixed before any new feature is merged.

### Secrets

This pipeline needs **no secrets** because it only checks, tests and builds. Passwords are never committed to the repository.
When we add deployment or a database later, values such as `DB_PASSWORD` or `JWT_SECRET` will be added in
**Settings → Secrets and variables → Actions** and used in the workflow as `${{ secrets.DB_PASSWORD }}`.

### Screenshots

Screenshots of the green pipeline are in the [`docs`](docs/) folder.
Last green run: https://github.com/tsahyoun-art/campcare-ci/actions/runs/46963210800
