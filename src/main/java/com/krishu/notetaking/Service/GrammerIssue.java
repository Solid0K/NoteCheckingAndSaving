package com.krishu.notetaking.Service;

import java.util.List;

public class GrammerIssue {
    private String message;
    private String incorrectText;
    private List<String> suggestions;

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getIncorrectText() {
        return incorrectText;
    }

    public void setIncorrectText(String incorrectText) {
        this.incorrectText = incorrectText;
    }

    public List<String> getSuggestions() {
        return suggestions;
    }

    public void setSuggestions(List<String> suggestions) {
        this.suggestions = suggestions;
    }
}
