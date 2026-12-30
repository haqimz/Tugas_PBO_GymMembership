/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package model;

/**
 *
 * @author Safira
 */
public interface Authenticatable {

    boolean login();

    void logout();

    boolean validatePassword(String password);
}
