package com.julianrschutz.Agent;

import java.util.List;

import com.julianrschutz.git.GitDiffReader;
import com.julianrschutz.git.changedFile;

/**
 * Hello world!
 *
 */
public class App {
    public static void main(String[] args) {
        String repoName = args[0];
        GitDiffReader diffReader = new GitDiffReader(repoName);
        List<changedFile> changedFiles = diffReader.getChangedFiles();

    }
}
