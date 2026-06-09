package com.krishu.notetaking.Service;

import org.languagetool.JLanguageTool;
import org.languagetool.Languages;
import org.languagetool.language.AmericanEnglish;
import org.languagetool.rules.RuleMatch;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
public class GrammerService {
    private final JLanguageTool tool;

    public GrammerService() {
        this.tool = new JLanguageTool(Languages.getLanguageForShortCode("en-US"));
    }

    public List<GrammerIssue> getIssues(String text) throws IOException {
        List<RuleMatch> matches=tool.check(text);
        List<GrammerIssue> issues=new ArrayList<>();
        for(RuleMatch match:matches){
            GrammerIssue issue=new GrammerIssue();
            issue.setMessage(match.getMessage());
            issue.setIncorrectText(text.substring(match.getFromPos(), match.getToPos()));
            issue.setSuggestions(match.getSuggestedReplacements().stream().limit(5).toList());
            issues.add(issue);
        }
        return issues;
    }
}
