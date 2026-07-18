package com.julianrschutz.rules;

public class Rule {
    private final String name;
    private final String rule;

    public Rule(String name, String rule) {
        this.name = name;
        this.rule = rule;
    }

    public String getName() {
        return name;
    }

    public String getRule() {
        return rule;
    }
}
