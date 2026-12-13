package singleResponsibility.practice.srp;

/**
 * Project: SOLID Basics
 * From: singleResponsibility.practice.srp
 * Created by: Alain Nicolás Tello
 * On: 05/11/24 at 14:11
 * All rights reserved 2024.
 * <p>
 * All my Udemy Courses:
 * https://www.udemy.com/user/alain-nicolas-tello/
 * And Frogames formación:
 * https://cursos.frogamesformacion.com/pages/instructor-alain-nicolas
 * <p>
 * Coupons on my Website:
 * www.alainnicolastello.com
 */
public class UserValidator {
    public boolean validateEmail(String email) {
        return email.contains("@");
    }
}
