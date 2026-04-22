package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class PayrollCalculator {
    public static void main(String[] args) {
    try {
        BufferedReader bufferedReader = new BufferedReader(new FileReader("src/main/sources/employees.csv"));
        bufferedReader.readLine();
        String fileLine;
        while ((fileLine = bufferedReader.readLine()) != null) {
            String[] employeeInfo = fileLine.split("\\|");
            Employee employeeType = new Employee(
                    Integer.parseInt(employeeInfo[0]),
                    employeeInfo[1],
                    Double.parseDouble(employeeInfo[2]),
                    Double.parseDouble(employeeInfo[3])

            );
            System.out.printf("/n = Employee Info =/ Employee ID: ");
        }
    } catch (IOException e) {
        System.err.println("This does not exist");
        System.err.println(e);
    }





    }



}