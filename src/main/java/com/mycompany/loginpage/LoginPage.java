 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.loginpage;

/**
 *
 * @author lab_services_student
 */
public class LoginPage {
    
      private String username;
    private String password;
    private String firstName;
    private String lastName;
    private String cellPhoneNumber;
    
    public void AccoutLogin(){
        this.username = "";
        this.password = "";
        this.firstName = "";
        this.lastName = "";
        this.cellPhoneNumber = "";
    }
    
     // Getters and setters
    public void setUsername(String username) {
        this.username = username;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    
    public void setCellPhoneNumber(String cellPhoneNumber) {
        this.cellPhoneNumber = cellPhoneNumber;
    }
    
    public String getUsername() {
        return username;
    }
    
    public String getPassword() {
        return password;
    }
    
    public String getFirstName() {
        return firstName;
    }
    
    public String getLastName() {
        return lastName;
    }
    
    public String getCellPhoneNumber() {
        return cellPhoneNumber;
    }
    
   
    public boolean checkUserName() {
        // Check if username contains an underscore
        if (!username.contains("_")) {
            return false;
        }
        
        // Check if username is no more than 5 characters
        if (username.length() > 5) {
            return false;
        }
        
        return true;
    }
    
     public boolean checkPasswordComplexity() {
        // Check if password is at least 8 characters long
        if (password.length() < 8) {
            return false;
        }
        
        // Check for capital letter
        boolean hasCapital = false;
        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            if (Character.isUpperCase(c)) {
                hasCapital = true;
                break;
            }
        }
        if (!hasCapital) {
            return false;
        }
        
        // Check for number
        boolean hasNumber = false;
        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            if (Character.isDigit(c)) {
                hasNumber = true;
                break;
            }
        }
    
        if (!hasNumber) {
            return false;
        }
        return false;
    }
    
       public boolean CheckSpecialChar(){
        boolean hasSpecial = false;
        String specialChars = "!@#$%^&*()_+-=[]{}|;:',.<>?/";
        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            if (specialChars.contains(String.valueOf(c))) {
                hasSpecial = true;
                break;
            
            }
        }
        if (!hasSpecial) {
            return false;
        }
        
        return true;
    }
       
        public boolean checkCellPhoneNumber() {
        // Check if cell phone starts with + (international code)
        if (!cellPhoneNumber.startsWith("+")) {
            return false;
        }
        
        // Remove the + sign to check the number part
        String numberPart = cellPhoneNumber.substring(1);
        
        // Check if number part is no more than 11 characters
        if (numberPart.length() > 11) {
            return false;
        }
        
        // Check if all characters after + are digits
        for (int i = 0; i < numberPart.length(); i++) {
            if (!Character.isDigit(numberPart.charAt(i))) {
                return false;
            }
        }
          return false;
    }   
        
    

    public static void main(String[] args) {
      
    }
}
