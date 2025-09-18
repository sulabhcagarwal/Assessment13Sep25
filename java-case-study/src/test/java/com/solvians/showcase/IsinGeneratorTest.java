package com.solvians.showcase;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class IsinGeneratorTest {

    @Test
    @DisplayName("generateIsin will generate isin based on the rules defined")
    public void generateIsinTest(){
        String isin = IsinGenerator.generateIsin();
        assertEquals(12,isin.length());
        for(int i=0;i<2;i++){
            assertTrue(isin.charAt(i)>=65 && isin.charAt(i)<=90, "Starting two characters should be capital");
        }
        for(int i=2;i<12;i++){
            assertTrue((isin.charAt(i)>=65 && isin.charAt(i)<=90)
                    || (isin.charAt(i)>=97 && isin.charAt(i)<=122)
                    || ((Character.getNumericValue(isin.charAt(i)) >=0 && Character.getNumericValue(isin.charAt(i))<=9)),
                    "Starting third to second last character should be alphanumeric");
        }
    }

}