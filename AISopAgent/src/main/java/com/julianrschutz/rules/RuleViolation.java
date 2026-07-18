package com.julianrschutz.rules;

import java.util.List;

public class RuleViolation {

    private String ruleName;
    private boolean compliant;
    private String explanation;
    private List<String> affectedFiles;

    public RuleViolation(String ruleName,
            boolean compliant,
            String explanation,
            List<String> affectedFiles) {
        this.ruleName = ruleName;
        this.compliant = compliant;
        this.explanation = explanation;
        this.affectedFiles = affectedFiles;
    }

}
