package main.java.view.utils.btn;

public class NavBtnBuilder {
    public NavBtn navBtn;

    public NavBtnBuilder() {
        reset();
    }

    private void reset() {
        navBtn = new NavBtn();
    }

    public NavBtnBuilder addText(String text) {
        navBtn.addText(text);
        return this;
    }

    public NavBtnBuilder addIcon(String icon) {
        navBtn.addIcon(icon);
        return this;
    }

    public NavBtn build() {
        NavBtn btn = navBtn;
        reset();
        return btn;
    }
}
