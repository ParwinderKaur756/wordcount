package main.java.counter;

public class WordCounter implements Counter {
    private long count = 0;
    boolean inWord = false;

    @Override
    public void process(byte[] buffer, int bytesRead) {
        for(int i=0; i<bytesRead; i++) {
            char c = (char) buffer[i];
            if(!Character.isWhitespace(c)) {
                inWord = true;
            } else if(Character.isWhitespace(c) && inWord) {
                count++;
                inWord = false;
            }
        }
    }

    @Override
    public long getCount() {
        return count;
    }

    @Override
    public void finish() {
        // If the file ended while we were still inside a word, count it!
        if (inWord) {
            count++;
            inWord = false;
        }
    }
}
