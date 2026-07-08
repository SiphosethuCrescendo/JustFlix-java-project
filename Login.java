/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.justflix.main;

import java.util.Scanner;
import java.util.regex.Pattern;

public class Login {
    // use default password to login (username@gmail.com and Password123#)
    private static final String VALID_USERNAME = "username@gmail.com";
    private static final String VALID_PASSWORD = "password123#"; // to match the expected password
    
    private Scanner breezy;
    
    public Login() {
        this.breezy = new Scanner(System.in);
    }
    
    public boolean login() {
        System.out.println("\n== LOGIN ===");
        System.out.println("Requirements");
        System.out.println(" Username must contain a @gmail.com");
        System.out.println("Password must be atleast 8 characters long");
        System.out.println("Password must contain atleast 1 special character");
        
        System.out.println("-------------------------------------");
        
        int attempts = 0;
        final int MAX_ATTEMPTS = 5;
        
        while (attempts < MAX_ATTEMPTS) {
            // get username validation
            String username = getValidUsername();
            
            // get password validation
            String password = getValidPassword();
            
            // validate credentials against stored values
            boolean isValid = validateCredentials(username, password);
            
            if (isValid){
                System.out.println(" Login successful! hello " + username + "!");
                return true;
            } else {
                attempts++;
                int remainingAttempts = MAX_ATTEMPTS - attempts;
                if (remainingAttempts > 0){
                    System.out.println("try again!..." + remainingAttempts + " attempts remaining");
                } else {
                    System.out.println("maximum login attempts reached, try again later");
                    return false;
                }
            }
        }
        return false;
    }
    
    private String getValidUsername(){
        String username;
        boolean isValidUsername = false;
        
        do {
            System.out.print("enter username(must end with a gmail.com): ");
            username = breezy.nextLine().trim();
            
            if (isValidUsernameFormat(username)){
                isValidUsername = true;
            } else {
                System.out.println("incorrect username(must end with @gmail.com)");
            }
        } while (!isValidUsername);
        return username;
    }
    
    private String getValidPassword(){
        String password;
        boolean isValidPassword = false;
        
        do {
            System.out.print("enter password(min 8 characters must be entered): ");
            password = breezy.nextLine().trim();
            
            if (isValidPasswordFormat(password)){
                isValidPassword = true;
            }else {
                System.out.println("incorrect password format");
                if (password.length() < 8){
                    System.out.println(" password must be atleast 8 characters long!");
                }
                if (!hasSpecialCharacter(password)){
                    System.out.println("password must contain atleast one special character(!@#$%^&*())");
                }
            }
        } while (!isValidPassword);
        return password;
    }
    
    public boolean isValidUsernameFormat(String username){
        return username.toLowerCase().endsWith("@gmail.com");
    }
    
    public boolean isValidPasswordFormat(String password){
        return password.length() >= 8 && hasSpecialCharacter(password);
    }
    
    private boolean hasSpecialCharacter(String password){
        // pattern has to match a special character
        Pattern specialCharPattern = Pattern.compile("[^a-zA-Z0-9]");
        return specialCharPattern.matcher(password).find();
    }
    
    public boolean validateCredentials(String username, String password){
        // Trim both inputs to avoid space issues
        String trimmedUsername = username.trim();
        String trimmedPassword = password.trim();
        
        return VALID_USERNAME.equalsIgnoreCase(trimmedUsername) 
                && VALID_PASSWORD.equals(trimmedPassword);
    }
    
    public void closeScanner(){
        if (breezy != null){
            breezy.close();
        }
    }
}

