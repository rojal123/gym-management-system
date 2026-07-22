package com.example;

public abstract class GymMember
 {
    protected int Id;
    protected String Name;
    protected String Location;
    protected String Phone;
    protected String Email;
    protected String Gender;
    protected String DOB;
    protected String MembershipStartDate;
    protected int Attendance;
    protected double LoyaltyPoints;
    protected boolean ActiveStatus;

    public GymMember(int Id, String Name, String Location, String Phone, String Email, String Gender, String DOB, String MembershipStartDate)
    {
        this.Id = Id;
        this.Name = Name;
        this.Location = Location;
        this.Phone = Phone;
        this.Email = Email;
        this.Gender = Gender;
        this.DOB = DOB;
        this.MembershipStartDate = MembershipStartDate;
        this.Attendance = 0;
        this.LoyaltyPoints = 0.0;
        this.ActiveStatus = false;
    }
    
    // Getters
    public int getId() {
        return this.Id;
    }

    public String getName() {
        return this.Name;
    }

    public String getLocation() {
        return this.Location;
    }

    public String getPhone() {
        return this.Phone;
    }

    public String getEmail() {
        return this.Email;
    }

    public String getGender() {
        return this.Gender;
    }

    public String getDOB() {
        return this.DOB;
    }

    public String getMembershipStartDate() {
        return this.MembershipStartDate;
    }

    public int getAttendance() {
        return this.Attendance;
    }

    public double getLoyaltyPoints() {
        return this.LoyaltyPoints;
    }

    public boolean getActiveStatus() {
        return this.ActiveStatus;
    }
    
    public abstract void markAttendance();

    public void activateMembership() 
    {
        ActiveStatus = true;
    }

    public void deactivateMembership()
    {
        if (ActiveStatus == false) 
        {
            System.out.println("Membership is activated ");
        } else 
        {
            System.out.println("Membership is already active.");
        }
    }

    public void resetMember()
    {
        ActiveStatus = false;
        Attendance = 0;
        LoyaltyPoints = 0.0;
    }

    public void display() {
        System.out.println("ID: " + Id );
        System.out.println("Name: "+Name);
        System.out.println("Location: "+Location);
        System.out.println("Phone: "+Phone);
        System.out.println("Email: "+Email);
        System.out.println("Gender: "+Gender);
        System.out.println("DOB: "+DOB);
        System.out.println("Membership Start Date: "+MembershipStartDate);
        System.out.println("Attendance: "+Attendance);
        System.out.println("LoyaltyPoints: "+LoyaltyPoints);
        System.out.println("ActiveStatus: "+ActiveStatus);
    }
}