package com.solvians.showcase;

import java.util.stream.Stream;

public class IsinGenerator {

    public static String generateIsin(){
        StringBuilder builder = new StringBuilder();
        Stream.generate(Utils::randomCharacter).parallel().limit(2).forEach(builder::append);
        Stream.generate(Utils::randomAlphanumeric).parallel().limit(9).forEach(builder::append);
        builder.append(generateCheckDigit(builder.toString()));
        return builder.toString();
    }

    public static int generateCheckDigit(String isinPrefix){
        StringBuilder charcterConvert = new StringBuilder();
        for(int i=0;i<isinPrefix.length();i++){
            int numberValue = isinPrefix.charAt(i);
            if(numberValue>=65 && numberValue<=90){
                numberValue = numberValue - 55;
            }
            charcterConvert.append(numberValue);
        }
        StringBuilder multiplyOdds = new StringBuilder();
        for(int i=charcterConvert.toString().length();i>0;i--){
            if(i%2!=0){
                multiplyOdds.append((Character.getNumericValue(charcterConvert.toString().charAt(i-1)))*2);
            }else{
                multiplyOdds.append((Character.getNumericValue(charcterConvert.toString().charAt(i-1))));
            }
        }
        int total = 0;
        for(int i=0;i<multiplyOdds.toString().length();i++) {
            total = total + (Character.getNumericValue(multiplyOdds.charAt(i)));
        }
        return (total%10) == 0 ? 0 : 10 - (total%10);
    }
}
