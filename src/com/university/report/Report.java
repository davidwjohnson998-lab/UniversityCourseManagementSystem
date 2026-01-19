package com.university.report;

public abstract class Report {

    protected String title;

    public Report(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public abstract void generate();
}

