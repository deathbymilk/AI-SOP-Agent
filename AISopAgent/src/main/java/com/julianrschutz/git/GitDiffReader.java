package com.julianrschutz.git;

import org.eclipse.jgit.api.Git;
import org.eclipse.jgit.diff.DiffEntry;
import org.eclipse.jgit.diff.DiffFormatter;
import org.eclipse.jgit.lib.ObjectId;
import org.eclipse.jgit.lib.ObjectLoader;
import org.eclipse.jgit.lib.Repository;
import org.eclipse.jgit.revwalk.RevCommit;
import org.eclipse.jgit.revwalk.RevWalk;
import org.eclipse.jgit.storage.file.FileRepositoryBuilder;
import org.eclipse.jgit.treewalk.TreeWalk;
import org.eclipse.jgit.util.io.DisabledOutputStream;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class GitDiffReader {
    private final List<changedFile> changedFiles = new ArrayList<>();

    /* Loads a given git repository */
    public GitDiffReader(String repositoryPath) {
        try {
            FileRepositoryBuilder builder = new FileRepositoryBuilder();
            Repository repository = builder.setGitDir(new File(repositoryPath))
                    .readEnvironment()
                    .findGitDir()
                    .build();

            loadLatestDiff(repository);

        } catch (Exception e) {
            System.out.println("Error fetching repo");
        }
    }

    /*
     * Loads the most recent commit and its parent commit then calls the diffchecker
     */
    private void loadLatestDiff(Repository repository) throws Exception {

        ObjectId headId = repository.resolve("HEAD");

        try (RevWalk revWalk = new RevWalk(repository)) {

            RevCommit headCommit = revWalk.parseCommit(headId);

            if (headCommit.getParentCount() == 0) {
                return; // Initial commit
            }

            RevCommit previousCommit = revWalk.parseCommit(headCommit.getParent(0));

            try (DiffFormatter diffFormatter = new DiffFormatter(DisabledOutputStream.INSTANCE)) {

                diffFormatter.setRepository(repository);

                List<DiffEntry> diffs = diffFormatter.scan(
                        previousCommit.getTree(),
                        headCommit.getTree());

                for (DiffEntry diff : diffs) {

                    String oldContent = "";
                    String newContent = "";

                    if (diff.getChangeType() != DiffEntry.ChangeType.ADD) {
                        oldContent = readFileFromCommit(
                                repository,
                                previousCommit,
                                diff.getOldPath());
                    }

                    if (diff.getChangeType() != DiffEntry.ChangeType.DELETE) {
                        newContent = readFileFromCommit(
                                repository,
                                headCommit,
                                diff.getNewPath());
                    }

                    changedFiles.add(new changedFile(
                            diff.getNewPath(),
                            oldContent,
                            newContent));
                }
            }
        }
    }

    /*
     * Reads files from both commits and returns a list of changed files with their
     * changes
     */
    private String readFileFromCommit(Repository repository,
            RevCommit commit,
            String path) throws IOException {

        try (TreeWalk treeWalk = TreeWalk.forPath(repository, path, commit.getTree())) {

            if (treeWalk == null) {
                return "";
            }

            ObjectId objectId = treeWalk.getObjectId(0);

            ObjectLoader loader = repository.open(objectId);

            return new String(loader.getBytes(), StandardCharsets.UTF_8);
        }
    }

    public List<changedFile> getChangedFiles() {
        return changedFiles;
    }
}
