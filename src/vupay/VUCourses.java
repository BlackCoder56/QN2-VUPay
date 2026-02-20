/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package vupay;

import java.util.Scanner;

/**
 *
 * @author elisha
 */
public class VUCourses {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
       String enteredCode;
        String[][] course = {
            {"BSc. Software Engineering", "BSF", "900,000"},
            {"BSc. Information Technology", "BIT", "750,000"},
            {"BSc. Computer Science", "BCS", "800,000"},
            {"BSc. Computer Engineering", "BCE", "950,000"}
        };

        System.out.print("Enter Module Code: ");
        Scanner input = new Scanner(System.in);
        enteredCode = input.next().toUpperCase();

        boolean found = false;

        for (String[] course1 : course) {
            if (course1[1].equals(enteredCode)) {
                System.out.println("Module: " + course1[0]);
                System.out.println("ModuleCode: " + course1[1]);
                System.out.println("Tuition: " + course1[2]);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Wrong Module Code details");
        }

        input.close();
        
    }
    
}
