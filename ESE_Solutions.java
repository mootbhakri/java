// ============================================================
//   ESE Question Bank — Java Solutions (All 35 Questions)
// ============================================================

import javax.swing.*;
import javax.swing.text.*;
import java.awt.*;
import java.awt.event.*;

// ============================================================
// Q1. Student Management System
// ============================================================
class Student {
    private String name;
    private int rollNumber;
    private double marks;   // encapsulated

    public Student(String name, int rollNumber) {
        this.name = name;
        this.rollNumber = rollNumber;
    }

    public void setMarks(double marks) { this.marks = marks; }
    public double getMarks()           { return marks; }

    public String calculateGrade() {
        if (marks >= 90) return "A";
        else if (marks >= 75) return "B";
        else if (marks >= 60) return "C";
        else if (marks >= 40) return "D";
        else return "F";
    }

    @Override public String toString() {
        return "Name: " + name + ", Roll: " + rollNumber +
               ", Marks: " + marks + ", Grade: " + calculateGrade();
    }
}

class GraduateStudent extends Student {
    public GraduateStudent(String name, int rollNumber) {
        super(name, rollNumber);
    }

    @Override public String calculateGrade() {   // polymorphism
        if (getMarks() >= 80) return "Distinction";
        else if (getMarks() >= 60) return "First Class";
        else if (getMarks() >= 45) return "Second Class";
        else return "Fail";
    }
}

// ============================================================
// Q2. Bank Account System
// ============================================================
abstract class AbstractTransaction {          // abstraction
    abstract void processTransaction(double amount);
}

class BankAccount extends AbstractTransaction {
    protected String holderName;
    protected String accountNumber;
    private double balance;                   // encapsulated

    public BankAccount(String name, String number, double balance) {
        this.holderName = name;
        this.accountNumber = number;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) balance += amount;
        System.out.println("Deposited: " + amount + " | Balance: " + balance);
    }

    public void withdraw(double amount) {
        if (amount > balance) System.out.println("Insufficient balance.");
        else { balance -= amount; System.out.println("Withdrawn: " + amount + " | Balance: " + balance); }
    }

    public double getBalance() { return balance; }

    @Override public void processTransaction(double amount) { deposit(amount); }
}

class SavingsAccount extends BankAccount {   // polymorphism
    private static final double MIN_BALANCE = 500;

    public SavingsAccount(String name, String number, double balance) {
        super(name, number, balance);
    }

    @Override public void withdraw(double amount) {
        if (getBalance() - amount < MIN_BALANCE)
            System.out.println("Cannot withdraw: minimum balance ₹" + MIN_BALANCE + " required.");
        else super.withdraw(amount);
    }
}

// ============================================================
// Q3. Employee Salary System
// ============================================================
class Employee {
    protected int empId;
    protected String name;
    private double salary;    // private

    public Employee(int id, String name, double salary) {
        this.empId = id; this.name = name; this.salary = salary;
    }

    public void setSalary(double salary) { this.salary = salary; }
    public double getSalary()            { return salary; }

    public double calculateBonus()       { return salary * 0.10; }

    public void displaySalary() {
        System.out.println("Employee: " + name + " | Salary: " + salary +
                           " | Bonus: " + calculateBonus());
    }
}

class Manager extends Employee {
    public Manager(int id, String name, double salary) {
        super(id, name, salary);
    }

    @Override public double calculateBonus() { return getSalary() * 0.25; } // overridden
}

// ============================================================
// Q4. Library Book Management
// ============================================================
abstract class AbstractBook {
    abstract boolean issue();
    abstract void returnBook();
}

class Book extends AbstractBook {
    protected String bookName;
    protected String author;
    private double price;      // encapsulated
    protected boolean available = true;

    public Book(String bookName, String author, double price) {
        this.bookName = bookName; this.author = author; this.price = price;
    }

    public double getPrice() { return price; }

    @Override public boolean issue() {
        if (available) { available = false; System.out.println(bookName + " issued."); return true; }
        System.out.println(bookName + " not available."); return false;
    }

    @Override public void returnBook() { available = true; System.out.println(bookName + " returned."); }
}

class ReferenceBook extends Book {
    public ReferenceBook(String name, String author, double price) { super(name, author, price); }

    @Override public boolean issue() {  // different issuing rules
        System.out.println(bookName + " is a reference book — in-library use only.");
        return false;
    }
}

// ============================================================
// Q5. Shape Area Calculator
// ============================================================
class Shape {
    public double calculateArea() { return 0; }
}

class Circle extends Shape {
    private double radius;
    public Circle(double r) { this.radius = r; }
    @Override public double calculateArea() { return Math.PI * radius * radius; }
}

class Rectangle extends Shape {
    private double length, width;
    public Rectangle(double l, double w) { length = l; width = w; }
    @Override public double calculateArea() { return length * width; }
}

