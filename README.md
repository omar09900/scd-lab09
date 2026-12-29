# SCD Student Result System

Java 17 console app. Grades: A 80+, B 70+, C 60+, D 50+, F below 50. Pass mark: 50.

## Push to GitHub

Create an **empty** repository on GitHub (no README, .gitignore or licence). Then run these in the VS Code terminal, inside the folder that contains `pom.xml`:

```bash
git init
git add .
git commit -m "SCD Lab 09: Student Result System with CI/CD"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/YOUR_REPOSITORY.git
git push -u origin main
```

If Git asks who you are, run these once, then commit again:

```bash
git config --global user.name "YOUR_USERNAME"
git config --global user.email "YOUR_EMAIL"
```

## Get release.exe

1. Open the repository's **Actions** tab and open the **Build Windows EXE** run.
2. After it succeeds, download **release-exe** under **Artifacts**.
3. Extract the downloaded ZIP to get `release.exe`.
4. Run `release.exe` to install, then open **StudentResultSystem** from the Start menu.

Manual run: **Actions > Build Windows EXE > Run workflow**.

## Run locally (optional, needs JDK 17+ and Maven)

```bash
mvn clean package
java -jar target/student-result-system-1.0.0.jar
```
