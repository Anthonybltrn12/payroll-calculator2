package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;

public class PayrollCalculator {

    public static void main(String[] args) {
        try {
            FileReader fileReader = new FileReader("src/main/resources/emplyees.csv");
            BufferedReader lineReader = new BufferedReader(fileReader);
        }catch(exception e){
            System.out.println("cannot find file name");

        }
    }
}
