/* Creating a subclass PremiumMember of parent/super class GymMember*/
public class PremiumMember extends GymMember{
    private final double premiumCharge;//Declaring as final variable
    private String personalTrainer;
    private boolean isFullPayment;
    private double paidAmount;
    private double discountAmount;
    
    //Creating a Constructor to provide/initialize the required details of PremiumMember
    public PremiumMember(int id, String name, String location, String phone, String email, String gender, String dob, String membershipStartDate, String
    personalTrainer){
        
        //Calling the constructor of super class using super keyword
        super(id, name, location, phone, email, gender, dob, membershipStartDate);
        this.premiumCharge = 50000;//final value
        this.paidAmount = 0.0;
        this.isFullPayment = false;
        this.discountAmount = 0.0;
        this.personalTrainer = personalTrainer;
    }
    
        
        //Creating getters/accessor method for every method
        public double getPremiumCharge(){
            return premiumCharge;
        }
        public String getPersonalTrainer(){
            return personalTrainer;
        }
        public boolean getIsFullPayment(){
            return isFullPayment;
        }
        public double getPaidAmount(){
            return paidAmount;
        }
        public double getDiscountAmount(){
            return discountAmount;
        }
        
        //Implementing the abstract method markAttendance()
        @Override
        public void markAttendance(){
            attendance++;
            
            loyaltyPoints += 10;
        }
        
        //Creating a method payDueAmount()
        public String payDueAmount(double paidAmount){
            if (this.isFullPayment == true){
                return "The payment is already full. No further payment is needed.";
            }
            
            if (this.paidAmount + paidAmount > premiumCharge){
                return "The total paid amount exceeds the premium charge.";
            }
            
            this.paidAmount += paidAmount;//Updating the paidAmount with new payment
            
            if(this.paidAmount == premiumCharge){
                this.isFullPayment = true;//Payment completed
                return "Your payment is completed. The premium charge is fully paid.";
            }
            
            //When payment is not completed,calculating remainingAmount
            double remainingAmount = premiumCharge - this.paidAmount;
            return "Your payment is received.Still the remaining amount to be paid is: " + remainingAmount;
        }
        
            //Creating another method calculateDiscount()
            public void calculateDiscount(){
                if (this.isFullPayment == true){
                    this.discountAmount = 0.10*premiumCharge;//10% discount(10% of premium plan's charge)
                    System.out.println("You received a discount of: " + this.discountAmount);
                }
                else{
                    this.discountAmount = 0.0;
                    System.out.println("There is no discount applied as full payment is not done. ");
                }
            }
            
            //Creating another method reverpremiumMember()
            public void revertPremiumMember(){
                
                //Calling resetMember() method from GymMember
                super.resetMember();
                this.personalTrainer = "";
                this.isFullPayment = false;
                this.paidAmount = 0.0;
                this.discountAmount = 0.0;
            }
            
            //Overriding display() method from parent class
            @Override
            public void display(){
                super.display();
                
                //Displaying the value of certain attributes
                System.out.println("Your personal trainer is: " + this.personalTrainer);
                System.out.println("The amount to be paid is: " + this.paidAmount);
                System.out.println("The Full payment has been made: " + this.isFullPayment);
                
                double remainingAmount = premiumCharge - this.paidAmount;//Calculating remainingAmount
                System.out.println("The remaining Amount to be paid is: " + remainingAmount);
                
                //Displaying discount amount if the payment is done completely
                if(this.isFullPayment == true){
                    System.out.println("The discount amount is: " + this.discountAmount);
                }
            }
}
            
            
            
            
        
        
    
            
        
            
        
        
            
        
        
        
    
