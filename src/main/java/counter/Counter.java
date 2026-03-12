package main.java.counter;

public interface Counter {
    void process(byte[] buffer, int bytesRead);
    long getCount();

    default void finish() {
        return;
    }
}
