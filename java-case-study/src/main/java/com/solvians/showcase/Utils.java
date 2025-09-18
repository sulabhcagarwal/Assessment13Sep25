package com.solvians.showcase;

import java.util.concurrent.ThreadLocalRandom;

public final class Utils {
    private static final ThreadLocalRandom random = ThreadLocalRandom.current();

    public static Character randomCharacter(){
        return (char) random.nextInt(65,91);
    }

    public static Object randomAlphanumeric(){
        int num = random.nextInt(1,4);
        switch (num){
            case 1: return (char) random.nextInt(65,91);
            case 2: return (char) random.nextInt(97,123);
            case 3: return random.nextInt(0,10);
            default: return 0;
        }
    }
}
