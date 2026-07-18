package com.julianrschutz.rules;

import java.util.List;

public class RuleSet {
    private final String name;
    private List<Rule> rules;

    public RuleSet(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void addRule(Rule rule) {
        rules.add(rule);
    }

    public void removeRule(String ruleName) {
        for (Rule rule : rules) {
            if (rule.getName().equals(ruleName)) {
                rules.remove(rule);
                break;
            }
        }
    }

}
