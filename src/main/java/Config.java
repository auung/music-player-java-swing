package main.java;

public class Config {
    public static final String DB_URL = "jdbc:postgresql://localhost:5432/";
    public static final String DB_NAME = "music_db";
    public static final String DB_USERNAME = "postgres";
    public static final String DB_PASSWORD = "123";

    public static final String HASH_SECRET = "very evil secret ;)";
    public static final int SALT_LENGTH = 16;
    public static final int HASH_ITERATIONS = 100000;
    public static final int HASH_LENGTH = 256;
}