class Triangle extends Shape {
    private double base, height;
    public Triangle(double b, double h) { base = b; height = h; }
    @Override public double calculateArea() { return 0.5 * base * height; }
}

// ============================================================
// Q6. Vehicle Information System
// ============================================================
class Vehicle {
    protected String modelName;
    private double speed;   // encapsulated

    public Vehicle(String model, double speed) {
        this.modelName = model; this.speed = speed;
    }

    public double getSpeed() { return speed; }
    public void start()      { System.out.println(modelName + " started."); }
    public void stop()       { System.out.println(modelName + " stopped."); }

    public void display() {
        System.out.println("Model: " + modelName + " | Speed: " + speed + " km/h");
    }
}

class Car extends Vehicle {
    public Car(String model, double speed) { super(model, speed); }
    @Override public void display() { System.out.println("[Car] " + modelName + " | Speed: " + getSpeed()); }
}

class Bike extends Vehicle {
    public Bike(String model, double speed) { super(model, speed); }
    @Override public void display() { System.out.println("[Bike] " + modelName + " | Speed: " + getSpeed()); }
}

// ============================================================
// Q7. Hospital Patient Record System
// ============================================================
class Patient {
    protected int patientId;
    protected String name;
    protected String disease;
    private String medicalReport = "Confidential";  // private

    public Patient(int id, String name, String disease) {
        this.patientId = id; this.name = name; this.disease = disease;
    }

    public void updateReport(String report) { this.medicalReport = report; }
    public String getReport()               { return medicalReport; }

    public void displayDetails() {
        System.out.println("ID: " + patientId + " | Name: " + name + " | Disease: " + disease);
    }

    public String treatmentPriority() { return "Normal"; }
}

class EmergencyPatient extends Patient {
    public EmergencyPatient(int id, String name, String disease) { super(id, name, disease); }

    @Override public String treatmentPriority() { return "EMERGENCY — Immediate Attention"; }
}

// ============================================================
// Q8. Online Shopping Cart
// ============================================================
class Product {
    protected String productName;
    private double price;    // encapsulated
    protected int quantity;

    public Product(String name, double price, int qty) {
        this.productName = name; this.price = price; this.quantity = qty;
    }

    public double getPrice() { return price; }

    public void addProduct(int qty)    { quantity += qty; }
    public void removeProduct(int qty) { quantity = Math.max(0, quantity - qty); }

    public double calculateBill() { return price * quantity; }
}

class DiscountProduct extends Product {
    private double discountPercent;

    public DiscountProduct(String name, double price, int qty, double discount) {
        super(name, price, qty); this.discountPercent = discount;
    }

    @Override public double calculateBill() {  // overridden
        double bill = super.calculateBill();
        return bill - (bill * discountPercent / 100);
    }
}

// ============================================================
// Q9. Mobile Recharge System
// ============================================================
class RechargePlan {
    protected String planName;
    protected int validity;
    private double amount;   // private

    public RechargePlan(String name, int validity, double amount) {
        this.planName = name; this.validity = validity; this.amount = amount;
    }

    public double getAmount() { return amount; }

    public void displayPlanDetails() {
        System.out.println("Plan: " + planName + " | Validity: " + validity +
                           " days | Amount: ₹" + amount);
    }

    public String rechargeBenefits() { return "Standard benefits"; }
}

class SpecialPlan extends RechargePlan {
    public SpecialPlan(String name, int validity, double amount) {
        super(name, validity, amount);
    }

    @Override public String rechargeBenefits() {  // overridden
        return "Unlimited calls + 2GB/day + 100 SMS/day";
    }
}

// ============================================================
// Q10. College Course Registration
// ============================================================
class Course {
    protected String courseName;
    protected String code;
    private double fees;      // encapsulated
    protected java.util.List<String> students = new java.util.ArrayList<>();

    public Course(String name, String code, double fees) {
        this.courseName = name; this.code = code; this.fees = fees;
    }

    public double getFees() { return fees; }

    public void registerStudent(String name) {
        students.add(name);
        System.out.println(name + " registered for " + courseName);
    }

    public double calculateFee() { return fees; }
}

class OnlineCourse extends Course {
    private double discountPercent;

    public OnlineCourse(String name, String code, double fees, double discount) {
        super(name, code, fees); this.discountPercent = discount;
    }

    @Override public double calculateFee() {  // overridden
        return getFees() * (1 - discountPercent / 100);
    }
}

// ============================================================
// Q11. Single Inheritance — Vehicle → Car
// ============================================================
class VehicleQ11 {
    protected double speed;
    protected String fuelType;

    public VehicleQ11(double speed, String fuelType) {
        this.speed = speed; this.fuelType = fuelType;
    }

    public void displayDetails() {
        System.out.println("Speed: " + speed + " | Fuel: " + fuelType);
    }
}

