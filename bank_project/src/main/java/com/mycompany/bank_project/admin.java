
package com.mycompany.bank_project;

/**
 *
 * @author GT-Tech
 */
public class admin {

    private  static final String USERNAME = "kb";
    private  static final String PASSWORD = "123";

    public boolean login(String username,String password) {

        return USERNAME.equals(username) && PASSWORD.equals(password);
    }
}