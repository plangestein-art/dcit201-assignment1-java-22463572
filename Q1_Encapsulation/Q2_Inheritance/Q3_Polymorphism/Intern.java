package Q1_Encapsulation.Q2_Inheritance.Q3_Polymorphism;


/*
 * Name: Antwi Baffour Stein Plange
 * Student ID: 22463572
 * Question: 3 - Polymorphism
 */

public class Intern extends Employee {

    public Intern(String name, String staffId) {
        super(name, staffId, 1200);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}