class CarQ11 extends VehicleQ11 {
    private String brand;

    public CarQ11(double speed, String fuelType, String brand) {
        super(speed, fuelType); this.brand = brand;
    }

    @Override public void displayDetails() {
        System.out.println("Brand: " + brand);
        super.displayDetails();
    }
}

// ============================================================
// Q12. Method Overriding — Animal sounds
// ============================================================
class Animal {
    public void makeSound() { System.out.println("Some generic animal sound"); }
}

class Dog extends Animal {
    @Override public void makeSound() { System.out.println("Dog: Woof!"); }
}

class Cat extends Animal {
    @Override public void makeSound() { System.out.println("Cat: Meow!"); }
}

// ============================================================
// Q13. super keyword — Person → Student
// ============================================================
class Person {
    protected String name;
    protected int age;

    public Person(String name, int age) {
        this.name = name; this.age = age;
    }

    public void display() {
        System.out.println("Name: " + name + " | Age: " + age);
    }
}

class StudentQ13 extends Person {
    private int rollNumber;

    public StudentQ13(String name, int age, int rollNumber) {
        super(name, age);   // super keyword
        this.rollNumber = rollNumber;
    }

    @Override public void display() {
        super.display();
        System.out.println("Roll Number: " + rollNumber);
    }
}

// ============================================================
// Q14. Abstract Classes — Shape hierarchy
// ============================================================
abstract class ShapeQ14 {
    public abstract double calculateArea();   // abstract method

    public void displayShapeType() {          // concrete method
        System.out.println("Shape type: " + this.getClass().getSimpleName());
    }
}

class CircleQ14 extends ShapeQ14 {
    private double radius;
    public CircleQ14(double r) { this.radius = r; }
    @Override public double calculateArea() { return Math.PI * radius * radius; }
}

class RectangleQ14 extends ShapeQ14 {
    private double l, w;
    public RectangleQ14(double l, double w) { this.l = l; this.w = w; }
    @Override public double calculateArea() { return l * w; }
}

// ============================================================
// Q15. Interfaces — Playable
// ============================================================
interface Playable {
    void play();
    void pause();
}

class MusicPlayer implements Playable {
    @Override public void play()  { System.out.println("Music playing..."); }
    @Override public void pause() { System.out.println("Music paused."); }
}

class VideoPlayer implements Playable {
    @Override public void play()  { System.out.println("Video playing..."); }
    @Override public void pause() { System.out.println("Video paused."); }
}

// ============================================================
// Q16. Multiple Interfaces — SmartPhone
// ============================================================
interface Camera {
    void takePhoto();
}

interface GPS {
    void navigate();
}

class SmartPhone implements Camera, GPS {
    @Override public void takePhoto()  { System.out.println("Photo taken!"); }
    @Override public void navigate()   { System.out.println("Navigating to destination..."); }
}

// ============================================================
// Q17. Package simulation — Book class (normally in com.library.books)
// ============================================================
// In a real project this would be package com.library.books;
class BookQ17 {
    String title;
    String author;

    public BookQ17(String title, String author) {
        this.title = title; this.author = author;
    }

    @Override public String toString() { return title + " by " + author; }
}
// Another package would import it: import com.library.books.BookQ17;

// ============================================================
// Q18. Single Inheritance — Person → Employee
// ============================================================
class PersonQ18 {
    protected String name;
    protected int age;

    public PersonQ18(String name, int age) {
        this.name = name; this.age = age;
    }

    public void displayPerson() {
        System.out.println("Name: " + name + " | Age: " + age);
    }
}

class EmployeeQ18 extends PersonQ18 {
    private double salary;

    public EmployeeQ18(String name, int age, double salary) {
        super(name, age); this.salary = salary;
    }

    public void displayEmployee() {
        displayPerson();
        System.out.println("Salary: ₹" + salary);
    }
}

// ============================================================
// Q19. Interface — Bank
// ============================================================
interface Bank {
    void deposit();
    void withdraw();
}

class CustomerAccount implements Bank {
    @Override public void deposit()  { System.out.println("Amount deposited successfully."); }
    @Override public void withdraw() { System.out.println("Amount withdrawn successfully."); }
}

// ============================================================
// Q20. Method Overriding — Shape draw()
// ============================================================
class ShapeQ20 {
    public void draw() { System.out.println("Drawing a generic shape."); }
}

class CircleQ20 extends ShapeQ20 {
    @Override public void draw() { System.out.println("Drawing a Circle."); }
}

class SquareQ20 extends ShapeQ20 {
    @Override public void draw() { System.out.println("Drawing a Square."); }
}

// ============================================================
// Q21. Bank Withdrawal — Exception + Thread
// ============================================================
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String msg) { super(msg); }
}

class TransactionHistoryThread extends Thread {
    @Override public void run() {
        System.out.println("[Thread] Transaction history: Withdrawal processed.");
    }
}

