package main.java.counter;

public class CharCounter implements Counter {
    private long count = 0;

    @Override
    public void process(byte[] buffer, int bytesRead) {
        for (int i = 0; i < bytesRead; i++) {
            byte b = buffer[i];
            
            // In UTF-8, every character has exactly ONE "leading" byte.
            // Any byte that starts with binary "10" is a "continuation" byte 
            // (part of a multi-byte character) and should not be counted.
            // 
            // 0xC0 in binary is 11000000.
            // 0x80 in binary is 10000000.
            // So, (b & 11000000) == 10000000 checks if the top two bits are "10".
            if ((b & 0xC0) != 0x80) {
                count++;
            }
        }
    }

    @Override
    public long getCount() {
        return count;
    }
}
