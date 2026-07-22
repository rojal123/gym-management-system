package com.example;


public class PremiumMember extends GymMember
{
    private final double PremiumCharge;
    private String PersonalTrainer;
    private boolean isFullPayment;
    private double PaidAmount;
    private double DiscountAmount;

    public PremiumMember(int id, String name, String location, String phone, String email, String gender,
                         String DOB, String membershipStartDate, String personalTrainer) {
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);
        this.PremiumCharge=50000;
        this.PersonalTrainer = personalTrainer;
        this.isFullPayment = false;
        this.PaidAmount = 0;
        this.DiscountAmount = 0;
    }

     public double getPremiumCharge() {
        return this.PremiumCharge;
    }

    public String getPersonalTrainer() {
        return this.PersonalTrainer;
    }

    public boolean isFullPayment() {
        return this.isFullPayment;
    }

    public double getPaidAmount() {
        return this.PaidAmount;
    }

    public double getDiscountAmount() {
        return this.DiscountAmount;
    }
     
    @Override
    public void markAttendance() 
    {
        this.Attendance++;
        this.LoyaltyPoints = LoyaltyPoints+10;
    }

    public String payDueAmount(double PaidAmount)
    {
        if (isFullPayment)
        {
            return "Payment already Done";
        }
        if (PaidAmount  > PremiumCharge) 
        {
            return "Amount exceeds Premium charge";
        }
        
        this. PaidAmount += PaidAmount;
        if(this.PaidAmount >= PremiumCharge)
        {
            this.isFullPayment=true;
        }
        double remainingAmount = this.PremiumCharge - this.PaidAmount;
        return "Payment successful. Remaining amount: " + remainingAmount;
    }

    public void calculateDiscount() 
    {
        if (isFullPayment)
        {
            DiscountAmount = PremiumCharge * 0.10;
            System.out.println("Discount amount: " + DiscountAmount);
        } 
        else
        {
            System.out.println("No discount is given");
        }
    }

    public void revertPremiumMember() 
    {
        resetMember();
        this.PersonalTrainer = "";
        this.isFullPayment = false;
        this.PaidAmount = 0;
        this.DiscountAmount = 0;
    }

    @Override
    public void display() 
    {
        super.display();
        System.out.println("Personal Trainer: " + PersonalTrainer );
        System.out.println("Paid Amount: " + PaidAmount );
        System.out.println("Full Payment: " + isFullPayment);
        if (isFullPayment)
        {
            System.out.println("Discount Amount: " + DiscountAmount);
        }
    }
}