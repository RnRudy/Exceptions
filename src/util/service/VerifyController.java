package util.service;

import exception.WrongLoginException;
import exception.WrongPasswordException;

import java.util.Objects;
import java.util.Scanner;

public class VerifyController {
    public static void verify() {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Enter your login: ");
            String login = scanner.nextLine();
            if (VerifyService.verificationProcess(login)) {
                throw new WrongLoginException(" ");
            }
            System.out.println("Enter your password: ");
            String password = scanner.nextLine();
            System.out.println("Confirm password: ");
            String passwordConfirmed = scanner.nextLine();
            if (VerifyService.verificationProcess(password)) {
                throw new WrongPasswordException(" ");
            } else if (!Objects.equals(passwordConfirmed, password)) {
                throw new WrongPasswordException(" ");
            }
            System.out.println("Welcome, " + login + "!");
        } catch (WrongLoginException e) {
            throw new WrongLoginException("Login had a mistake");
        } catch (WrongPasswordException e) {
            throw new WrongPasswordException("Password or password confirmation had a mistake");
        }
    }
}