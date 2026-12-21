package com.corejava.employeepayroll.util;

import java.util.Scanner;

public final class InputValidator {
    private InputValidator(){}
    public static int readInt(Scanner sc, String prompt) {
        while(true){System.out.print(prompt);try{return Integer.parseInt(sc.nextLine().trim());}
            catch(NumberFormatException e){System.out.println("Please enter a whole number.");}}
    }
    public static double readDouble(Scanner sc, String prompt) {
        while(true){System.out.print(prompt);try{double d=Double.parseDouble(sc.nextLine().trim());if(d<0)throw new NumberFormatException();return d;}
            catch(NumberFormatException e){System.out.println("Please enter a non-negative number.");}}
    }
    public static String readText(Scanner sc,String prompt){System.out.print(prompt);return sc.nextLine().trim();}
}