class BankWithdrawal {
    public static void withdraw(double balance, double amount)
            throws InsufficientBalanceException {
        try {
            if (amount > balance)
                throw new InsufficientBalanceException(
                        "Withdrawal ₹" + amount + " exceeds balance ₹" + balance);
            System.out.println("Withdrawal successful. Remaining: ₹" + (balance - amount));
        } catch (InsufficientBalanceException e) {
            System.out.println("Exception: " + e.getMessage());
            throw e;
        } finally {
            System.out.println("Transaction attempt complete.");
        }
    }
}

// ============================================================
// Q22. Student Marks Processing — Exception + Runnable Thread
// ============================================================
class InvalidMarksException extends Exception {
    public InvalidMarksException(String msg) { super(msg); }
}

class PercentageCalculator implements Runnable {
    private double[] marks;

    public PercentageCalculator(double[] marks) { this.marks = marks; }

    @Override public void run() {
        double total = 0;
        for (double m : marks) total += m;
        System.out.println("[Thread] Percentage: " + (total / marks.length) + "%");
    }
}

class StudentMarks {
    public static void validateMarks(double[] marks) throws InvalidMarksException {
        for (int i = 0; i < marks.length; i++) {
            if (marks[i] < 0 || marks[i] > 100)
                throw new InvalidMarksException("Subject " + (i + 1) + " marks invalid: " + marks[i]);
        }
    }
}

// ============================================================
// Q23. Railway Reservation — Custom Exception + Thread
// ============================================================
class SeatNotAvailableException extends Exception {
    public SeatNotAvailableException(String msg) { super(msg); }
}

class BookingConfirmationThread extends Thread {
    @Override public void run() {
        System.out.println("[Thread] Booking confirmed. Have a safe journey!");
    }
}

class RailwayReservation {
    private int availableSeats = 50;

    public void bookSeats(int requested) throws SeatNotAvailableException {
        if (requested > availableSeats)
            throw new SeatNotAvailableException(requested + " seats unavailable. Only " +
                    availableSeats + " left.");
        availableSeats -= requested;
        System.out.println(requested + " seat(s) booked. Remaining: " + availableSeats);
    }
}

// ============================================================
// Q24. ATM Login — Custom Exception + Two Threads
// ============================================================
class InvalidPinException extends Exception {
    public InvalidPinException(String msg) { super(msg); }
}

class LoginCheckThread extends Thread {
    private int enteredPin, correctPin;
    public LoginCheckThread(int entered, int correct) {
        this.enteredPin = entered; this.correctPin = correct;
    }
    @Override public void run() {
        if (enteredPin == correctPin) System.out.println("[Thread-Login] PIN correct.");
        else System.out.println("[Thread-Login] PIN incorrect.");
    }
}

class TransactionThread extends Thread {
    @Override public void run() {
        System.out.println("[Thread-Transaction] Processing transaction...");
    }
}

class ATMSystem {
    public void login(int entered, int correct) throws InvalidPinException {
        try {
            if (entered != correct) throw new InvalidPinException("Invalid ATM PIN entered.");
            System.out.println("Login successful.");
        } finally {
            System.out.println("Session closed.");
        }
    }
}

// ============================================================
// Q25. Voting Eligibility — Custom Exception + Thread
// ============================================================
class UnderAgeException extends Exception {
    public UnderAgeException(String msg) { super(msg); }
}

class VoterVerificationThread extends Thread {
    @Override public void run() {
        System.out.println("[Thread] Voter verification process running...");
    }
}

