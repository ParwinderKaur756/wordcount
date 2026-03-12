package main.java.io;

import java.util.List;

public class WcInput {
    String filePath;
    List<WcOptions> wcOptions;

    public WcInput(String filePath, List<WcOptions> wcOptions) {
        this.filePath = filePath;
        this.wcOptions = wcOptions;
    }

    public String getFilePath() {
        return filePath;
    }

    public List<WcOptions> getWcOptions() {
        return wcOptions;
    }
}
