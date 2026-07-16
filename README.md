# Demo Jenkins QA Pipeline

A tiny but real Maven project you can wire up to your freshly installed Jenkins to
practice building a pipeline the way a company would: unit tests → UI/Selenium
tests → archived results.

## What's in here

- `Calculator.java` — dummy "app under test" (add/subtract/multiply/divide)
- `CalculatorTest.java` — JUnit unit tests for it
- `GoogleSearchTest.java` — TestNG + Selenium test that opens example.com headless
- `testng.xml` — TestNG suite file grouping the Selenium tests
- `pom.xml` — Maven build file wiring it all together
- `Jenkinsfile` — the pipeline definition itself

## Prerequisites on your machine

1. **Java 17+** and **Maven 3.9+** installed and on PATH.
2. **Google Chrome** installed (WebDriverManager auto-downloads the matching
   chromedriver — you don't need to install that separately).
3. **Git** installed.
4. Jenkins already installed and running (you said this part's done ✅).

## Step 1 — Turn this into a git repo

```bash
cd demo-jenkins-qa
git init
git add .
git commit -m "Initial commit: demo QA pipeline project"
```

Push it to GitHub/GitLab if you want Jenkins to pull from a remote — or you can
point Jenkins straight at this local folder path if you're keeping everything
on one machine.

## Step 2 — Configure Jenkins global tools

In Jenkins: **Manage Jenkins → Tools**

- Under **Maven installations**: add one named exactly `Maven-3.9`
  (check "Install automatically" or point it at your local Maven install).
- Under **JDK installations**: add one named exactly `JDK-17`
  (same deal — auto-install or point at your local JDK).

These names must match what's in the `Jenkinsfile`'s `tools {}` block, or the
build will fail immediately with "tool not found."

## Step 3 — Confirm required plugins are installed

Go to **Manage Jenkins → Plugins → Available plugins** and make sure these
are installed (most are installed by default):

- Git
- Pipeline
- Maven Integration
- JUnit (bundled with Jenkins core — no action needed)

## Step 4 — Create the pipeline job

1. **New Item → Pipeline**, name it something like `demo-qa-pipeline`.
2. Under **Pipeline**, set **Definition** to `Pipeline script from SCM`.
3. **SCM**: Git → paste your repo URL (or local path like `file:///home/you/demo-jenkins-qa`).
4. **Script Path**: `Jenkinsfile` (default, since it's in the repo root).
5. Save.

## Step 5 — Run it

Click **Build Now**. Watch the stage view — you'll see:

```
Checkout → Build → Unit Tests → Selenium Smoke Suite → Archive Artifacts
```

If a stage fails, click into it to see the console log for that specific step —
this is exactly how you'd triage a failing build at a company: find the red
stage first, don't reread the whole log top to bottom.

## Step 6 — Look at the results

- **Test Result Trend** appears on the job's main page once you've run it a
  couple of times — shows pass/fail history over builds.
- Click into a build → **Test Result** to see which specific test methods
  passed or failed.
- **Archived artifacts** on the build page contain the raw XML reports.

## Where to go from here

Once this baseline works, natural next steps to practice (and good interview
talking points):
- Add a webhook trigger instead of manual "Build Now" (GitHub → Jenkins).
- Add a parallel stage so unit tests and static analysis run at the same time.
- Add SonarQube for static analysis and a quality gate that blocks the pipeline.
- Add Allure reporting for richer, screenshot-attached UI test reports.
- Run the Selenium stage across multiple browsers using a Selenium Grid or
  Docker agents, in parallel.