class VotingChecker {
    public static void checkEligibility(int age) throws UnderAgeException {
        try {
            if (age < 18) throw new UnderAgeException("Age " + age + " is below 18.");
            System.out.println("Eligible to vote.");
        } catch (UnderAgeException e) {
            System.out.println("Exception: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }
    }
}

// ============================================================
// Q26. Online Payment System — throw, throws, finally + Runnable
// ============================================================
class PaymentException extends Exception {
    public PaymentException(String msg) { super(msg); }
}

class PaymentConfirmationThread implements Runnable {
    @Override public void run() {
        System.out.println("[Thread] Payment confirmation sent via SMS.");
    }
}

class OnlinePayment {
    public void processPayment(double amount) throws PaymentException {
        try {
            if (amount <= 0) throw new PaymentException("Invalid payment amount: " + amount);
            System.out.println("Payment of ₹" + amount + " processed.");
        } finally {
            System.out.println("Payment gateway closed.");
        }
    }
}

// ============================================================
// Q27. Employee Salary Management — Custom Exception + Thread
// ============================================================
class InvalidSalaryException extends Exception {
    public InvalidSalaryException(String msg) { super(msg); }
}

class SalarySlipThread extends Thread {
    private double salary;
    public SalarySlipThread(double salary) { this.salary = salary; }
    @Override public void run() {
        System.out.println("[Thread] Salary slip generated. Net Pay: ₹" + salary);
    }
}

class SalaryManager {
    public static void validateSalary(double salary) throws InvalidSalaryException {
        if (salary < 0) throw new InvalidSalaryException("Salary cannot be negative: " + salary);
        System.out.println("Salary is valid: ₹" + salary);
    }
}

// ============================================================
// Q28. Library Fine System — Exception + Two Threads
// ============================================================
class InvalidDaysException extends Exception {
    public InvalidDaysException(String msg) { super(msg); }
}

class FineCalculatorThread extends Thread {
    private int days;
    public FineCalculatorThread(int days) { this.days = days; }
    @Override public void run() {
        double fine = days * 5.0;
        System.out.println("[Thread-Fine] Fine for " + days + " days: ₹" + fine);
    }
}

class ReceiptGeneratorThread extends Thread {
    @Override public void run() {
        System.out.println("[Thread-Receipt] Receipt generated successfully.");
    }
}

class LibraryFine {
    public static void checkDays(int days) throws InvalidDaysException {
        try {
            if (days < 0) throw new InvalidDaysException("Days cannot be negative: " + days);
            System.out.println("Late days: " + days);
        } finally {
            System.out.println("Fine calculation complete.");
        }
    }
}

// ============================================================
// Q29. Hospital Appointment — SlotUnavailableException + Thread
// ============================================================
class SlotUnavailableException extends Exception {
    public SlotUnavailableException(String msg) { super(msg); }
}

class AppointmentConfirmationThread extends Thread {
    @Override public void run() {
        System.out.println("[Thread] Appointment confirmed. Please arrive 15 minutes early.");
    }
}

class HospitalAppointment {
    private boolean[] slots = {true, false, true, false, true}; // true = available

    public void bookSlot(int slotNumber) throws SlotUnavailableException {
        if (slotNumber < 1 || slotNumber > slots.length || !slots[slotNumber - 1])
            throw new SlotUnavailableException("Slot " + slotNumber + " is unavailable.");
        slots[slotNumber - 1] = false;
        System.out.println("Slot " + slotNumber + " booked successfully.");
    }
}

// ============================================================
// Q30. Mobile Recharge — Custom Exception + Two Threads
// ============================================================
class InvalidRechargeException extends Exception {
    public InvalidRechargeException(String msg) { super(msg); }
}

class RechargeProcessingThread extends Thread {
    @Override public void run() {
        System.out.println("[Thread-Recharge] Recharge processing...");
    }
}

class SMSConfirmationThread extends Thread {
    @Override public void run() {
        System.out.println("[Thread-SMS] Recharge successful! Confirmation SMS sent.");
    }
}

class MobileRecharge {
    private static final double MIN_RECHARGE = 10.0;

    public static void recharge(double amount) throws InvalidRechargeException {
        try {
            if (amount < MIN_RECHARGE)
                throw new InvalidRechargeException("Minimum recharge is ₹" + MIN_RECHARGE);
            System.out.println("Recharge of ₹" + amount + " initiated.");
        } catch (InvalidRechargeException e) {
            System.out.println("Exception: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }
    }
}

// ============================================================
// Q31–Q35: Swing GUI Forms
// ============================================================

// Q31. Student Registration Form
class StudentFormQ31 extends JFrame {
    public StudentFormQ31() {
        setTitle("Student Registration Form");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 2, 10, 10));

        JLabel lblName = new JLabel("Name:");
        JTextField txtName = new JTextField();
        JLabel lblRoll = new JLabel("Roll No:");
        JTextField txtRoll = new JTextField();
        JLabel lblGender = new JLabel("Gender:");
        JPanel genderPanel = new JPanel();
        ButtonGroup bg = new ButtonGroup();
        JRadioButton rbMale = new JRadioButton("Male", true);
        JRadioButton rbFemale = new JRadioButton("Female");
        bg.add(rbMale); bg.add(rbFemale);
        genderPanel.add(rbMale); genderPanel.add(rbFemale);
        JButton btnSubmit = new JButton("Submit");

        add(lblName); add(txtName);
        add(lblRoll); add(txtRoll);
        add(lblGender); add(genderPanel);
        add(new JLabel()); add(btnSubmit);

        btnSubmit.addActionListener(e -> {
            String gender = rbMale.isSelected() ? "Male" : "Female";
            JOptionPane.showMessageDialog(this,
                    "Name: " + txtName.getText() + "\nRoll No: " + txtRoll.getText() +
                    "\nGender: " + gender);
        });

        setVisible(true);
    }
}

// Q32. Employee Details Form
class EmployeeFormQ32 extends JFrame {
    public EmployeeFormQ32() {
        setTitle("Employee Details Form");
        setSize(450, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(7, 2, 10, 10));

        JTextField txtName = new JTextField();
        JTextField txtId = new JTextField();
        JTextField txtDept = new JTextField();
        ButtonGroup bg = new ButtonGroup();
        JRadioButton rbDay = new JRadioButton("Day", true);
        JRadioButton rbNight = new JRadioButton("Night");
        bg.add(rbDay); bg.add(rbNight);
        JPanel shiftPanel = new JPanel();
        shiftPanel.add(rbDay); shiftPanel.add(rbNight);

        JTextArea txtAddress = new JTextArea(3, 20);
        JScrollPane scrollPane = new JScrollPane(txtAddress);
        JButton btnSave = new JButton("Save");

        add(new JLabel("Name:")); add(txtName);
        add(new JLabel("ID:")); add(txtId);
        add(new JLabel("Department:")); add(txtDept);
        add(new JLabel("Shift:")); add(shiftPanel);
        add(new JLabel("Address:")); add(scrollPane);
        add(new JLabel()); add(btnSave);

        btnSave.addActionListener(e -> {
            String shift = rbDay.isSelected() ? "Day" : "Night";
            JOptionPane.showMessageDialog(this,
                    "Name: " + txtName.getText() + "\nID: " + txtId.getText() +
                    "\nDept: " + txtDept.getText() + "\nShift: " + shift +
                    "\nAddress: " + txtAddress.getText());
        });

        setVisible(true);
    }
}

// Q33. Feedback Form
class FeedbackFormQ33 extends JFrame {
    public FeedbackFormQ33() {
        setTitle("Feedback Form");
        setSize(450, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 2, 10, 10));

        JTextField txtName = new JTextField();
        ButtonGroup bg = new ButtonGroup();
        JRadioButton rb1 = new JRadioButton("Excellent", true);
        JRadioButton rb2 = new JRadioButton("Good");
        JRadioButton rb3 = new JRadioButton("Average");
        bg.add(rb1); bg.add(rb2); bg.add(rb3);
        JPanel ratingPanel = new JPanel();
        ratingPanel.add(rb1); ratingPanel.add(rb2); ratingPanel.add(rb3);

        JTextArea txtComments = new JTextArea(3, 20);
        JScrollPane scrollPane = new JScrollPane(txtComments);
        JButton btnSubmit = new JButton("Submit");

        add(new JLabel("Name:")); add(txtName);
        add(new JLabel("Rating:")); add(ratingPanel);
        add(new JLabel("Comments:")); add(scrollPane);
        add(new JLabel()); add(btnSubmit);

        btnSubmit.addActionListener(e -> {
            String rating = rb1.isSelected() ? "Excellent" : rb2.isSelected() ? "Good" : "Average";
            JOptionPane.showMessageDialog(this,
                    "Thank you, " + txtName.getText() + "!\nRating: " + rating +
                    "\nComments: " + txtComments.getText());
        });

        setVisible(true);
    }
}

// Q34. Font and Color Selector
class FontColorSelectorQ34 extends JFrame {
    public FontColorSelectorQ34() {
        setTitle("Font and Color Selector");
        setSize(500, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JTextField txtInput = new JTextField("Type here...");
        JLabel lblDisplay = new JLabel("Preview text", SwingConstants.CENTER);
        lblDisplay.setFont(new Font("Arial", Font.PLAIN, 18));

        ButtonGroup styleGroup = new ButtonGroup();
        JRadioButton rbBold = new JRadioButton("Bold");
        JRadioButton rbItalic = new JRadioButton("Italic");
        styleGroup.add(rbBold); styleGroup.add(rbItalic);

        JButton btnRed   = new JButton("Red");
        JButton btnBlue  = new JButton("Blue");
        JButton btnGreen = new JButton("Green");
        JButton btnApply = new JButton("Apply");

        JPanel controlPanel = new JPanel();
        controlPanel.add(rbBold); controlPanel.add(rbItalic);
        controlPanel.add(btnRed); controlPanel.add(btnBlue);
        controlPanel.add(btnGreen); controlPanel.add(btnApply);

        add(txtInput, BorderLayout.NORTH);
        add(lblDisplay, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.SOUTH);

        final Color[] selectedColor = {Color.BLACK};
        btnRed.addActionListener(e -> selectedColor[0] = Color.RED);
        btnBlue.addActionListener(e -> selectedColor[0] = Color.BLUE);
        btnGreen.addActionListener(e -> selectedColor[0] = Color.GREEN.darker());

        btnApply.addActionListener(e -> {
            int style = rbBold.isSelected() ? Font.BOLD :
                        rbItalic.isSelected() ? Font.ITALIC : Font.PLAIN;
            lblDisplay.setText(txtInput.getText());
            lblDisplay.setFont(new Font("Arial", style, 18));
            lblDisplay.setForeground(selectedColor[0]);
        });

        setVisible(true);
    }
}

// Q35. Login Form
class LoginFormQ35 extends JFrame {
    public LoginFormQ35() {
        setTitle("Login Form");
        setSize(400, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 2, 10, 10));

