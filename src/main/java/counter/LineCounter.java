package main.java.counter;

public class LineCounter implements Counter {
    private long count = 0;

    @Override
    public void process(byte[] buffer, int bytesRead) {
        for(int i=0; i<bytesRead; i++) {
            if(buffer[i] == '\n') {
                count++;
            }
        }
    }

    @Override
    public long getCount() {
        return count;
    }
}
