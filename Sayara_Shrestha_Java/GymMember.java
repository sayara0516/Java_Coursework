/* Creating a parent class GymMember as abstract class */
public abstract class GymMember{
    protected int id;
    protected String name;
    protected String location;
    protected String phone;
    protected String email;
    protected String gender;
    protected String dob;
    protected String membershipStartDate;
    protected int attendance;
    protected double loyaltyPoints;
    protected boolean activeStatus;
    
    //Defining a Constructor to provide/initialize the required details of GymMember
    public GymMember(int id, String name, String location, String phone, String email, String gender, String dob, String membershipStartDate){
        this.id = id;
        this.name = name;
        this.location = location;
        this.phone = phone;
        this.email = email;
        this.gender = gender;
        this.dob = dob;
        this.membershipStartDate = membershipStartDate;
        //Setting default values for attendance, loyaltyPoints and activeStatus
        this.attendance = 0;
        this. loyaltyPoints = 0.0;
        this.activeStatus = false;
    }
        
        //Creating getters/accessor method for every attribute
        public int getId(){
            return id;
        }
        public String getName(){
            return name;
        }
        public String getLocation(){
            return location;
        }
        public String getPhone(){
            return phone;
        }
        public String getEmail(){
            return email;
        }
        public String getGender(){
            return gender;
        }
        public String getDOB(){
            return dob;
        }
        public String getMembershipStartDate(){
            return membershipStartDate;
        }
        public int getAttendance(){
            return attendance;
        }
        public double getLoyaltyPoints(){
            return loyaltyPoints;
        }
        public boolean getActiveStatus(){
            return activeStatus;
        }
        
        //Creating abstract method markAttendance() to track attendance of the member
        public abstract void markAttendance();
        
        //Creating concrete method activateMembership()
        public void activateMembership(){
            if(activeStatus==false){
                activeStatus = true;
                System.out.println("The membership has been activated");
            }
            else{
                System.out.println("The membership is already active");
                }
        }
        
        //Creating another concrete method deactivateMembership() 
        public void deactivateMembership(){
            if(activeStatus==false){
                System.out.println("The membership is already inactive");
            }
            else{
                activeStatus = false;
                System.out.println("The membership has been deactivated");
            }
        }
        
        //Creating another concrete method resetMember() 
        public void resetMember(){
            activeStatus = false;
            attendance = 0;
            loyaltyPoints = 0.0;
        }
        
        //Creating a display method that displays all the suitable output
        public void display(){
            System.out.println("The Gym Members details are: ");
            System.out.println("ID: " +id);
            System.out.println("Name: " +name);
            System.out.println("Location: " +location);
            System.out.println("Phone: " +phone);
            System.out.println("Email: " +email);
            System.out.println("Gender: " +gender);
            System.out.println("DOB: " +dob);
            System.out.println("Membership StartDate: " +membershipStartDate);
            System.out.println("Attendance: " +attendance);
            System.out.println("Loyalty Points: "+loyaltyPoints);
            System.out.println("Active Status: "+activeStatus);   
            }  
    }

    
        
    
