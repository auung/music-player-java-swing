package main.java.model;

public class SidePanelModel {
    private String logo;
    private String[][] navs;

    public SidePanelModel(String logo, String[][] navs) {
        this.logo = logo;
        this.navs = navs;
    }

    public String getLogo() {
        return logo;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public String[][] getNavs() {
        return navs;
    }

    public void setNavs(String[][] navs) {
        this.navs = navs;
    }
}
