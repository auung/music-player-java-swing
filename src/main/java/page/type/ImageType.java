package main.java.page.type;

public enum ImageType {
    PNG(true), JPEG(false);

    public final boolean hasTransparency;

    ImageType(boolean hasTransparency) {
        this.hasTransparency = hasTransparency;
    }
}
