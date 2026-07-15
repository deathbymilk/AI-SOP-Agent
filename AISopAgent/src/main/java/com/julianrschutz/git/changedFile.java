package com.julianrschutz.git;

public class changedFile {
    private final String fileName;
    private final String oldContent;
    private final String newContent;

    public changedFile(String fileName,
            String oldContent,
            String newContent) {

        this.fileName = fileName;
        this.oldContent = oldContent;
        this.newContent = newContent;
    }

    public String getFileName() {
        return fileName;
    }

    public String getOldContent() {
        return oldContent;
    }

    public String getNewContent() {
        return newContent;
    }
}
