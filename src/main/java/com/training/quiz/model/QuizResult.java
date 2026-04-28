package com.training.quiz.model;

import java.util.List;
import java.util.Map;

public class QuizResult {

    private int score;
    private int total;
    private int percentage;
    private List<Question> questions;
    private Map<Integer, Integer> submittedAnswers; // questionId -> selected option index

    public QuizResult(int score, int total, List<Question> questions, Map<Integer, Integer> submittedAnswers) {
        this.score = score;
        this.total = total;
        this.percentage = total > 0 ? (score * 100) / total : 0;
        this.questions = questions;
        this.submittedAnswers = submittedAnswers;
    }

    public int getScore() { return score; }
    public int getTotal() { return total; }
    public int getPercentage() { return percentage; }
    public List<Question> getQuestions() { return questions; }
    public Map<Integer, Integer> getSubmittedAnswers() { return submittedAnswers; }

    public String getGrade() {
        if (percentage >= 90) return "Excellent!";
        if (percentage >= 70) return "Good Job!";
        if (percentage >= 50) return "Keep Practising";
        return "Needs Improvement";
    }

    public boolean isCorrect(int questionId) {
        int submitted = submittedAnswers.getOrDefault(questionId, -1);
        return questions.stream()
                .filter(q -> q.getId() == questionId)
                .findFirst()
                .map(q -> q.getCorrectAnswerIndex() == submitted)
                .orElse(false);
    }
}
