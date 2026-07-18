package com.julianrschutz.llm;

import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;

import com.julianrschutz.git.changedFile;
import com.julianrschutz.rules.Rule;
import com.julianrschutz.rules.RuleViolation;

import java.util.ArrayList;
import java.util.List;

public class LLMClient {

    private final OpenAIClient client;

    public LLMClient(OpenAIClient client) {
        this.client = client;
    }

    public List<RuleViolation> checkCompliance(
            List<changedFile> changedFiles,
            List<Rule> rules) {

        List<RuleViolation> results = new ArrayList<>();

        for (Rule rule : rules) {

            RuleViolation result = evaluateRule(rule, changedFiles);

            results.add(result);
        }

        return results;
    }

    public RuleViolation evaluateRule(Rule rule, List<changedFile> changedFiles) {
        return null;
    }

}
