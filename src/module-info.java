module music.player.swing {
    requires java.datatransfer;
    requires java.desktop;
    requires java.sql;
    requires transitive javafx.base;
    requires transitive javafx.media;
    requires transitive javafx.swing;
    requires transitive jl;
    requires transitive net.coobird.thumbnailator;
    requires transitive spring.security.crypto;
    requires org.postgresql.jdbc;
}