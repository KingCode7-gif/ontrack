/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.studentmanagementsystem;

/**
 *
 * @author lobek
 */
import javax.swing.JOptionPane;

public class StudentManagementSystem
{
    public static void main(String[] args)
    {
        // Create account
        String username = JOptionPane.showInputDialog("Create Username:");

        String password = JOptionPane.showInputDialog("Create Password:");

        JOptionPane.showMessageDialog(null,
                "Account Created Successfully!");

        // Login username
        String loginUsername = JOptionPane.showInputDialog("Enter Username:");

        boolean loggedIn = false;

        while(loggedIn == false)
        {
            String loginPassword =
                    JOptionPane.showInputDialog("Enter Password:");

            if(loginUsername.equals(username) &&
               loginPassword.equals(password))
            {
                loggedIn = true;

                JOptionPane.showMessageDialog(null,
                        "Login Successful!");
            }
            else
            {
                JOptionPane.showMessageDialog(null,
                        "Incorrect Password. Try Again.");
            }
        }
    }
}