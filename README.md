# GitHub Copilot Knowledge Quiz

A simple Spring Boot web application used as the **prerequisite exercise** before the Kata.

Participants should either build this app themselves (the real learning!) or clone this repo if they didn't have time.

---

## What it Does

- Displays 10 multiple-choice questions about **GitHub Copilot features**
- Lets participants submit all answers at once
- Shows a score, grade, and per-question review with correct/wrong highlights

---

## Quick Start

### Prerequisites
- **Java 17+** (`java -version`)
- **Maven 3.8+** (`mvn -version`)

### Run

```bash
cd quiz-app
mvn spring-boot:run
```

Then open **http://localhost:8080** in your browser.

---

## Build & Package

```bash
mvn clean package
java -jar target/copilot-quiz-1.0.0.jar
```

---

## Project Structure

```
quiz-app/
├── pom.xml
└── src/main/
    ├── java/com/training/quiz/
    │   ├── QuizApplication.java          # Spring Boot entry point
    │   ├── controller/QuizController.java # GET / and POST /submit
    │   ├── model/
    │   │   ├── Question.java             # Question POJO
    │   │   └── QuizResult.java           # Result with score / grade helpers
    │   └── service/QuizService.java      # Holds questions, evaluates answers
    └── resources/
        ├── application.properties
        ├── templates/
        │   ├── quiz.html                 # Quiz form (Thymeleaf)
        │   └── result.html              # Score + answer review (Thymeleaf)
        └── static/css/style.css         # Dark GitHub-inspired theme
```

---

## Kata Connection

This quiz app is the **starting codebase for the Kata**.

During the Kata, participants will create a **custom GitHub Copilot agent** that helps them:
- Add new quiz questions via a prompt
- Generate REST endpoints
- Review and improve quiz code

See `kata/README.md` for the full Kata instructions.
