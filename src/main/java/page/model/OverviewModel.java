package main.java.page.model;

import main.java.page.utils.Section;

public class OverviewModel {
    private String heading;
    private Section[] sections;

    public OverviewModel(String heading, Section[] sections) {
        this.heading = heading;
        this.sections = sections;
    }

    public String getHeading() {
        return heading;
    }

    public void setHeading(String heading) {
        this.heading = heading;
    }

    public Section[] getSections() {
        return sections;
    }

    public void setSections(Section[] sections) {
        this.sections = sections;
    }
}
