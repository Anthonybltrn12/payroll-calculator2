package com.pluralsight;

import java.io.*;
import java.util.Arrays;
import java.util.Scanner;

public class PayrollCalculator {

    public static void main(String[] args) {
        try {
            Scanner theScanner = new Scanner(System.in);
            System.out.println("Name the file you want to process : ");
            String fileName = theScanner.nextLine();
            System.out.println("Enter the name of the file to create: ");
            String writeName = theScanner.nextLine();

            FileReader fileReader = new FileReader("src/main/resources/" + fileName);
            BufferedReader lineReader = new BufferedReader(fileReader);
            String empLine;

            FileWriter fileWriter = new FileWriter("src/main/resources/" + writeName);
            BufferedWriter buffWriter = new BufferedWriter(fileWriter);
            String text;

            while((empLine = lineReader.readLine()) != null){
                String[] employeeArray = empLine.split("\\|");

                if(employeeArray[0].equals("id")){
                    continue;
                }

                Employees theEmployee = new Employees(Integer.parseInt(employeeArray[0]), employeeArray[1], Double.parseDouble(employeeArray[2]),Double.parseDouble(employeeArray[3]));

                System.out.printf("%s with the id of %s makes %.2f \n", theEmployee.getName(), theEmployee.getEmployeeId(), theEmployee.getGrossPay());
                text = String.format(("%s with the id of %s makes %.2f \n"), theEmployee.getName(), theEmployee.getEmployeeId(), theEmployee.getGrossPay());
                buffWriter.write(text);



            }
                buffWriter.close();



        }catch (Exception e) {
            System.out.println("cant find file");;
            e.printStackTrace();



        }
    }
}
