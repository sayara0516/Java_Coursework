import java.awt.*;
import javax.swing.*;
import java.util.ArrayList;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GymGUI{

    //Inside variable inside the class and outside the main method
    /*
     * label
     * textfields
     * textArea
     * button
     * combobox
     */

    private ArrayList<GymMember> member =  new ArrayList<GymMember>();
    private JFrame guiFrame;
    private JPanel homePanel,regularPanel,premiumPanel;
    private JLabel idLabelR, idLabelP, nameLabelR,nameLabelP, locationLabelR, locationLabelP, phoneLabelR,phoneLabelP, emailLabelR, emailLabelP, genderLabelR, genderLabelP,
    dobLabelR,dobLabelP, membershipStartDateLabelR,membershipStartDateLabelP, referralSourceLabel, paidAmountLabel,removalReasonLabel, trainersNameLabel, planLabel, 
    regularPlanPriceLabel, premiumPlanChargeLabel, discountAmountLabel;
    private JTextField idRTF, idPTF, nameRTF,namePTF, locationRTF, locationPTF, phoneRTF, phonePTF, emailRTF, emailPTF, referralSourceTF, paidAmountTF, trainersNameTF, regularPlanPriceTF, premiumPlanChargeTF, discountAmountTF;
    private JTextArea removalReasonTA;
    private JComboBox dobYearComboBox, dobMonthComboBox, dobDayComboBox, msYearComboBox, msMonthComboBox, msDayComboBox, planComboBox, yearCB, monthCB, dayCB,
    msYearCB,msMonthCB, msDayCB;
    private JButton addRegularMemberBtn, addPremiumMemberBtn, activateMembershipBtnR,activateMembershipBtnP, deactivateMembershipBtnR,deactivateMembershipBtnP,
    markAttendanceBtnR,markAttendanceBtnP, revertRegularMemberBtn,revertPremiumMemberBtn, displayRegBtn, displayPreBtn, clearRegBtn, clearPreBtn, submitRegularBtn, submitPremiumBtn;
    private JRadioButton maleRRB, femaleRRB, othersRRB, malePRB, femalePRB, othersPRB;
    private ButtonGroup genderGroupR, genderGroupP;
    private JCheckBox fullPaymentCB;

    public GymGUI(){
        guiFrame = new JFrame("24046488 Sayara Shrestha - GymGUI");
        guiFrame.setSize(750,850);
        guiFrame.setResizable(true);
        guiFrame.setLayout(null);
        guiFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //For Home Panel
        homePanel = new JPanel();
        homePanel.setLayout(null);
        homePanel.setSize(750,850);
        // Components of the home panel
        JLabel welcomeLabel = new JLabel("Welcome to Gym");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 18));
        welcomeLabel.setBounds(250, 100, 300, 30);
        // Creating buttons for switching to other panels
        addRegularMemberBtn = new JButton("Add to Regular Member");
        addRegularMemberBtn.setBounds(90, 200, 200, 50);

        addPremiumMemberBtn = new JButton("Add to Premium Member");
        addPremiumMemberBtn.setBounds(350, 200, 200, 50);
        // Adding components to the home panel
        homePanel.add(welcomeLabel);
        homePanel.add(addRegularMemberBtn);
        homePanel.add(addPremiumMemberBtn);

        //For regular Panel
        regularPanel = new JPanel();
        regularPanel.setLayout(null);
        regularPanel.setSize(750,850);
        //Components of Regular Panel
        JLabel regwelcomeLabel = new JLabel("Regular Member");
        regwelcomeLabel.setFont(new Font("Arial", Font.BOLD, 19));
        regwelcomeLabel.setBounds(250,5,250,30);
        regularPanel.add(regwelcomeLabel);
        // Section Title: Personal Details
        JLabel personalDetailsLabel = new JLabel("Personal Details:");
        personalDetailsLabel.setFont(new Font("Arial", Font.BOLD, 16));
        personalDetailsLabel.setBounds(40, 20, 200, 30);
        regularPanel.add(personalDetailsLabel);

        idLabelR = new JLabel("Member ID:");
        idLabelR.setBounds(50,50,150,30);
        idRTF = new JTextField(20);
        idRTF.setBounds(140,50,170,30);

        nameLabelR = new JLabel("Name:");
        nameLabelR.setBounds(360,50,150,30);
        nameRTF = new JTextField(20);
        nameRTF.setBounds(420,50,170,30);

        dobLabelR = new JLabel("Date of Birth: ");
        dobLabelR.setBounds(50,90,200,30);

        //looping and creating combobox for date of birth
        String[] years = new String[61];
        for(int i = 0; i<61; i++){
            years[i] = String.valueOf(1947+i);
        }
        String[] months = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};

        String[] days = new String[31];
        for(int i = 0;i<31; i++){
            days[i] = String.valueOf(i+1);
        }
        dobYearComboBox = new JComboBox<>(years);
        dobYearComboBox.setBounds(140,90,70,30);
        dobMonthComboBox = new JComboBox<>(months);
        dobMonthComboBox.setBounds(220,90,70,30);
        dobDayComboBox = new JComboBox<>(days);
        dobDayComboBox.setBounds(300,90,60,30);

        genderLabelR = new JLabel("Gender:");
        genderLabelR.setBounds(50,120,150,30);

        //Creating radio button for gender that helps in selecting only one option each time
        maleRRB = new JRadioButton("Male");
        maleRRB.setBounds(140,123,80,30);
        femaleRRB = new JRadioButton("Female");
        femaleRRB.setBounds(220,123,80,30);
        othersRRB= new JRadioButton("others");
        othersRRB.setBounds(300,123,80,30);

        genderGroupR = new ButtonGroup();
        genderGroupR.add(maleRRB);
        genderGroupR.add(femaleRRB);
        genderGroupR.add(othersRRB);

        //Section Title: Contact Details
        JLabel contactDetailsLabel = new JLabel("Contact Details:");
        contactDetailsLabel.setFont(new Font("Arial", Font.BOLD, 16));
        contactDetailsLabel.setBounds(40, 155, 200, 30);
        regularPanel.add(contactDetailsLabel);

        phoneLabelR = new JLabel("Phone: ");
        phoneLabelR.setBounds(50,190,80,30);
        phoneRTF = new JTextField();
        phoneRTF.setBounds(140,190,170,30);

        locationLabelR = new JLabel("Location: ");
        locationLabelR.setBounds(360,190,90,30);
        locationRTF = new JTextField();
        locationRTF.setBounds(420,190,170,30);

        emailLabelR = new JLabel("Email Address: ");
        emailLabelR.setBounds(50,230,100,30);
        emailRTF = new JTextField();
        emailRTF.setBounds(140,230,170,30);

        //Section Title: Membership Details
        JLabel membershipDetailsLabel = new JLabel("Membership Details:");
        membershipDetailsLabel.setFont(new Font("Arial", Font.BOLD, 16));
        membershipDetailsLabel.setBounds(40, 270, 200, 30);
        regularPanel.add(membershipDetailsLabel);

        membershipStartDateLabelR = new JLabel("Membership Start Date: ");
        membershipStartDateLabelR.setBounds(50,310,150,30);

        //Looping and creating combobox for membershipstart date
        String[] memyears = new String[11];
        for(int i=0; i<11; i++){
            memyears[i] = String.valueOf(2015+i);
        }

        String[] memmonths = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};

        String[] memdays = new String[31];
        for(int i =0; i<31; i++){
            memdays[i] = String.valueOf(i+1);
        }

        msYearComboBox = new JComboBox<>(memyears);
        msYearComboBox.setBounds(200,310,70,30);
        msMonthComboBox =  new JComboBox<>(memmonths);
        msMonthComboBox.setBounds(280,310,70,30);
        msDayComboBox = new JComboBox<>(memdays);
        msDayComboBox.setBounds(360,310,60,30);

        referralSourceLabel = new JLabel("Referral Source: ");
        referralSourceLabel.setBounds(50,350,150,30);
        referralSourceTF = new JTextField();
        referralSourceTF.setBounds(200,350,170,30);

        //Section Title: Removal Details
        JLabel removalDetailsLabel = new JLabel("Removal Details:");
        removalDetailsLabel.setFont(new Font("Arial", Font.BOLD, 16));
        removalDetailsLabel.setBounds(40, 380, 150, 30);
        regularPanel.add(removalDetailsLabel);

        removalReasonLabel = new JLabel("Removal Reason: ");
        removalReasonLabel.setBounds(50,420,150,30);
        removalReasonTA = new JTextArea();
        removalReasonTA.setBounds(200,400,250,70);

        //Section Title: Plan Details
        JLabel planDetailsLabel = new JLabel("Plan Details:");
        planDetailsLabel.setFont(new Font("Arial", Font.BOLD, 16));
        planDetailsLabel.setBounds(40, 460, 150, 30);
        regularPanel.add(planDetailsLabel);

        planLabel = new JLabel("Plan: ");
        planLabel.setBounds(50,490,200,30);
        String[] plans = {"Basic", "Standard", "Deluxe"};
        planComboBox = new JComboBox<>(plans);
        planComboBox.setBounds(110,490,150,30);

        regularPlanPriceLabel = new JLabel("Regular Plan Price:");
        regularPlanPriceLabel.setBounds(360,490,300,30);
        regularPlanPriceTF = new JTextField();
        regularPlanPriceTF.setBounds(480,480,100,50);
        regularPlanPriceTF.setEditable(false);

        //Buttons for Regular Member 
        activateMembershipBtnR = new JButton("Activate Membership");
        activateMembershipBtnR.setBounds(60,580,160,40);
        markAttendanceBtnR = new JButton("Mark Attendance");
        markAttendanceBtnR.setBounds(250,580,160,40);
        deactivateMembershipBtnR = new JButton("Deactivate Membership");
        deactivateMembershipBtnR.setBounds(430,580,180,40);
        submitRegularBtn = new JButton("Confirm and Add");
        submitRegularBtn.setBounds(250,640,180,50);
        displayRegBtn = new JButton("Display");
        displayRegBtn.setBounds(80, 660, 120, 40); 
        revertRegularMemberBtn = new JButton("Revert Regular Member");
        revertRegularMemberBtn.setBounds(410,710,200,45);
        clearRegBtn = new JButton("Clear");
        clearRegBtn.setBounds(465,660,130,40);

       
        //Adding components to regular panel
        regularPanel.add(idLabelR);
        regularPanel.add(idRTF);
        regularPanel.add(nameLabelR);
        regularPanel.add(nameRTF);
        regularPanel.add(dobLabelR);
        regularPanel.add(dobYearComboBox);
        regularPanel.add(dobMonthComboBox);
        regularPanel.add(dobDayComboBox);
        regularPanel.add(genderLabelR);
        regularPanel.add(maleRRB);
        regularPanel.add(femaleRRB);
        regularPanel.add(othersRRB);
        regularPanel.add(phoneLabelR);
        regularPanel.add(phoneRTF);
        regularPanel.add(locationLabelR);
        regularPanel.add(locationRTF);
        regularPanel.add(emailLabelR);
        regularPanel.add(emailRTF);
        regularPanel.add(membershipStartDateLabelR);
        regularPanel.add(msYearComboBox);
        regularPanel.add(msMonthComboBox);
        regularPanel.add(msDayComboBox);
        regularPanel.add(referralSourceLabel);
        regularPanel.add(referralSourceTF);
        regularPanel.add(removalReasonLabel);
        regularPanel.add(removalReasonTA);
        regularPanel.add(planLabel);
        regularPanel.add(planComboBox);
        regularPanel.add(regularPlanPriceLabel);
        regularPanel.add(regularPlanPriceTF);
        regularPanel.add(submitRegularBtn);
        regularPanel.add(activateMembershipBtnR);
        regularPanel.add(deactivateMembershipBtnR);
        regularPanel.add(markAttendanceBtnR);
        regularPanel.add(revertRegularMemberBtn);
        regularPanel.add(displayRegBtn);
        regularPanel.add(clearRegBtn);

        
        //For Premium Panel
        premiumPanel = new JPanel();
        premiumPanel.setLayout(null);
        premiumPanel.setSize(750,850);
        //Components of Premium Panel
        JLabel prewelcomeLabel = new JLabel("Premium Member");
        prewelcomeLabel.setFont(new Font("Arial", Font.BOLD, 19));
        prewelcomeLabel.setBounds(250,5,250,30);
        premiumPanel.add(prewelcomeLabel);
        // Section Title: Personal Details
        JLabel personalPDetailsLabel = new JLabel("Personal Details:");
        personalPDetailsLabel.setFont(new Font("Arial", Font.BOLD, 16));
        personalPDetailsLabel.setBounds(40, 20, 200, 30);
        premiumPanel.add(personalPDetailsLabel);

        idLabelP = new JLabel("Member ID:");
        idLabelP.setBounds(50,50,150,30);
        idPTF = new JTextField(20);
        idPTF.setBounds(140,50,170,30);

        nameLabelP = new JLabel("Name:");
        nameLabelP.setBounds(360,50,150,30);
        namePTF = new JTextField(20);
        namePTF.setBounds(420,50,170,30);

        dobLabelP = new JLabel("Date of Birth: ");
        dobLabelP.setBounds(50,90,200,30);

        //looping and creating combobox for date of birth
        String[] pyears = new String[61];
        for(int i = 0; i<61; i++){
            pyears[i] = String.valueOf(1947+i);
        }
        String[] pmonths = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};

        String[] pdays = new String[31];
        for(int i = 0;i<31; i++){
            pdays[i] = String.valueOf(i+1);
        }
        yearCB= new JComboBox<>(pyears);
        yearCB.setBounds(140,90,70,30);
        monthCB = new JComboBox<>(pmonths);
        monthCB.setBounds(220,90,70,30);
        dayCB = new JComboBox<>(pdays);
        dayCB.setBounds(300,90,60,30);

        genderLabelP = new JLabel("Gender:");
        genderLabelP.setBounds(50,120,150,30);

        //Creating radio button for gender that helps in selecting only one option each time
        malePRB = new JRadioButton("Male");
        malePRB.setBounds(140,123,80,30);
        femalePRB = new JRadioButton("Female");
        femalePRB.setBounds(220,123,80,30);
        othersPRB= new JRadioButton("others");
        othersPRB.setBounds(300,123,80,30);

        genderGroupP = new ButtonGroup();
        genderGroupP.add(malePRB);
        genderGroupP.add(femalePRB);
        genderGroupP.add(othersPRB);

        //Section Title: Contact Details
        JLabel pcontactDetailsLabel = new JLabel("Contact Details:");
        pcontactDetailsLabel.setFont(new Font("Arial", Font.BOLD, 16));
        pcontactDetailsLabel.setBounds(40, 155, 200, 30);
        premiumPanel.add(pcontactDetailsLabel);

        phoneLabelP = new JLabel("Phone: ");
        phoneLabelP.setBounds(50,190,80,30);
        phonePTF = new JTextField();
        phonePTF.setBounds(140,190,170,30);

        locationLabelP = new JLabel("Location: ");
        locationLabelP.setBounds(360,190,90,30);
        locationPTF = new JTextField();
        locationPTF.setBounds(420,190,170,30);

        emailLabelP = new JLabel("Email Address: ");
        emailLabelP.setBounds(50,230,100,30);
        emailPTF = new JTextField();
        emailPTF.setBounds(140,230,170,30);

        //Section Title: Membership Details
        JLabel pmembershipDetailsLabel = new JLabel("Membership Details:");
        pmembershipDetailsLabel.setFont(new Font("Arial", Font.BOLD, 16));
        pmembershipDetailsLabel.setBounds(40, 270, 200, 30);
        premiumPanel.add(pmembershipDetailsLabel);

        membershipStartDateLabelP = new JLabel("Membership Start Date: ");
        membershipStartDateLabelP.setBounds(50,310,150,30);

        //Looping and creating combobox for membershipstart date
        String[] pmemyears = new String[11];
        for(int i=0; i<11; i++){
            pmemyears[i] = String.valueOf(2015+i);
        }

        String[] pmemmonths = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};

        String[] pmemdays = new String[31];
        for(int i =0; i<31; i++){
            pmemdays[i] = String.valueOf(i+1);
        }

        msYearCB = new JComboBox<>(pmemyears);
        msYearCB.setBounds(200,310,70,30);
        msMonthCB=  new JComboBox<>(pmemmonths);
        msMonthCB.setBounds(280,310,70,30);
        msDayCB= new JComboBox<>(pmemdays);
        msDayCB.setBounds(360,310,60,30);

        trainersNameLabel = new JLabel("Personal Trainer: ");
        trainersNameLabel.setBounds(50, 350, 150,30);
        trainersNameTF = new JTextField();
        trainersNameTF.setBounds(200,350,150,30);

        paidAmountLabel = new JLabel("Paid Amount: ");
        paidAmountLabel.setBounds(50,390,150,30);
        paidAmountTF = new JTextField();
        paidAmountTF.setBounds(200,390,150,30);

        //Section Title: Payment Details
        JLabel paymentDetailsLabel = new JLabel("Payment Details:");
        paymentDetailsLabel.setFont(new Font("Arial", Font.BOLD, 16));
        paymentDetailsLabel.setBounds(40, 430, 200, 30);
        premiumPanel.add(paymentDetailsLabel);

        premiumPlanChargeLabel = new JLabel("Premium Plan Charge: ");
        premiumPlanChargeLabel.setBounds(50,460,180,30);
        premiumPlanChargeTF = new JTextField("50000");
        premiumPlanChargeTF.setEditable(false);
        premiumPlanChargeTF.setBounds(200,460,120,30);

        fullPaymentCB = new JCheckBox("Full Payment Done?");
        fullPaymentCB.setBounds(360,490,180,30);

        discountAmountLabel = new JLabel("Discount Amount: ");
        discountAmountLabel.setBounds(350,460,200,30);
        discountAmountTF = new JTextField("0.00");
        discountAmountTF.setEditable(false);
        discountAmountTF.setBounds(460,460,120,30);

        //Buttons for premium panel
        activateMembershipBtnP = new JButton("Activate Membership");
        activateMembershipBtnP.setBounds(60,580,160,40);
        markAttendanceBtnP = new JButton("Mark Attendance");
        markAttendanceBtnP.setBounds(250,580,160,40);
        deactivateMembershipBtnP = new JButton("Deactivate Membership");
        deactivateMembershipBtnP.setBounds(430,580,180,40);
        submitPremiumBtn = new JButton("Confirm and Add");
        submitPremiumBtn.setBounds(250,640,180,50);
        displayPreBtn = new JButton("Display");
        displayPreBtn.setBounds(80, 660, 120, 40); 
        revertPremiumMemberBtn = new JButton("Revert Premium Member");
        revertPremiumMemberBtn.setBounds(410, 710,200,45); 
        clearPreBtn = new JButton("Clear");
        clearPreBtn.setBounds(465,660,130,40);

        //Adding components to premium panel 
        premiumPanel.add(idLabelP);
        premiumPanel.add(idPTF);
        premiumPanel.add(nameLabelP);
        premiumPanel.add(namePTF);
        premiumPanel.add(dobLabelP);
        premiumPanel.add(yearCB);
        premiumPanel.add(monthCB);
        premiumPanel.add(dayCB);
        premiumPanel.add(genderLabelP);
        premiumPanel.add(malePRB);
        premiumPanel.add(femalePRB);
        premiumPanel.add(othersPRB);
        premiumPanel.add(phoneLabelP);
        premiumPanel.add(phonePTF);
        premiumPanel.add(locationLabelP);
        premiumPanel.add(locationPTF);
        premiumPanel.add(emailLabelP);
        premiumPanel.add(emailPTF);
        premiumPanel.add(membershipStartDateLabelP);
        premiumPanel.add(msYearCB);
        premiumPanel.add(msMonthCB);
        premiumPanel.add(msDayCB);
        premiumPanel.add(trainersNameLabel);
        premiumPanel.add(trainersNameTF);
        premiumPanel.add(paidAmountLabel);
        premiumPanel.add(paidAmountTF);
        premiumPanel.add(premiumPlanChargeLabel);
        premiumPanel.add(premiumPlanChargeTF);
        premiumPanel.add(discountAmountLabel);
        premiumPanel.add(discountAmountTF);
        premiumPanel.add(fullPaymentCB);
        premiumPanel.add(activateMembershipBtnP);
        premiumPanel.add(deactivateMembershipBtnP);
        premiumPanel.add(markAttendanceBtnP);
        premiumPanel.add(submitPremiumBtn);
        premiumPanel.add(revertPremiumMemberBtn);
        premiumPanel.add(displayPreBtn);
        premiumPanel.add(clearPreBtn);

        //Back to Home Buttons
        JButton backToHomeFromRegularBtn = new JButton("Back to Home");
        backToHomeFromRegularBtn.setBounds(130, 710, 150, 50);
        regularPanel.add(backToHomeFromRegularBtn);

        JButton backToHomeFromPremiumBtn = new JButton("Back to Home");
        backToHomeFromPremiumBtn.setBounds(130, 710, 150, 50);
        premiumPanel.add(backToHomeFromPremiumBtn);

        //Add Panels to the frame 
        guiFrame.add(homePanel);
        guiFrame.add(regularPanel);
        guiFrame.add(premiumPanel);

        //Making the panels visible
        homePanel.setVisible(true);
        regularPanel.setVisible(false); 
        premiumPanel.setVisible(false);

        //adding action listener to addRegularMemberBtn to switch the panels
        addRegularMemberBtn.addActionListener(new ActionListener(){
                @Override
                public void actionPerformed(ActionEvent e){
                    regularPanel.setVisible(true);
                    premiumPanel.setVisible(false);
                    homePanel.setVisible(false);
                }
            });

        //adding action listener to addPremiumMemberBtn to switch the panels
        addPremiumMemberBtn.addActionListener(new ActionListener(){
                @Override
                public void actionPerformed(ActionEvent e){
                    premiumPanel.setVisible(true);
                    homePanel.setVisible(false);
                    regularPanel.setVisible(false);

                }
            });

        //adding action listener to backtohomeFromRegularBtn
        backToHomeFromRegularBtn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    regularPanel.setVisible(false);
                    homePanel.setVisible(true);
                }
            });

        //adding action listener to backtohomeFromPremiumBtn
        backToHomeFromPremiumBtn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    premiumPanel.setVisible(false);
                    homePanel.setVisible(true);
                }
            });
        //adding action listener to planComboBox for updating price according to plan
        planComboBox.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    String selectedPlan = (String) planComboBox.getSelectedItem();
                    int price = 0;
                    if (selectedPlan.equals("Basic")) {
                        price = 6500;  // Set price for Basic plan
                    }
                    else if (selectedPlan.equals("Standard")){
                        price = 12500;//For standard plan
                    }
                    else if(selectedPlan.equals("Deluxe")){
                        price = 18500;//For deluxe Plan
                    }
                    regularPlanPriceTF.setText(Integer.toString(price));  // Update price field
                }
            });

        //adding action listener to activate membership for REGULAR panel
        activateMembershipBtnR.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e){
                    if (idRTF.getText().isEmpty()) {
                        JOptionPane.showMessageDialog(guiFrame, "Please enter a Member ID.", "Error", JOptionPane.ERROR_MESSAGE);
                        return; // Exit the method if the ID is empty
                    }
                    //Getting the member Id entered by user
                    try{
                        int enteredId = Integer.parseInt(idRTF.getText());

                        GymMember foundMember = null;// foundMember = temporary variable of type GymMember

                        for(GymMember  am : member){

                            if(am.getId() == enteredId){

                                foundMember = am; //Storing the foundmember
                                break;
                            }
                        }
                        if(foundMember != null){
                            foundMember.activateMembership();//calling the method to activate membership
                            JOptionPane.showMessageDialog(guiFrame, "Membership Activated","Found Message",JOptionPane.INFORMATION_MESSAGE);
                        }
                        else{
                            JOptionPane.showMessageDialog(guiFrame, "Member Id Not Found","Not Found",JOptionPane.ERROR_MESSAGE); 
                        }
                    } catch(NumberFormatException ex){
                        JOptionPane.showMessageDialog(guiFrame, "Invalid Id format","Error",JOptionPane.ERROR_MESSAGE);
                    }

                } 
            });

        //adding action listener to deactivate membership of REGULAR
        deactivateMembershipBtnR.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e){
                    if (idRTF.getText().isEmpty()) {
                        JOptionPane.showMessageDialog(guiFrame, "Please enter a Member ID.", "Error", JOptionPane.ERROR_MESSAGE);
                        return; // Exit the method if the ID is empty
                    } 
                    //Getting the member Id entered by user
                    try{
                        int enteredId = Integer.parseInt(idRTF.getText());
                        //Creating a variable to store deactivated member
                        GymMember deMember = null;
                        for(GymMember  dm : member){
                            if(dm.getId() == enteredId){
                                deMember = dm; //Storing the foundmember
                                break;
                            }
                        }
                        if(deMember != null){
                            deMember.deactivateMembership();//calling the method to deactivate membership
                            JOptionPane.showMessageDialog(guiFrame, "Membership deactivated","Deactivated Message",JOptionPane.INFORMATION_MESSAGE);
                        }
                        else{
                            JOptionPane.showMessageDialog(guiFrame, "This member's membership is already deactivated.", "Already Deactivated",
                                JOptionPane.WARNING_MESSAGE); 
                        }
                    }catch(NumberFormatException ex){
                        JOptionPane.showMessageDialog(guiFrame, "Invalid Id format","Error",JOptionPane.ERROR_MESSAGE);
                    }
                }          
            });

        //adding action listener to mark attendance of REGULAR
        markAttendanceBtnR.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if (idRTF.getText().isEmpty()) {
                        JOptionPane.showMessageDialog(guiFrame, "Please enter a Member ID.", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    try {
                        int markId = Integer.parseInt(idRTF.getText());
                        GymMember markMember = null;
                        // Finding member with matching ID
                        for (GymMember mm : member) {
                            if (mm.getId() == markId) {
                                markMember = mm;
                                break;
                            }
                        }
                        if (markMember != null) {
                            if (markMember.getActiveStatus()) {
                                int previousAttendance = markMember.getAttendance(); // Before marking
                                markMember.markAttendance();                         // Increase attendance
                                int currentAttendance = markMember.getAttendance();  // After marking
                                JOptionPane.showMessageDialog(guiFrame,"Attendance marked successfully for Member ID: " + markId + "\n" +
                                    "Previous Attendance:" + previousAttendance + "\n" +"Current Attendance: " + currentAttendance,"Attendance Marked", 
                                    JOptionPane.INFORMATION_MESSAGE);
                            } 
                            else {
                                JOptionPane.showMessageDialog(guiFrame,"Cannot mark attendance. Membership is inactive.","Inactive Member",
                                    JOptionPane.ERROR_MESSAGE);
                            }
                        }
                        else {
                            JOptionPane.showMessageDialog(guiFrame,"Member with ID " + markId + " does not exist.","Member Not Found",
                                JOptionPane.ERROR_MESSAGE);
                        }
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(guiFrame,"Invalid ID format. Please enter a valid number.","Error", 
                            JOptionPane.ERROR_MESSAGE);
                    }
                }
            });

        //adding action listener to revert regular member
        revertRegularMemberBtn.addActionListener(new ActionListener(){
                @Override
                public void actionPerformed(ActionEvent e){
                    if(idRTF.getText().isEmpty()){
                        JOptionPane.showMessageDialog(guiFrame, "Please enter a member ID to revert", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    try{
                        int revertId  = Integer.parseInt(idRTF.getText());

                        for(GymMember rrm : member){
                            if(rrm.getId() == revertId){
                                if(rrm instanceof RegularMember){
                                    String removalReason = JOptionPane.showInputDialog(guiFrame, "Enter the reason for reverting");
                                    if(removalReason != null && !removalReason.isEmpty()){
                                        //calling the revert regular method
                                        ((RegularMember) rrm).revertRegularMember(removalReason);
                                        JOptionPane.showMessageDialog(guiFrame,"Regular member reverted successfully","Success Message", JOptionPane.INFORMATION_MESSAGE);
                                    } 
                                    else{
                                        JOptionPane.showMessageDialog(guiFrame, "Removal Reason is needed", "Error", JOptionPane.ERROR_MESSAGE);
                                    }
                                }
                                else{
                                    JOptionPane.showMessageDialog(guiFrame, "This member is not a RegularMember", "Error", JOptionPane.ERROR_MESSAGE);
                                }
                                return;
                            }
                        }
                        JOptionPane.showMessageDialog(guiFrame,"No member found with entered ID", "Error", JOptionPane.ERROR_MESSAGE);
                    }catch (NumberFormatException ex){
                        JOptionPane.showMessageDialog(guiFrame,"Invalid ID format.Please enter a valid integer","Error",JOptionPane.ERROR_MESSAGE);
                    }

                }
            });

        //adding actionlistener for submitRegularBtn for regular
        submitRegularBtn.addActionListener(new ActionListener(){
                @Override
                public void actionPerformed(ActionEvent e){
                    try{
                        //.getText() method for TextFields and TextArea to returns the texts entered 
                        int id = Integer.parseInt(idRTF.getText());
                        String name = nameRTF.getText();
                        String phone = phoneRTF.getText();
                        String location = locationRTF.getText();
                        String email = emailRTF.getText();
                        String referralSource = referralSourceTF.getText();
                        String removalReason = removalReasonTA.getText();

                        //.getSelectedItem() method for ComboBox 
                        String dobYear = (String) dobYearComboBox.getSelectedItem();
                        String dobMonth = (String) dobMonthComboBox.getSelectedItem();
                        String dobDay = (String) dobDayComboBox.getSelectedItem();
                        String dob = dobYear + "-" + dobMonth + "-" + dobDay;

                        String memYear = (String) msYearComboBox.getSelectedItem();
                        String memMonth = (String) msMonthComboBox.getSelectedItem();
                        String memDay = (String) msDayComboBox.getSelectedItem();
                        String membershipStartDate = memYear + "-" + memMonth + "-" + memDay;

                        //retrieving plan and price 
                        String plan = (String) planComboBox.getSelectedItem();
                        String regularPlanPriceText = regularPlanPriceTF.getText();

                        //.isSelected() method for radio button
                        String gender = maleRRB.isSelected()?"Male":femaleRRB.isSelected()?"Female":othersRRB.isSelected()?"Other":"Not Selected";

                        // Validation for empty fields
                        if (idRTF.getText().isEmpty() || name.isEmpty() || location.isEmpty() || phone.isEmpty() || email.isEmpty() || 
                        gender.equals("Not Selected") || referralSource.isEmpty() || removalReason.isEmpty() || dobYear.equals("Not Selected") || 
                        dobMonth.equals("Not Selected")|| dobDay.equals("Not Selected")|| memYear.equals("Not Selected")|| memMonth.equals("Not Selected")
                        || memDay.equals("Not Selected")|| plan.isEmpty()|| regularPlanPriceTF.getText().isEmpty()) {
                            JOptionPane.showMessageDialog(guiFrame, "Please fill out all the fields.", "Missing Information", JOptionPane.WARNING_MESSAGE);
                            return;
                        }

                        //Check for duplicate member ID using for each loop
                        for (GymMember m : member) {
                            if (m.getId() == id) {
                                JOptionPane.showMessageDialog(guiFrame, "Member ID already registered!", "Duplicate ID", JOptionPane.ERROR_MESSAGE);
                                return;
                            }
                        }

                        //Creating new member and adding to the list
                        RegularMember newMember = new RegularMember(id, name, location, phone, email, gender, dob, membershipStartDate, referralSource);
                        member.add(newMember);

                        //Display success message
                        JOptionPane.showMessageDialog(guiFrame, "Members Added Successfully!", "Success Message", JOptionPane.INFORMATION_MESSAGE);

                    } 
                    catch(NumberFormatException ex){
                        JOptionPane.showMessageDialog(guiFrame, "Please enter integer value for member Id", "Invalid Input", JOptionPane.WARNING_MESSAGE);   
                    }
                }
            });

        //Adding action listener to displayRegBtn of regular panel
        displayRegBtn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    //Checking if fields are empty
                    if (idRTF.getText().isEmpty() || nameRTF.getText().isEmpty() || phoneRTF.getText().isEmpty() ||
                    emailRTF.getText().isEmpty() || locationRTF.getText().isEmpty()) {
                        JOptionPane.showMessageDialog(guiFrame, "Please fill all required fields!", "Input Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    if (!maleRRB.isSelected() && !femaleRRB.isSelected()) {
                        JOptionPane.showMessageDialog(guiFrame, "Please select gender!", "Input Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    //Getting values from input fields
                    String id = idRTF.getText();
                    String name = nameRTF.getText();
                    String phone = phoneRTF.getText();
                    String email = emailRTF.getText();
                    String location = locationRTF.getText();
                    String gender = maleRRB.isSelected() ? "Male" : "Female";
                    String dob = dobYearComboBox.getSelectedItem() + "-" + dobMonthComboBox.getSelectedItem() + "-" + dobDayComboBox.getSelectedItem();
                    String startDate = msYearComboBox.getSelectedItem() + "-" + msMonthComboBox.getSelectedItem() + "-" +msDayComboBox.getSelectedItem();
                    String referral = referralSourceTF.getText();
                    String plan = planComboBox.getSelectedItem().toString();
                    String price = regularPlanPriceTF.getText();

                    //Creating new frame to show info
                    JFrame displayFrame = new JFrame("Regular Member Details");
                    displayFrame.setSize(400, 500);
                    displayFrame.setLayout(null);

                    JTextArea infoArea = new JTextArea();
                    infoArea.setBounds(20, 20, 340, 400);
                    infoArea.setEditable(false);
                    infoArea.setText("Regular Member Details:\n\n"
                        + "ID: " + id + "\n"
                        + "Name: " + name + "\n"
                        + "Gender: " + gender + "\n"
                        + "Phone: " + phone + "\n"
                        + "Email: " + email + "\n"
                        + "Location: " + location + "\n"
                        + "DOB: " + dob + "\n"
                        + "Membership Start Date: " + startDate + "\n"
                        + "Referral: " + referral + "\n"
                        + "Plan: " + plan + "\n"
                        + "Plan Price: " + price);

                    displayFrame.add(infoArea);
                    displayFrame.setVisible(true);
                }
            });

        //adding action listener to clear button for regular panel
        clearRegBtn.addActionListener(new ActionListener(){
                @Override
                public void actionPerformed(ActionEvent e){
                    idRTF.setText(""); 
                    nameRTF.setText(""); 
                    phoneRTF.setText(""); 
                    locationRTF.setText(""); 
                    emailRTF.setText("");
                    genderGroupR.clearSelection(); 
                    referralSourceTF.setText(""); 
                    removalReasonTA.setText("");
                    // Show a confirmation message (optional)
                    JOptionPane.showMessageDialog(guiFrame, "Fields have been cleared for Regular Member.", "Clear", JOptionPane.INFORMATION_MESSAGE);
                }
            });

        //adding action listener to activate membership of PREMIUM
        activateMembershipBtnP.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e){
                    if (idPTF.getText().isEmpty()) {
                        JOptionPane.showMessageDialog(guiFrame, "Please enter a Member ID.", "Error", JOptionPane.ERROR_MESSAGE);
                        return; // Exit the method if the ID is empty
                    }
                    //Getting the member Id entered by user
                    try{
                        int enterId = Integer.parseInt(idPTF.getText());

                        GymMember searchMember = null;// 

                        for(GymMember  am : member){

                            if(am.getId() == enterId){

                                searchMember = am; //Storing the foundmember
                                break;
                            }
                        }
                        if(searchMember != null){
                            searchMember.activateMembership();//calling the method to activate membership
                            JOptionPane.showMessageDialog(guiFrame, "Membership Activated","Found Message",JOptionPane.INFORMATION_MESSAGE);
                        }
                        else{
                            JOptionPane.showMessageDialog(guiFrame, "Member Id Not Found","Not Found",JOptionPane.ERROR_MESSAGE); 
                        }
                    } catch(NumberFormatException ex){
                        JOptionPane.showMessageDialog(guiFrame, "Invalid Id format","Error",JOptionPane.ERROR_MESSAGE);
                    }

                } 
            });

        //adding action listener to deactivate membership of PREMIUM
        deactivateMembershipBtnP.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e){
                    if (idPTF.getText().isEmpty()) {
                        JOptionPane.showMessageDialog(guiFrame, "Please enter a Member ID.", "Error", JOptionPane.ERROR_MESSAGE);
                        return; // Exit the method if the ID is empty
                    } 
                    //Getting the member Id entered by user
                    try{
                        int enterId = Integer.parseInt(idPTF.getText());
                        //Creating a variable to store deactivated member
                        GymMember deaMember = null;
                        for(GymMember  dm : member){
                            if(dm.getId() == enterId){
                                deaMember = dm; //Storing the foundmember
                                break;
                            }
                        }
                        if(deaMember != null){
                            deaMember.deactivateMembership();//calling the method to deactivate membership
                            JOptionPane.showMessageDialog(guiFrame, "Membership deactivated","Deactivated Message",JOptionPane.INFORMATION_MESSAGE);
                        }
                        else{
                            JOptionPane.showMessageDialog(guiFrame, "This member's membership is already deactivated.", "Already Deactivated",
                                JOptionPane.WARNING_MESSAGE); 
                        }
                    }catch(NumberFormatException ex){
                        JOptionPane.showMessageDialog(guiFrame, "Invalid Id format","Error",JOptionPane.ERROR_MESSAGE);
                    }
                }          
            });

        //adding action listener to mark attendance of PREMIUM
        markAttendanceBtnP.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if (idPTF.getText().isEmpty()) {
                        JOptionPane.showMessageDialog(guiFrame, "Please enter a Member ID.", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    try {
                        int markedId = Integer.parseInt(idPTF.getText());
                        GymMember markedMember = null;
                        // Finding member with matching ID
                        for (GymMember mm : member) {
                            if (mm.getId() == markedId) {
                                markedMember = mm;
                                break;
                            }
                        }
                        if (markedMember != null) {
                            if (markedMember.getActiveStatus()) {
                                int previousAttendance = markedMember.getAttendance(); // Before marking
                                markedMember.markAttendance();                         // Increase attendance
                                int currentAttendance = markedMember.getAttendance();  // After marking
                                JOptionPane.showMessageDialog(guiFrame,"Attendance marked successfully for Member ID: " + markedId + "\n" +
                                    "Previous Attendance:" + previousAttendance + "\n" +"Current Attendance: " + currentAttendance,"Attendance Marked", 
                                    JOptionPane.INFORMATION_MESSAGE);
                            } 
                            else {
                                JOptionPane.showMessageDialog(guiFrame,"Cannot mark attendance. Membership is inactive.","Inactive Member",
                                    JOptionPane.ERROR_MESSAGE);
                            }
                        }
                        else {
                            JOptionPane.showMessageDialog(guiFrame,"Member with ID " + markedId + " does not exist.","Member Not Found",
                                JOptionPane.ERROR_MESSAGE);
                        }
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(guiFrame,"Invalid ID format. Please enter a valid number.","Error", 
                            JOptionPane.ERROR_MESSAGE);
                    }
                }
            });

        //adding action listener to revert premium member
        revertPremiumMemberBtn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if (idPTF.getText().isEmpty()) {
                        JOptionPane.showMessageDialog(guiFrame, "Please enter a member ID to revert", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    try {
                        int revertPId = Integer.parseInt(idPTF.getText());
                        for (GymMember pm : member) {
                            if (pm.getId() == revertPId) {
                                if (pm instanceof PremiumMember) {
                                    // Calling revertPremiumMember() 
                                    ((PremiumMember) pm).revertPremiumMember();
                                    JOptionPane.showMessageDialog(guiFrame, "Premium member reverted successfully", "Success Message", JOptionPane.INFORMATION_MESSAGE);
                                } else {
                                    JOptionPane.showMessageDialog(guiFrame, "This member is not a PremiumMember", "Error", JOptionPane.ERROR_MESSAGE);
                                }
                                return;
                            }
                        }
                        JOptionPane.showMessageDialog(guiFrame, "No member found with the entered ID", "Error", JOptionPane.ERROR_MESSAGE);
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(guiFrame, "Invalid ID format. Please enter a valid integer", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            });

        //adding action listener to full payment checkbox of premium panel
        fullPaymentCB.addActionListener(new ActionListener(){
                @Override
                public void actionPerformed(ActionEvent e){
                    boolean isFullPayment = fullPaymentCB.isSelected();
                    if(isFullPayment){
                        discountAmountTF.setText("5000");
                    }
                    else{
                        discountAmountTF.setText("0");
                    }
                }
            });

        //adding action listener for submitPremiumBtn of PREMIUM panel
        submitPremiumBtn.addActionListener(new ActionListener(){
                @Override
                public void actionPerformed(ActionEvent e){
                    try{
                        //.getText() method for TextFields and TextArea to returns the texts entered 
                        int id = Integer.parseInt(idPTF.getText());
                        String name = namePTF.getText();
                        String phone = phonePTF.getText();
                        String location = locationPTF.getText();
                        String email = emailPTF.getText();
                        String paidAmount = paidAmountTF.getText();
                        String personalTrainer = trainersNameTF.getText();

                        //.getSelectedItem() method for ComboBox 
                        String dobYear = (String) yearCB.getSelectedItem();
                        String dobMonth = (String) monthCB.getSelectedItem();
                        String dobDay = (String) dayCB.getSelectedItem();
                        String dob = dobYear + "-" + dobMonth + "-" + dobDay;

                        String memYear = (String) msYearCB.getSelectedItem();
                        String memMonth = (String) msMonthCB.getSelectedItem();
                        String memDay = (String) msDayCB.getSelectedItem();
                        String membershipStartDate = memYear + "-" + memMonth + "-" + memDay;

                        String premiumPlanCharge = premiumPlanChargeTF.getText();
                        boolean isFullPaymentDone = fullPaymentCB.isSelected();
                        String discountAmount = discountAmountTF.getText();

                        //.isSelected() method for radio button
                        String gender = malePRB.isSelected()?"Male":femalePRB.isSelected()?"Female":othersPRB.isSelected()?"Other":"Not Selected";

                        // Validation for empty fields
                        if (idPTF.getText().isEmpty() || name.isEmpty() || location.isEmpty() || phone.isEmpty() || email.isEmpty() || 
                        gender.equals("Not Selected") || dobYear.equals("Not Selected") || dobMonth.equals("Not Selected")|| dobDay.equals("Not Selected")|| memYear.equals("Not Selected")|| memMonth.equals("Not Selected")
                        || memDay.equals("Not Selected")|| premiumPlanCharge.isEmpty()||discountAmount.isEmpty()||personalTrainer.isEmpty()){
                            JOptionPane.showMessageDialog(guiFrame, "Please fill out all the fields.", "Missing Information", JOptionPane.WARNING_MESSAGE);
                            return;
                        }

                        //Check for duplicate member ID using for each loop
                        for (GymMember m : member) {
                            if (m.getId() == id) {
                                JOptionPane.showMessageDialog(guiFrame, "Member ID already registered!", "Duplicate ID", JOptionPane.ERROR_MESSAGE);
                                return;
                            }
                        }

                        PremiumMember newMember = new PremiumMember(id, name, location, phone, email, gender, dob, membershipStartDate, personalTrainer);
                        member.add(newMember);

                        //Display success message
                        JOptionPane.showMessageDialog(guiFrame, "Members Added Successfully!", "Success Message", JOptionPane.INFORMATION_MESSAGE);

                    } 
                    catch(NumberFormatException ex){
                        JOptionPane.showMessageDialog(guiFrame, "Please enter integer value for member Id", "Invalid Input", JOptionPane.WARNING_MESSAGE); 
                    }
                }
            });

        //adding action listener to displayPreBtn of premium panel
        displayPreBtn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    //Checking if fields are empty
                    if (idPTF.getText().isEmpty() || namePTF.getText().isEmpty() || phonePTF.getText().isEmpty() ||
                    emailPTF.getText().isEmpty() || locationPTF.getText().isEmpty()) {

                        JOptionPane.showMessageDialog(guiFrame, "Please fill all required fields!", "Input Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    if (!malePRB.isSelected() && !femalePRB.isSelected()) {
                        JOptionPane.showMessageDialog(guiFrame, "Please select gender!", "Input Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    //Getting values from input fields
                    String id = idPTF.getText();
                    String name = namePTF.getText();
                    String phone = phonePTF.getText();
                    String email = emailPTF.getText();
                    String location = locationPTF.getText();
                    String gender = malePRB.isSelected() ? "Male" : "Female";
                    String dob = yearCB.getSelectedItem() + "-" + monthCB.getSelectedItem() + "-" + dayCB.getSelectedItem();
                    String startDate = msYearCB.getSelectedItem() + "-" + msMonthCB.getSelectedItem() + "-" + msDayCB.getSelectedItem();

                    String premiumCharge = premiumPlanChargeTF.getText(); 
                    String personalTrainer = trainersNameTF.getText(); 
                    String paidAmount = paidAmountTF.getText(); 
                    String discountAmount = discountAmountTF.getText(); 

                    //Creating new frame to show info
                    JFrame displayPreFrame = new JFrame("Premium Member Details");
                    displayPreFrame.setSize(400, 500);
                    displayPreFrame.setLayout(null);

                    JTextArea infoArea = new JTextArea();
                    infoArea.setBounds(20, 20, 340, 400);
                    infoArea.setEditable(false);
                    infoArea.setText("Premium Member Details:\n\n"
                        + "ID: " + id + "\n"
                        + "Name: " + name + "\n"
                        + "Gender: " + gender + "\n"
                        + "Phone: " + phone + "\n"
                        + "Email: " + email + "\n"
                        + "Location: " + location + "\n"
                        + "DOB: " + dob + "\n"
                        + "Membership Start Date: " + startDate + "\n"
                        + "Premium Charge: " + premiumCharge + "\n"
                        + "Personal Trainer: " + personalTrainer + "\n"
                        + "Paid Amount: " + paidAmount + "\n"
                        + "Discount Amount: " + discountAmount);

                    displayPreFrame.add(infoArea);
                    displayPreFrame.setVisible(true);
                }
            });

        //clear button for premium panel
        clearPreBtn.addActionListener(new ActionListener(){
                @Override
                public void actionPerformed(ActionEvent e){
                    idPTF.setText(""); 
                    namePTF.setText(""); 
                    phonePTF.setText(""); 
                    locationPTF.setText("");
                    emailPTF.setText("");
                    genderGroupP.clearSelection(); 
                    trainersNameTF.setText("");
                    paidAmountTF.setText("");
                    // Show a confirmation message (optional)
                    JOptionPane.showMessageDialog(guiFrame, "Fields have been cleared for Premium Member.", "Clear", JOptionPane.INFORMATION_MESSAGE);
                }
            });

        //Making the frame visible
        guiFrame.setVisible(true);
    }

    public static void main(String[] args){
        new GymGUI();
    }
}