        JTextField txtUsername = new JTextField();
        JPasswordField txtPassword = new JPasswordField();
        ButtonGroup bg = new ButtonGroup();
        JRadioButton rbAdmin = new JRadioButton("Admin", true);
        JRadioButton rbUser  = new JRadioButton("User");
        bg.add(rbAdmin); bg.add(rbUser);
        JPanel typePanel = new JPanel();
        typePanel.add(rbAdmin); typePanel.add(rbUser);
        JButton btnLogin = new JButton("Login");

        add(new JLabel("Username:")); add(txtUsername);
        add(new JLabel("Password:")); add(txtPassword);
        add(new JLabel("User Type:")); add(typePanel);
        add(new JLabel()); add(btnLogin);

        btnLogin.addActionListener(e -> {
            String user = txtUsername.getText();
            String pass = new String(txtPassword.getPassword());
            String type = rbAdmin.isSelected() ? "Admin" : "User";

            if (!user.isEmpty() && !pass.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Login Successful!\nUser: " + user + "\nRole: " + type,
                        "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this,
                        "Login Failed: Please enter username and password.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        setVisible(true);
    }
}

// ============================================================
// Main — Demonstrates all non-GUI questions
// ============================================================
public class ESE_Solutions {
    public static void main(String[] args) {
        System.out.println("===== Q1: Student Management =====");
        Student s1 = new Student("Aarav", 101);
        s1.setMarks(88);
        System.out.println(s1);
        GraduateStudent gs = new GraduateStudent("Priya", 201);
        gs.setMarks(82);
        System.out.println(gs);

        System.out.println("\n===== Q2: Bank Account =====");
        SavingsAccount sa = new SavingsAccount("Raj", "SB001", 2000);
        sa.deposit(500);
        sa.withdraw(1800);   // should fail (min balance)
        sa.withdraw(500);

        System.out.println("\n===== Q3: Employee Salary =====");
        Employee emp = new Employee(1, "Sita", 40000);
        emp.displaySalary();
        Manager mgr = new Manager(2, "Vikram", 80000);
        mgr.displaySalary();

        System.out.println("\n===== Q4: Library Book =====");
        Book b1 = new Book("Core Java", "Cay Horstmann", 450);
        b1.issue(); b1.issue();
        b1.returnBook();
        ReferenceBook rb = new ReferenceBook("NCERT Physics", "NCERT", 300);
        rb.issue();

        System.out.println("\n===== Q5: Shape Area =====");
        Shape[] shapes = {new Circle(5), new Rectangle(4, 6), new Triangle(3, 8)};
        for (Shape sh : shapes)
            System.out.printf("%s area = %.2f%n", sh.getClass().getSimpleName(), sh.calculateArea());

        System.out.println("\n===== Q6: Vehicle =====");
        Vehicle[] vehicles = {new Car("Tesla Model 3", 200), new Bike("Royal Enfield", 130)};
        for (Vehicle v : vehicles) { v.start(); v.display(); v.stop(); }

        System.out.println("\n===== Q7: Hospital Patient =====");
        EmergencyPatient ep = new EmergencyPatient(1, "Ravi", "Cardiac Arrest");
        ep.displayDetails();
        System.out.println("Priority: " + ep.treatmentPriority());

        System.out.println("\n===== Q8: Shopping Cart =====");
        DiscountProduct dp = new DiscountProduct("Laptop", 50000, 1, 10);
        System.out.println("Bill after 10% discount: ₹" + dp.calculateBill());

        System.out.println("\n===== Q9: Recharge Plan =====");
        SpecialPlan sp = new SpecialPlan("Super599", 84, 599);
        sp.displayPlanDetails();
        System.out.println("Benefits: " + sp.rechargeBenefits());

        System.out.println("\n===== Q10: Course Registration =====");
        OnlineCourse oc = new OnlineCourse("Java Programming", "CS101", 5000, 20);
        oc.registerStudent("Ananya");
        System.out.println("Fee after discount: ₹" + oc.calculateFee());

        System.out.println("\n===== Q11: Inheritance =====");
        new CarQ11(180, "Petrol", "Honda").displayDetails();

        System.out.println("\n===== Q12: Method Overriding =====");
        Animal[] animals = {new Dog(), new Cat()};
        for (Animal a : animals) a.makeSound();

        System.out.println("\n===== Q13: super keyword =====");
        new StudentQ13("Kiran", 20, 42).display();

        System.out.println("\n===== Q14: Abstract Classes =====");
        ShapeQ14[] sq14 = {new CircleQ14(7), new RectangleQ14(5, 3)};
        for (ShapeQ14 sh : sq14) {
            sh.displayShapeType();
            System.out.printf("  Area = %.2f%n", sh.calculateArea());
        }

        System.out.println("\n===== Q15: Interfaces =====");
        Playable[] players = {new MusicPlayer(), new VideoPlayer()};
        for (Playable p : players) { p.play(); p.pause(); }

        System.out.println("\n===== Q16: Multiple Interfaces =====");
        SmartPhone phone = new SmartPhone();
        phone.takePhoto(); phone.navigate();

        System.out.println("\n===== Q17: Package (simulated) =====");
        BookQ17 bookQ17 = new BookQ17("Design Patterns", "GoF");
        System.out.println("Book: " + bookQ17);

        System.out.println("\n===== Q18: Single Inheritance =====");
        new EmployeeQ18("Neha", 28, 55000).displayEmployee();

        System.out.println("\n===== Q19: Interface Bank =====");
        Bank acc = new CustomerAccount();
        acc.deposit(); acc.withdraw();

        System.out.println("\n===== Q20: Method Overriding (draw) =====");
        ShapeQ20[] sq20 = {new CircleQ20(), new SquareQ20()};
        for (ShapeQ20 sh : sq20) sh.draw();

        System.out.println("\n===== Q21: Bank Withdrawal Exception =====");
        try {
            BankWithdrawal.withdraw(1000, 1500);
        } catch (InsufficientBalanceException e) { /* handled inside */ }
        new TransactionHistoryThread().start();

        System.out.println("\n===== Q22: Student Marks Exception =====");
        double[] marks = {85, 90, 78, 92, 88};
        try {
            StudentMarks.validateMarks(marks);
            new Thread(new PercentageCalculator(marks)).start();
        } catch (InvalidMarksException e) { System.out.println(e.getMessage()); }

        System.out.println("\n===== Q23: Railway Reservation =====");
        try {
            RailwayReservation rr = new RailwayReservation();
            rr.bookSeats(3);
            new BookingConfirmationThread().start();
        } catch (SeatNotAvailableException e) { System.out.println(e.getMessage()); }

        System.out.println("\n===== Q24: ATM Login =====");
        ATMSystem atm = new ATMSystem();
        try { atm.login(1234, 1234); } catch (InvalidPinException e) { System.out.println(e.getMessage()); }
        new LoginCheckThread(1234, 1234).start();
        new TransactionThread().start();

        System.out.println("\n===== Q25: Voting Eligibility =====");
        try { VotingChecker.checkEligibility(16); } catch (UnderAgeException e) { /* handled inside */ }
        new VoterVerificationThread().start();

        System.out.println("\n===== Q26: Online Payment =====");
        OnlinePayment payment = new OnlinePayment();
        try { payment.processPayment(250); } catch (PaymentException e) { System.out.println(e.getMessage()); }
        new Thread(new PaymentConfirmationThread()).start();

        System.out.println("\n===== Q27: Salary Management =====");
        try {
            SalaryManager.validateSalary(45000);
            new SalarySlipThread(45000).start();
        } catch (InvalidSalaryException e) { System.out.println(e.getMessage()); }

        System.out.println("\n===== Q28: Library Fine =====");
        try {
            LibraryFine.checkDays(7);
            new FineCalculatorThread(7).start();
            new ReceiptGeneratorThread().start();
        } catch (InvalidDaysException e) { System.out.println(e.getMessage()); }

        System.out.println("\n===== Q29: Hospital Appointment =====");
        HospitalAppointment ha = new HospitalAppointment();
        try {
            ha.bookSlot(1);
            new AppointmentConfirmationThread().start();
        } catch (SlotUnavailableException e) { System.out.println(e.getMessage()); }

        System.out.println("\n===== Q30: Mobile Recharge =====");
        try {
            MobileRecharge.recharge(49);
            new RechargeProcessingThread().start();
            new SMSConfirmationThread().start();
        } catch (InvalidRechargeException e) { /* handled inside */ }

        System.out.println("\n===== Q31–35: Swing GUI (launches separately) =====");
        System.out.println("Uncomment the desired form below to launch it:");
        System.out.println("  new StudentFormQ31();");
        System.out.println("  new EmployeeFormQ32();");
        System.out.println("  new FeedbackFormQ33();");
        System.out.println("  new FontColorSelectorQ34();");
        System.out.println("  new LoginFormQ35();");

        // Uncomment ONE of these to launch the desired GUI form:
        // SwingUtilities.invokeLater(StudentFormQ31::new);
        // SwingUtilities.invokeLater(EmployeeFormQ32::new);
        // SwingUtilities.invokeLater(FeedbackFormQ33::new);
        // SwingUtilities.invokeLater(FontColorSelectorQ34::new);
        // SwingUtilities.invokeLater(LoginFormQ35::new);
    }
}
