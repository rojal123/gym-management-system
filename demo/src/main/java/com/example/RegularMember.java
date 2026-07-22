package com.example;

public class RegularMember extends GymMember
{
    private final int attendanceLimit;
    private boolean IsEligibleForUpgrade;
    private String RemovalReason;
    private String ReferralSource;
    private String Plan;
    private double Price;

    public RegularMember(int id, String name, String location, String phone, String email, 
                        String gender, String DOB, String membershipStartDate, String referralSource)
    {
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);
        this.attendanceLimit = 30;
        this.IsEligibleForUpgrade = false;
        this.Plan = "basic";
        this.Price = 6500;
        this.RemovalReason = "";
        this.ReferralSource = ReferralSource;
    }
    
    // Getters
    public int getAttendanceLimit() 
    {
        return this.attendanceLimit;
    }
    
    public boolean getIsEligibleForUpgrade()
    {
        return this.IsEligibleForUpgrade;
    }

    public String getPlan() {
        return this.Plan;
    }

    public String getReferralSource() 
    {
        return this.ReferralSource;
    }
    

    public String getRemovalReason() 
    {
        return this.RemovalReason;
    }
    
    public double getPrice() 
    {
        return this.Price;
    }

    @Override
    public void markAttendance() 
    {
        this.Attendance++;
        this.LoyaltyPoints =LoyaltyPoints+5;
        if (Attendance >= attendanceLimit)
        {
            this.IsEligibleForUpgrade = true;
        }
        else
        {
            System.out.println("Membership is not active");
        }
    }

    public double getPlanPrice(String plan)
    {
        switch (plan.toLowerCase()) 
        {
            case "basic":
                return 6500;
            case "standard": 
                return 12500;
            case "deluxe":
                return 18500;
            default: 
                return -1;
        }
    }

    public String upgradePlan(String Plan)
    {
        if(this.IsEligibleForUpgrade)
        {
        double Price = getPlanPrice(Plan);
         if (Price != - 1) 
            {
               this.Plan =Plan;
               this.Price =Price;
               return "Plan upgraded to " + Plan + " with price " + Price;
            }
            else
            {
                return"invalid plan selected";
            }
        }else
        {
            return "Member is not eligible for upgrade";
        }
    }
        
    public void revertRegularMember(String removalReason)
    {
        resetMember();
        this.IsEligibleForUpgrade = false;
        this.Plan = "basic";
        this.Price = 6500;
        this.RemovalReason = removalReason;
    }

    @Override
    public void display() 
    {
        super.display();
        System.out.println("Plan: " + Plan + "Price: " + Price);
        if (!RemovalReason.isEmpty())//!this =updgrate as it is empty or not.
        {
            System.out.println("Removal Reason: " + RemovalReason);
        }
    }
}
