package main.java.io;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.HashSet;

public class InputParser {
    private final List<WcOptions> wcOptionsSequence;
    private final Set<WcOptions> defaultWcOptions;

    public InputParser(List<WcOptions> wcOptionsSequence, Set<WcOptions> defaultWcOptions) {
        this.wcOptionsSequence = wcOptionsSequence;
        this.defaultWcOptions = defaultWcOptions;
    }

    public WcInput parseArgs(String[] args) {
        Set<WcOptions> wcOptionsSet = new HashSet<>();
        String filePath = null;

        for(String arg:args) {
            if(arg.startsWith("-")) {
                for(int i=1; i<arg.length(); i++) {
                    char flag = arg.charAt(i);
                    WcOptions wcOptions = flagToWcOptions(flag);
                    if(wcOptions == null) {
                        System.err.println("Unknown flag: -" + flag);
                    }
                    wcOptionsSet.add(wcOptions);
                }
            } else {
                filePath = arg;
            }
        }
        if(wcOptionsSet.isEmpty()) {
            wcOptionsSet = new HashSet<>(defaultWcOptions);
        }
        return new WcInput(filePath, getWcOptionsInSequence(wcOptionsSet));
    }

    private WcOptions flagToWcOptions(Character flag) {
        return switch (flag) {
            case 'c' -> WcOptions.BYTE;
            case 'l' -> WcOptions.LINE;
            case 'w' -> WcOptions.WORD;
            case 'm' -> WcOptions.CHAR;
            default -> null;
        };
    }

    private List<WcOptions> getWcOptionsInSequence(Set<WcOptions> wcOptionsSet) {
        List<WcOptions> wcOptionsInSequence = new ArrayList<>();
        for(WcOptions wcOptions:this.wcOptionsSequence) {
            if(wcOptionsSet.contains(wcOptions)) {
                wcOptionsInSequence.add(wcOptions);
            }
        }
        return wcOptionsInSequence;
    }
}

