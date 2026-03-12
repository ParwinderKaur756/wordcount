package main.java.counter;

public class ByteCounter implements Counter {
    private long count = 0;

    @Override
    public void process(byte[] buffer, int bytesRead) {
        count += bytesRead;
    }

    @Override
    public long getCount() {
        return count;
    }
}
