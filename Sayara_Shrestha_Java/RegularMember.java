 /*Creating a subclass RegularMember of Super/Parent class GymMember*/
public class RegularMember extends GymMember{
    private final int attendanceLimit;//Declaring as a Final Variable
    private boolean isEligibleForUpgrade;
    private String removalReason;
    private String referralSource;
    private String plan;
    private double price;
    
    //Defining a constructor to initialize/provide the required details of RegularMember
    public RegularMember(int id, String name, String location, String phone, String email, String gender, String dob, String membershipStartDate, String
    referralSource){
        
        //Calling the Constructor of super class using super keyword 
        super(id, name, location, phone, email, gender, dob, membershipStartDate);
        this.isEligibleForUpgrade = false;
        this.attendanceLimit = 30;//Final value
        this.plan = "basic";
        this.price = 6500;
        this.removalReason = "";
        this.referralSource = referralSource;
    }
        
        //Creating getters/accessor method for every attribute
        public int getAttendanceLimit(){
            return attendanceLimit;
        }
        public boolean getIsEligibleForUpgrade(){
            return isEligibleForUpgrade;
        }
        public String getRemovalReason(){
            return removalReason;
        }
        public String getReferralSource(){
            return referralSource;
        }
        public String getPlan(){
            return plan;
        }
        public double getPrice(){
            return price;
        }
        
        //Implementing the abstract method markAttendance() 
        @Override
        public void markAttendance(){
            attendance++;
            
            loyaltyPoints += 5;
        }
        
        //Creating a method getPlanPrice() 
        public double getPlanPrice(String plan){
            
            //Using switch case statement
            switch (plan.toLowerCase()) {
                case "basic":
                    return 6500;
                    
                case "standard":
                    return 12500;
                        
                case "deluxe":
                    return 18500;
                    
                default:
                    return -1;//Return -1 if invalid plan is passed
                    
                }
            }
            
            //Creating another method upgradePlan() to upgrade the plan subscribed by the member if eligible
            public String upgradePlan(String newPlan){
                if (getAttendance() >= attendanceLimit){
                    isEligibleForUpgrade = true;
                    System.out.println(name + " is eligible for upgrading");
                }
                else{
                    System.out.println(" You are not eligible for upgrade yet. Your attendance is not sufficient.");
                }
                
                //Checking if the new plan is same as the current plan
                if (this.plan.equals(newPlan)) {
                    return "You are already subscribed to the " + plan + " plan. ";
                }
                
                //Validating the new Plan
                double newPrice = getPlanPrice(newPlan);
                if (newPrice == -1){
                    return "You have selected an invalid plan. Please choose a valid one(Basic, Standard or Deluxe).";
                }
                
                //Checking validity and updating plan and price
                this.plan = newPlan;
                this.price = newPrice;
                return "Your plan has been upgraded to " + newPlan + "Your new price is:" + newPrice;
            }
            
            //Creating another method revertRegularMember() 
            public void revertRegularMember(String removalReason){
                
                //Calling the resetMember() method from GymberMember
                super.resetMember();
                this.isEligibleForUpgrade = false;
                this.plan = "basic";
                this.price = 6500;
                this.attendance = 0;
                this.loyaltyPoints = 0.0;
                this.referralSource = referralSource;
                this.removalReason = removalReason;
                
                System.out.println("The reason for member reverting to the basic plan is: " + removalReason);
            }
                
                //Overriding the display() method from parent class
                @Override
                public void display() {
                    super.display();
                    
                    //Displaying
                    System.out.println("The plan of the member is: " + plan);
                    System.out.println("The price associated with the plan is: " + price);
                    
                    if (removalReason.isBlank() == false){
                        System.out.println("The Removal Reason of member is: " +removalReason);
                    }
                }
             }
            
            
    
    
        
        
        
        
        
        
    
    
    
