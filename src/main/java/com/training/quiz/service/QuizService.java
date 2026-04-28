package com.training.quiz.service;

import com.training.quiz.model.Question;
import com.training.quiz.model.QuizResult;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class QuizService {

    private final List<Question> questions = List.of(
        new Question(1,
            "What keyboard shortcut accepts a GitHub Copilot inline suggestion in VS Code?",
            Arrays.asList("Enter", "Tab", "Space", "Ctrl+A"),
            1),
        new Question(2,
            "Which VS Code chat variable gives Copilot access to your entire codebase?",
            Arrays.asList("@file", "@code", "@workspace", "@project"),
            2),
        new Question(3,
            "Where should you place copilot-instructions.md to make it active for a project?",
            Arrays.asList("src/", "root/", ".github/", ".vscode/"),
            2),
        new Question(4,
            "What is the purpose of a .prompt.md file in GitHub Copilot?",
            Arrays.asList(
                "To store chat history",
                "To define reusable, parameterised prompt templates",
                "To configure Copilot settings",
                "To write unit tests"),
            1),
        new Question(5,
            "Which slash command in Copilot Chat generates unit tests for selected code?",
            Arrays.asList("/test", "/generate", "/unit", "/mock"),
            0),
        new Question(6,
            "What does the @terminal chat participant allow you to do?",
            Arrays.asList(
                "Open a new terminal window",
                "Explain terminal errors and suggest shell commands",
                "Install project dependencies automatically",
                "Run the application in one click"),
            1),
        new Question(7,
            "What is MCP (Model Context Protocol) in the context of GitHub Copilot?",
            Arrays.asList(
                "A programming language for AI",
                "A testing framework",
                "A protocol for connecting Copilot to external tools and data",
                "A CI/CD pipeline standard"),
            2),
        new Question(8,
            "What are .agent.md files used for in GitHub Copilot?",
            Arrays.asList(
                "Storing API keys securely",
                "Defining custom Copilot agent modes with specific tools and instructions",
                "Writing user documentation",
                "Configuring Git hooks"),
            1),
        new Question(9,
            "What does the /fix command do in GitHub Copilot Chat?",
            Arrays.asList(
                "Reformats code to match the style guide",
                "Suggests a fix for compiler errors or detected bugs",
                "Runs the debugger automatically",
                "Generates a pull-request description"),
            1),
        new Question(10,
            "What is inline chat in VS Code Copilot (Ctrl+I / Cmd+I)?",
            Arrays.asList(
                "A browser-based chat interface",
                "An in-editor chat overlay for contextual code edits without leaving the file",
                "A terminal-based chat session",
                "A mobile companion feature"),
            1)
    );

    public List<Question> getQuestions() {
        return questions;
    }

    public QuizResult evaluate(Map<String, String> formAnswers) {
        Map<Integer, Integer> submittedAnswers = new HashMap<>();
        for (Map.Entry<String, String> entry : formAnswers.entrySet()) {
            if (entry.getKey().startsWith("answer_")) {
                try {
                    int questionId = Integer.parseInt(entry.getKey().replace("answer_", ""));
                    int selectedOption = Integer.parseInt(entry.getValue());
                    submittedAnswers.put(questionId, selectedOption);
                } catch (NumberFormatException ignored) {
                    // skip non-answer form fields
                }
            }
        }

        long score = questions.stream()
                .filter(q -> q.getCorrectAnswerIndex() == submittedAnswers.getOrDefault(q.getId(), -1))
                .count();

        return new QuizResult((int) score, questions.size(), questions, submittedAnswers);
    }
}
