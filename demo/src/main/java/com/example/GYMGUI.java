package com.example;
import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTextArea;
import javax.swing.JComboBox;
import javax.swing.JRadioButton;
import javax.swing.ButtonGroup;
import java.awt.Font;
import java.awt.Color;
import javax.swing.JPanel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JOptionPane;
import javax.swing.JTabbedPane;
import java.util.ArrayList;
import java.io.File;
import java.io.FileWriter;

public class GYMGUI implements ActionListener
{
    JFrame frame;
    private JComboBox<Integer> p_d, p_y, MSDP_d, MSDP_y, r_d, r_y, MSD_d, MSD_y;
    private JComboBox<String> p_mm, panelplan, MSDP_mm, r_mm, MSD_mm;
    private JRadioButton regularmale,regularfemale;
    private JRadioButton premiummale,premiumfemale;
    private JPanel panelregular,panelpremium;
    private JButton panelBtread,panelBtup,panelBtavtive, panelBtsave, panelBtrevert,panelBtdisplay,panelBtclear, panelBtmark,
    panelBtregular,panelBtdeactive,panelBtpremium;
    private JButton panelBtreadP,panelBtavtiveP, panelBtsaveP,panelBtclearP, panelBtmarkP,panelBtregularP,panelBtdeactiveP;

    private JLabel panelLabelname,panelLabeldob,panelLabelgender,panelLabelid,panelLabelemail,panelLabelphnum,panelLabellocation,panelLabelremove,
    panelLabelstartdate,panelLabelsource,panelLabelplan,panelLabelprice;
    private JTextField regularTextFieldname,regularTextFieldid,regularTextFieldemail,regularTextFieldphnum,regularTextFieldlocation,regularTextFieldremove,
    regularTextFieldsource,regularTextFieldprice;
    private JTextField premiumTextFieldname,premiumTextFieldid,premiumTextFieldemail,premiumTextFieldphnum,premiumTextFieldlocation,premiumTextFieldremove,
    premiumTextFieldstart,premiumTextFieldsource,premiumTextFieldprice;
    private JTextArea premiumtextarearesult,regulartextarearesult;
    private JTabbedPane pane;

    File f = new File("RegularMember_data.txt");

    File m = new File("PremiumMember_data.txt");

    ArrayList<GymMember> members = new ArrayList<GymMember>();

    public GYMGUI()
    {

        frame = new JFrame("Gym Registration Pane");

        pane = new JTabbedPane();
        pane.setBounds(0,0,1000,660);

        // Create a JPanel and set its layout to null
        panelregular = new JPanel();
        panelregular.setLayout(null);
        panelregular.setBackground(new Color(255, 253, 210));// ets back ground color to light gray color

        // Add components to JPanel name
        panelLabelname = new JLabel("Name:");
        panelLabelname.setBounds(10,20,100,30);
        regularTextFieldname = new JTextField();
        regularTextFieldname.setBounds(120,20,250,30);

        //adding radio buttoon
        regularmale = new JRadioButton("Male");//creating a radio button which has 2 choices of male and female
        regularmale.setBounds(120, 110, 120, 30);
        regularmale.setFont(new Font("Bahnschrift",Font.BOLD,15));
        regularfemale = new JRadioButton("Female");
        ButtonGroup panelgroup = new ButtonGroup();//used to make sure that we are unable to select more than one radio button
        regularfemale.setBounds(250, 110, 120, 30);
        regularfemale.setFont(new Font("Bahnschrift",Font.BOLD,15));
        panelgroup.add(regularmale);//adding the buttons to a group 
        panelgroup.add(regularfemale);

        //Adding combo box to panel
        Integer[] day = {1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20,21,22,23,24,25,26,27,28,29,30,31}; //creating a arraylist that stores integers
        String [] month = {"jan","Feb","Mar","Apr","May","June","July","Aug","Sept","Oct","Nov","Dec"};//creating a arraylist that stores Strings
        Integer[] year = {2010,2011,2012,2013,2014,2015,2016};//creating a arraylist that stores Integer
        r_d = new JComboBox<Integer>(day);
        r_d.setBounds(120, 60, 50, 30);
        r_mm = new JComboBox<String>(month);//creating a dedicated ComboBox for each date ie day month and year
        r_mm.setBounds(180, 60, 70, 30);
        r_y = new JComboBox<Integer>(year);
        r_y.setBounds(260, 60,110, 30);

        // Add components to JPanel Dob
        panelLabeldob = new JLabel("Date of Birth:");
        panelLabeldob.setBounds(10,60,100,30);

        // Add components to JPanel Gender
        panelLabelgender = new JLabel("Gender:");
        panelLabelgender.setBounds(10,110,50,30);

        // Add components to JPanel id 
        panelLabelid = new JLabel("ID:");
        panelLabelid.setBounds(10,160,50,30);
        regularTextFieldid = new JTextField();
        regularTextFieldid.setBounds(120,160,250,30);

        // Add components to JPanel email
        panelLabelemail = new JLabel("Email:");
        panelLabelemail.setBounds(10,210,50,30);
        regularTextFieldemail = new JTextField();
        regularTextFieldemail.setBounds(120,210,250,30);

        // Add components to JPanel phone number
        panelLabelphnum = new JLabel("Phone Number:");
        panelLabelphnum.setBounds(10,260,100,30);
        regularTextFieldphnum = new JTextField();
        regularTextFieldphnum.setBounds(120,260,250,30);

        // Add components to JPanel location
        panelLabellocation = new JLabel("Location:");
        panelLabellocation.setBounds(400,20,100,30);
        regularTextFieldlocation = new JTextField();
        regularTextFieldlocation.setBounds(550,20,200,30);

        // Add components to JPanel removal reason
        panelLabelremove = new JLabel("Removal Reason:");
        panelLabelremove.setBounds(400,60,100,30);
        regularTextFieldremove = new JTextField();
        regularTextFieldremove.setBounds(550,60,200,30);

        //Add components to JPanel price
        panelLabelprice = new JLabel("price");
        panelLabelprice.setBounds(400,250,100,30);
        regularTextFieldprice = new JTextField("6500");
        regularTextFieldprice.setBounds(550,250,200,30);
        regularTextFieldprice.setEditable(false);

        // Add components to JPanel Membership start date
        panelLabelstartdate = new JLabel("Membership Start Date:");
        panelLabelstartdate.setBounds(400,110,150,30);
        MSD_d = new JComboBox<Integer>(day);
        MSD_d.setBounds(550,100, 50, 30);
        MSD_mm = new JComboBox<String>(month);//creating a dedicated ComboBox for each date ie day month and year
        MSD_mm.setBounds(600, 100, 70, 30);
        MSD_y = new JComboBox<Integer>(year);
        MSD_y.setBounds(670, 100,70, 30);

        // Add components to JPanel referal source
        panelLabelsource = new JLabel("Referral Source:");
        panelLabelsource.setBounds(400,160,100,30);
        regularTextFieldsource = new JTextField();
        regularTextFieldsource.setBounds(550,160,200,30);

        // Add components to JPanel plane
        panelLabelplan= new JLabel("plan:");
        panelLabelplan.setBounds(400,210,100,30);

        //combobox for plane
        String[] plan = {"Basic","Standard","Delux"}; //creating a arraylist that stores the plan
        panelplan = new JComboBox<String>(plan);
        panelplan.setBounds(550,210,200, 30);
        panelplan.setEditable(false);

        //Adding read button to the panel
        panelBtread = new JButton("Read From File");
        panelBtread.setBounds(780,20,200,30); // Set bounds of button
        panelBtread.setBackground(new Color(196, 164, 132));//seting color in the button
        panelBtread.setForeground(new Color(255,255,255));

        //Adding upgrade button to the panel
        panelBtup = new JButton("Upgrade plan");
        panelBtup.setBounds(780,60,200,30); // Set bounds of button
        panelBtup.setBackground(new Color(16, 185,29));//seting color in the button
        panelBtup.setForeground(new Color(255,255,255));

        //Adding activate button to the panel
        panelBtavtive = new JButton("Active Membership");
        panelBtavtive.setBounds(780,100,200,30); // Set bounds of button
        panelBtavtive.setBackground(new Color(203, 195, 227));//seting color in the button
        panelBtavtive.setForeground(new Color(255,255,255));

        //Adding deactivate button to the panel
        panelBtdeactive = new JButton("Deactive Membership");
        panelBtdeactive.setBounds(780,140,200,30); // Set bounds for the panel
        panelBtdeactive.setBackground(new Color(239,68, 68));//seting color in the button
        panelBtdeactive.setForeground(new Color(255,255,255));

        panelBtsave = new JButton("Save to File");
        panelBtsave.setBounds(780,180,200,30); // Set bounds of button
        panelBtsave.setBackground(new Color(255, 197, 203));//seting color in the button
        panelBtsave.setForeground(new Color(255,255,255));

        //Adding mark attendane button to the panel
        panelBtmark = new JButton("Mark Attendance");
        panelBtmark.setBounds(780, 220, 200, 30); // Set bounds of button
        panelBtmark.setBackground(new Color(255, 213, 128));//seting color in the button
        panelBtmark.setForeground(new Color(255,255,255));

        //Adding add regular button to the panel
        panelBtregular = new JButton("Add to Regular");
        panelBtregular.setBounds(780, 260, 200, 30); // Set bounds of button
        panelBtregular.setBackground(new Color(255, 213, 128));//seting color in the button
        panelBtregular.setForeground(new Color(255,255,255));

        //Adding display button to the panel
        panelBtdisplay = new JButton("Display");
        panelBtdisplay.setBounds(0,300,200,30); // Set bounds of button
        panelBtdisplay.setBackground(new Color( 255, 191, 52));//seting color in the button
        panelBtdisplay.setForeground(new Color(255,255,255));

        //Adding clear button to the panel
        panelBtclear = new JButton("Clear");
        panelBtclear.setBounds(550,300,200,30); // Set bounds of button
        panelBtclear.setBackground(new Color(255, 71, 76));//seting color in the button
        panelBtclear.setForeground(new Color(255,255,255));

        //for the result
        regulartextarearesult = new JTextArea();
        regulartextarearesult.setBounds(100,400,800,200);

        //Adding combobox to panel
        panelregular.add(r_d);
        panelregular.add(r_mm);
        panelregular.add(r_y);
        panelregular.add(panelplan);
        panelregular.add(MSD_d);
        panelregular.add(MSD_mm);
        panelregular.add(MSD_y);

        //Adding label to panel
        panelregular.add(panelLabelname);
        panelregular.add(panelLabeldob);
        panelregular.add(panelLabelgender);
        panelregular.add(panelLabelid);
        panelregular.add(panelLabelemail);
        panelregular.add(panelLabelphnum);
        panelregular.add(panelLabellocation);
        panelregular.add(panelLabelremove);
        panelregular.add(panelLabelstartdate);
        panelregular.add(panelLabelsource);
        panelregular.add(panelLabelplan);
        panelregular.add(panelLabelprice);

        //Adding rabio button to panel
        panelregular.add(regularmale);
        panelregular.add(regularfemale);

        //Adding textfield to panel 
        panelregular.add( regularTextFieldname);
        panelregular.add( regularTextFieldid);
        panelregular.add( regularTextFieldemail);
        panelregular.add( regularTextFieldphnum);
        panelregular.add( regularTextFieldlocation);
        panelregular.add( regularTextFieldremove);
        panelregular.add( regularTextFieldsource);
        panelregular.add(regularTextFieldprice);

        //Adding button to panel 
        panelregular.add(panelBtread);
        panelregular.add(panelBtup);
        panelregular.add(panelBtavtive);
        panelregular.add(panelBtsave);
        panelregular.add(panelBtdisplay);
        panelregular.add(panelBtclear);
        panelregular.add(panelBtmark);
        panelregular.add(panelBtdeactive);
        panelregular.add(panelBtregular);

        // Adding action listeners
        panelBtread.addActionListener(this);
        panelBtup.addActionListener(this);
        panelBtavtive.addActionListener(this);
        panelBtsave.addActionListener(this);
        panelBtdisplay.addActionListener(this);
        panelBtclear.addActionListener(this);
        panelBtmark.addActionListener(this);
        panelBtregular.addActionListener(this);
        panelBtdeactive.addActionListener(this);

        //adding to the panel
        panelregular.add(regulartextarearesult);

        // Create a JPanel and set its layout to null
        panelpremium = new JPanel();
        panelpremium.setLayout(null);
        panelpremium .setBackground(new Color(255, 253, 210));//seting color in the button 

        // Add components to JPanel name
        panelLabelname = new JLabel("Name:");
        panelLabelname.setBounds(10,20,100,30);
        premiumTextFieldname = new JTextField();
        premiumTextFieldname.setBounds(120,20,250,30);

        //adding radio buttoon
        premiummale = new JRadioButton("Male");//creating a radio button which has 2 choices of male and female
        premiummale.setBounds(120, 110, 120, 30);
        premiummale.setFont(new Font("Bahnschrift",Font.BOLD,15));
        premiumfemale = new JRadioButton("Female");
        panelgroup = new ButtonGroup();//used to make sure that we are unable to select more than one radio button
        premiumfemale.setBounds(250, 110, 120, 30);
        premiumfemale.setFont(new Font("Bahnschrift",Font.BOLD,15));
        panelgroup.add(premiummale);//adding the buttons to a group 
        panelgroup.add(premiumfemale);

        //Adding combo box to panel
        p_d = new JComboBox<Integer>(day);
        p_d.setBounds(120, 60, 50, 30);
        p_mm = new JComboBox<String>(month);//creating a dedicated ComboBox for each date ie day month and year
        p_mm.setBounds(180, 60, 70, 30);
        p_y = new JComboBox<Integer>(year);
        p_y.setBounds(260, 60,110, 30);

        // Add components to JPanel Dob
        panelLabeldob = new JLabel("Date of Birth:");
        panelLabeldob.setBounds(10,60,100,30);

        // Add components to JPanel Gender
        panelLabelgender = new JLabel("Gender:");
        panelLabelgender.setBounds(10,110,50,30);

        // Add components to JPanel id 
        panelLabelid = new JLabel("ID:");
        panelLabelid.setBounds(10,160,50,30);
        premiumTextFieldid = new JTextField();
        premiumTextFieldid.setBounds(120,160,250,30);

        // Add components to JPanel email
        panelLabelemail = new JLabel("Email:");
        panelLabelemail.setBounds(10,210,50,30);
        premiumTextFieldemail = new JTextField();
        premiumTextFieldemail.setBounds(120,210,250,30);

        // Add components to JPanel phone number
        panelLabelphnum = new JLabel("Phone Number:");
        panelLabelphnum.setBounds(400,200,100,30);
        premiumTextFieldphnum = new JTextField();
        premiumTextFieldphnum.setBounds(550,200,200,30);

        // Add components to JPanel locatio
        panelLabellocation = new JLabel("Location:");
        panelLabellocation.setBounds(400,20,100,30);
        premiumTextFieldlocation = new JTextField();
        premiumTextFieldlocation.setBounds(550,20,200,30);

        // Add components to JPanel removal reason
        panelLabelremove = new JLabel("Removal Reason:");
        panelLabelremove.setBounds(400,60,100,30);
        premiumTextFieldremove = new JTextField();
        premiumTextFieldremove.setBounds(550,60,200,30);


        //Adding combo box to JPanel Membership start date
        MSDP_d = new JComboBox<Integer>(day);
        MSDP_d.setBounds(550,100, 50, 30);
        MSDP_mm = new JComboBox<String>(month);//creating a dedicated ComboBox for each date ie day month and year
        MSDP_mm.setBounds(600, 100, 70, 30);
        MSDP_y = new JComboBox<Integer>(year);
        MSDP_y.setBounds(670, 100,70, 30);

        // Add components to JPanel referal source
        panelLabelsource = new JLabel("Referral Source:");
        panelLabelsource.setBounds(400,160,100,30);
        premiumTextFieldsource = new JTextField();
        premiumTextFieldsource.setBounds(550,160,200,30);

        //combobox for plane
        panelplan = new JComboBox<String>(plan);
        panelplan.setBounds(550,210,200, 30);

        //Adding read button to the panel
        panelBtreadP = new JButton("Read From File");
        panelBtreadP.setBounds(780,20,200,30); // Set bounds of button
        panelBtreadP.setBackground(new Color(196, 164, 132));//seting color in the button
        panelBtreadP.setForeground(new Color(255,255,255));

        //Adding activate button to the panel
        panelBtavtiveP = new JButton("Active Membership");
        panelBtavtiveP.setBounds(780,100,200,30); // Set bounds of button
        panelBtavtiveP.setBackground(new Color(203, 195, 227));//seting color in the button
        panelBtavtiveP.setForeground(new Color(255,255,255));

        //Adding deactivate button to the panel
        panelBtdeactiveP = new JButton("Deactive Membership");
        panelBtdeactiveP.setBounds(780,140,200,30); // Set bounds for the panel
        panelBtdeactiveP.setBackground(new Color(239,68, 68));//seting color in the button
        panelBtdeactiveP.setForeground(new Color(255,255,255));

        panelBtsaveP = new JButton("Save to File");
        panelBtsaveP.setBounds(780,180,200,30); // Set bounds of button
        panelBtsaveP.setBackground(new Color(255, 197, 203));//seting color in the button
        panelBtsaveP.setForeground(new Color(255,255,255));

        //Adding mark attendane button to the panel
        panelBtmarkP = new JButton("Mark Attendance");
        panelBtmarkP.setBounds(780, 220, 200, 30); // Set bounds of button
        panelBtmarkP.setBackground(new Color(255, 213, 128));//seting color in the button
        panelBtmarkP.setForeground(new Color(255,255,255));

        //Adding add regular button to the panel
        panelBtregularP = new JButton("Add to Regular");
        panelBtregularP.setBounds(780, 260, 200, 30); // Set bounds of button
        panelBtregularP.setBackground(new Color(255, 213, 128));//seting color in the button
        panelBtregularP.setForeground(new Color(255,255,255));

        //Adding clear button to the panel
        panelBtclearP = new JButton("Clear");
        panelBtclearP.setBounds(550,300,200,30); // Set bounds of button
        panelBtclearP.setBackground(new Color(255, 71, 76));//seting color in the button
        panelBtclearP.setForeground(new Color(255,255,255));

        //adding add to premium
        panelBtpremium = new JButton("Add to Premium");
        panelBtpremium.setBounds(780, 260, 200, 30);
        panelBtpremium.setBackground(new Color(255, 213, 128));
        panelBtpremium.setForeground(new Color(255,255,255));

        //for the result
        premiumtextarearesult = new JTextArea();
        premiumtextarearesult.setBounds(100,400,800,200);
        premiumtextarearesult.setBackground(new Color(218,165,32));

        //Adding combobox to panel
        panelpremium.add(p_d);
        panelpremium.add(p_mm);
        panelpremium.add(p_y);
        panelpremium.add(MSDP_d);
        panelpremium.add(MSDP_mm);
        panelpremium.add(MSDP_y);

        //Adding label to panel
        panelpremium.add(panelLabelname);
        panelpremium.add(panelLabeldob);
        panelpremium.add(panelLabelgender);
        panelpremium.add(panelLabelid);
        panelpremium.add(panelLabelemail);
        panelpremium.add(panelLabelphnum);
        panelpremium.add(panelLabellocation);
        panelpremium.add(panelLabelremove);
        panelpremium.add(panelLabelstartdate);
        panelpremium.add(panelLabelsource);

        //Adding rabio button to panel
        panelpremium.add(premiummale);
        panelpremium.add(premiumfemale);
        //Adding textfield to panel 
        panelpremium.add(premiumTextFieldname);
        panelpremium.add(premiumTextFieldid);
        panelpremium.add(premiumTextFieldemail);
        panelpremium.add(premiumTextFieldphnum);
        panelpremium.add(premiumTextFieldlocation);
        panelpremium.add(premiumTextFieldremove);
        panelpremium.add(premiumTextFieldsource);
        panelpremium.add(premiumtextarearesult);
        //Adding button to panel 
        panelpremium.add(panelBtreadP);
        panelpremium.add(panelBtavtiveP);
        panelpremium.add(panelBtsaveP);
        panelpremium.add(panelBtclearP);
        panelpremium.add(panelBtmarkP);
        panelpremium.add(panelBtdeactiveP);
        panelpremium.add(panelBtpremium);
        //adding to the panel

        panelpremium.add(premiumtextarearesult);

        // Adding action listeners
        panelBtreadP.addActionListener(this);
        panelBtavtiveP.addActionListener(this);
        panelBtsaveP.addActionListener(this);
        panelBtclearP.addActionListener(this);
        panelBtmarkP.addActionListener(this);
        panelBtpremium.addActionListener(this);
        panelBtdeactiveP.addActionListener(this);

        //boxes to pane
        pane.add("Regular",panelregular);
        pane.add("Premium",panelpremium);
        frame.add(pane);
        frame.setLayout(null);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1017,700);
    }

    @Override
    public void actionPerformed(ActionEvent ee)
    {
        RegularMember regular;
        PremiumMember premium;

        String premiumname =  premiumTextFieldname.getText();
        String premiumid = premiumTextFieldid.getText();
        String premiumemail = premiumTextFieldemail.getText();
        String premiumphnum = premiumTextFieldphnum.getText();
        String premiumlocation = premiumTextFieldlocation.getText();
        String premiumsource = premiumTextFieldsource.getText();
        String premiumstart = MSDP_d.getSelectedItem() + " " + MSDP_mm.getSelectedItem() + ", " + MSDP_y.getSelectedItem();
        
        // setting for regular 
        String regulardate =  r_d.getSelectedItem() + " " + r_mm.getSelectedItem() + ", " + r_y.getSelectedItem();
        String regulargender=regularmale.isSelected() ? "Male" : regularfemale.isSelected() ? "Female" : "Not selected";
        String IDRegular_num  = regularTextFieldid.getText();
        String regularname = regularTextFieldname.getText();
        String regularlocation = regularTextFieldlocation.getText();
        // removed unused local variable regularremove (value accessed directly from regularTextFieldremove where needed)
        String regularemail = regularTextFieldemail.getText();
        String regularstart = MSD_d.getSelectedItem() + " " + MSD_mm.getSelectedItem() + ", " + MSD_y.getSelectedItem();
        String regularsource = regularTextFieldsource.getText();
        String phoneregular  = regularTextFieldphnum.getText();
        String regularprice = regularTextFieldprice .getText();
        if(ee.getSource()==panelBtclear)
        {
        regularTextFieldname.setText("");
            regularTextFieldid.setText("");
            regularTextFieldemail.setText("");
            regularTextFieldphnum.setText("");
            regularTextFieldlocation.setText("");
            regularTextFieldremove.setText("");
            regularTextFieldsource.setText("");
            regularTextFieldprice.setText("");
            regularmale.setSelected(false);
            regularfemale.setSelected(false);

            r_mm.setSelectedIndex(0);
            r_y.setSelectedIndex(0);

            regulartextarearesult.setText("");

        }
        else if(ee.getSource()==panelBtclearP)
        {
            premiumTextFieldname.setText("");
            premiumTextFieldid.setText("");
            premiumTextFieldemail.setText("");
            premiumTextFieldphnum.setText("");
            premiumTextFieldlocation.setText("");
            premiumTextFieldremove.setText("");
            premiumTextFieldstart.setText("");
            premiumTextFieldsource.setText("");
            premiumTextFieldprice.setText("");

            premiummale.setSelected(false);
            premiumfemale.setSelected(false);

            p_d.setSelectedIndex(0);
            p_mm.setSelectedIndex(0);
            p_y.setSelectedIndex(0);

            premiumtextarearesult.setText("");
        }

        if(ee.getSource()==panelBtregular)
        {
            try{

                int idregular = Integer.parseInt(regularTextFieldid.getText());
                if(idregular <= 0)
                {
                    JOptionPane.showMessageDialog(frame,"ID is in a Negative number which is impossible!","Try Again",JOptionPane.ERROR_MESSAGE );
                    return;
                }
                if (phoneregular.isEmpty() || phoneregular.length() > 10 || phoneregular.length() < 0) 
                {
                    JOptionPane.showMessageDialog(frame, "Invalid phone number length", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if(members.isEmpty())
                {
                    //if it is empty we can simply just add the object onto the arraylist
                    regular = new RegularMember(idregular, regularname, regularlocation, phoneregular, regularemail, regulargender, regulardate, regularstart, regularsource);
                    members.add(regular);
                    JOptionPane.showMessageDialog(frame,"Member has been Added!!!","Success",JOptionPane.INFORMATION_MESSAGE );
                }

                else{
                    //if its not empty we must check whether there is a duplicate id
                    for (GymMember gym:members)
                    {
                        if (gym.getId() == idregular)
                        {
                            JOptionPane.showMessageDialog(frame,"The Membership ID Already Exits, Please try another one","Error",JOptionPane.ERROR_MESSAGE );
                            return;
                        }
                        else
                        {
                            //this else suggests that there is no duplicate memberId thus it is safe to add the member
                            regular = new RegularMember(idregular, regularname, regularlocation, phoneregular, regularemail, regulargender, regulardate, regularstart, regularsource);
                            JOptionPane.showMessageDialog(frame,"Member has been Added!","Success",JOptionPane.INFORMATION_MESSAGE );
                            members.add(regular);
                            return;
                        }
                    }
                }
                regulartextarearesult.setText("ID: "+idregular +"\n"+"Name: "+regularname+"\n"+ "Location: "+regularlocation +"\n"+"Phone Number: "+ phoneregular +"\n"+ "Email: "+regularemail +"\n"+"Gender:"+ regulargender +"\n"+"DOB:"+ regulardate +"\n"+"Membership Start Date: "+ regularstart +"\n"+"Reference Source: "+ regularsource + "\n"+"plan: "+panelplan+"\n"+"Price"+regularprice);
            }catch(NumberFormatException except)
            {
                JOptionPane.showMessageDialog(frame,"Invalid Id or Phone Number is not right","Error",JOptionPane.ERROR_MESSAGE );  
            }
        }else if(ee.getSource()==panelBtpremium)
        {
            //an error was occuring as such keeping the entire code inside an try block
            try {
                String phonepremium  = premiumTextFieldphnum.getText();
                int IDPremium_num = Integer.parseInt(premiumid);
                if (IDPremium_num <= 0) 
                {
                    JOptionPane.showMessageDialog(frame, "Member ID is a negative number, which is impossible!", "Try Again", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (phonepremium.isEmpty() || phonepremium.length() > 8 || phonepremium.length() < 0) 
                {
                    JOptionPane.showMessageDialog(frame, "Invalid phone number length", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (IDPremium_num <= 10) 
                {
                    JOptionPane.showMessageDialog(frame, "phone Number is a negative number, which is impossible!", "Try Again", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (premiumname.isEmpty() || premiumphnum.isEmpty() )
                {
                    JOptionPane.showMessageDialog(frame, "Important fields are empty! (Check Name, Phone, Start Date)", "Failed", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                boolean duplicate = false;
                for (GymMember gym : members) {
                    if (gym.getId() == IDPremium_num)
                    {
                        duplicate = true;
                        break;
                    }
                }

                if (duplicate) {
                    JOptionPane.showMessageDialog(frame, "The Membership ID already exists. Please try another one.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Add premium member
                premium = new PremiumMember(IDPremium_num,premiumname,premiumlocation,premiumphnum,premiumemail,(premiummale.isSelected() ? "Male" : premiumfemale.isSelected() ? "Female" : "Not selected"),"Date of birth: " + p_d.getSelectedItem() + " " + p_mm.getSelectedItem() + ", " + p_y.getSelectedItem(),premiumstart,premiumsource);members.add(premium);
                JOptionPane.showMessageDialog(frame, "Premium-Member has been added!", "Success", JOptionPane.INFORMATION_MESSAGE);

                premiumtextarearesult.setText(
                    "ID: " + IDPremium_num + "\n" +
                    "Name: " + premiumname + "\n" +
                    "Location: " + premiumlocation + "\n" +
                    "Phone Number: " + premiumphnum + "\n" +
                    "Email: " + premiumemail + "\n" +
                    "Gender: " + (premiummale.isSelected() ? "Male" : premiumfemale.isSelected() ? "Female" : "Not selected") + "\n" +
                    "DOB: Date of birth: " + p_d.getSelectedItem() + " " + p_mm.getSelectedItem() + ", " + p_y.getSelectedItem() + "\n" +
                    "Membership Start Date: " + premiumstart);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Please check ID or Phone number is wrong", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        else if(ee.getSource()==panelBtavtive)
        { 
            if (regularTextFieldid.getText().isEmpty())
            {
                JOptionPane.showMessageDialog(frame, "Please Enter a MembershipID to search", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            } else
            {
                if (members.isEmpty())
                {
                    JOptionPane.showMessageDialog(frame, "There are no Members to Activate membership", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                } 
                else{
                    boolean found = false;
                    for (GymMember gym : members) 
                    {
                        String IDtocomp = String.valueOf(gym.getId());
                        if (regularTextFieldid.getText().equals(IDtocomp))
                        {
                            found = true;
                            if (gym.getActiveStatus())
                            {
                                JOptionPane.showMessageDialog(frame, "Membership is Already active", "Failed", JOptionPane.INFORMATION_MESSAGE);
                            }
                            else 
                            {
                                gym.activateMembership();
                                JOptionPane.showMessageDialog(frame, "Membership has been Activated", "Success", JOptionPane.INFORMATION_MESSAGE);
                            }
                            break; // Exit loop after finding match
                        }
                    }
                    if (!found)
                    {
                        JOptionPane.showMessageDialog(frame, "MembershipID does not exist", "Error", JOptionPane.INFORMATION_MESSAGE);
                    }
                }
            }
        }

        else if(ee.getSource()==panelBtavtiveP)
        { 
            if (premiumTextFieldid.getText().isEmpty())
            {
                JOptionPane.showMessageDialog(frame, "Please Enter a MembershipID to search", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            } else
            {
                if (members.isEmpty())
                {
                    JOptionPane.showMessageDialog(frame, "There are no Members to Activate membership", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                } 
                else{
                    boolean found = false;
                    for (GymMember gym : members) 
                    {
                        String IDtocomp = String.valueOf(gym.getId());
                        if (regularTextFieldid.getText().equals(IDtocomp))
                        {
                            found = true;
                            if (gym.getActiveStatus())
                            {
                                JOptionPane.showMessageDialog(frame, "Membership is Already active", "Failed", JOptionPane.INFORMATION_MESSAGE);
                            }
                            else 
                            {
                                gym.activateMembership();
                                JOptionPane.showMessageDialog(frame, "Membership has been Activated", "Success", JOptionPane.INFORMATION_MESSAGE);
                            }
                            break; // Exit loop after finding match
                        }
                    }
                    if (!found)
                    {
                        JOptionPane.showMessageDialog(frame, "MembershipID does not exist", "Error", JOptionPane.INFORMATION_MESSAGE);
                    }
                }
            }
        }

        else if(ee.getSource()==panelBtdeactiveP)
        {
            if (premiumTextFieldid.getText().isEmpty())
            {
                JOptionPane.showMessageDialog(frame, "Please Enter a MembershipID to search", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            } else
            {
                if (members.isEmpty())
                {
                    JOptionPane.showMessageDialog(frame, "There are no Members to Activate membership", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                } 
                else{
                    boolean found = false;
                    for (GymMember gym : members) 
                    {
                        String IDtocomp = String.valueOf(gym.getId());
                        if (regularTextFieldid.getText().equals(IDtocomp))
                        {
                            found = true;
                            if (gym.getActiveStatus())
                            {
                                JOptionPane.showMessageDialog(frame, "Membership is Already active", "Failed", JOptionPane.INFORMATION_MESSAGE);
                            }
                            else 
                            {
                                gym.activateMembership();
                                JOptionPane.showMessageDialog(frame, "Membership has been Activated", "Success", JOptionPane.INFORMATION_MESSAGE);
                            }
                            break; // Exit loop after finding match
                        }
                    }
                    if (!found)
                    {
                        JOptionPane.showMessageDialog(frame, "MembershipID does not exist", "Error", JOptionPane.INFORMATION_MESSAGE);
                    }
                }

            }
        }
        if(ee.getSource()==panelBtdeactive)
        {
            if (regularTextFieldid.getText().isEmpty())
            {
                JOptionPane.showMessageDialog(frame,"Please Enter a MembershipID to search","Error",JOptionPane.ERROR_MESSAGE);
            }
            else
            {
                if(members.isEmpty())
                {
                    JOptionPane.showMessageDialog(frame,"There are no Members to Deactivate membership ","Error",JOptionPane.ERROR_MESSAGE);

                }
                else
                {
                    for(GymMember gym: members)
                    {
                        String IDtocomp = String.valueOf(gym.getId());
                        if(IDtocomp.equals(regularTextFieldid.getText()))
                        {

                            if (gym.getActiveStatus()==false)
                            {
                                JOptionPane.showMessageDialog(frame,"Membership is Already Deactive","Failed",JOptionPane.INFORMATION_MESSAGE);                    
                            }
                            else
                            {
                                JOptionPane.showMessageDialog(frame,"Membership has been Deactivated","Success",JOptionPane.INFORMATION_MESSAGE);  
                                gym.deactivateMembership();
                            }
                        }
                        else
                        {
                            JOptionPane.showMessageDialog(frame,"MemberShip ID does not exist!","Fail",JOptionPane.ERROR_MESSAGE); 
                        }

                    }
                }
            }
        }
        else if(ee.getSource()==panelBtmark)
        {
            if(regularTextFieldid.getText().isEmpty())
            {
                JOptionPane.showMessageDialog(frame,"Please Enter a MembershipID to search","Error",JOptionPane.ERROR_MESSAGE );
                return;
            }
            if(members.isEmpty())
            {
                JOptionPane.showMessageDialog(frame,"There are no Members ","Error",JOptionPane.ERROR_MESSAGE);
            }
            else{
                boolean found = false;
                int IdSearch = Integer.parseInt(regularTextFieldid.getText());
                for(GymMember gym: members)
                {
                    if (gym.getId() == IdSearch)
                    {
                        found =true;
                        if (gym.getActiveStatus())
                        {
                            gym.markAttendance();
                            JOptionPane.showMessageDialog(frame,"Attendance has been marked","Marking Attendance",JOptionPane.INFORMATION_MESSAGE);
                        }
                        else{
                        JOptionPane.showMessageDialog(frame, "Membership is not active ! cannot Mark Attendance", "Inactive member", JOptionPane.INFORMATION_MESSAGE);
                    }
                    break;//Exist loop after finding the member
                }
                }
                if(!found)
                    {
                        JOptionPane.showMessageDialog(frame,"Member Does not Exist!","Error",JOptionPane.ERROR_MESSAGE );
                    }
            }
        }
        else if(ee.getSource()==panelBtmarkP)
        {
            if(premiumTextFieldid.getText().isEmpty())
            {
                JOptionPane.showMessageDialog(frame,"Please Enter a MembershipID to search","Error",JOptionPane.ERROR_MESSAGE );
                return;
            }
            else{
                if(members.isEmpty())
                {
                    JOptionPane.showMessageDialog(frame,"There are no Members ","Error",JOptionPane.ERROR_MESSAGE);

                }
                else
                {
                    for(GymMember gym: members)
                    {
                        if (gym.getId() == Integer.parseInt(regularTextFieldid.getText()))
                        {
                            gym.markAttendance();
                            JOptionPane.showMessageDialog(frame, "Attendance has been marked successfully!", "Marking Attendance", JOptionPane.INFORMATION_MESSAGE);
                            return;
                        }
                        else
                        {
                            JOptionPane.showMessageDialog(frame,"Member Does not Exist!","Error",JOptionPane.ERROR_MESSAGE );
                        }
                    }
                }
            }
        }    
        else if(ee.getSource()==panelBtrevert)
        {
            if(members.isEmpty())
            {
                JOptionPane.showMessageDialog(frame,"There are No members currently","Error",JOptionPane.ERROR_MESSAGE );
                return;
            }
            else{
                for(GymMember gym: members)
                {
                    if (gym.getId() == Integer.parseInt(IDRegular_num))
                    {
                        //regular.resetMember();
                    }
                }
            }
        }      
        else if(ee.getSource()==panelBtrevert)
        {
            for(GymMember gym: members)
            {
                if (gym.getId() == Integer.parseInt(IDRegular_num))
                {

                }
            }
        }

        if (ee.getSource()==panelBtsave)
        {
            try {
                FileWriter writer = new FileWriter(f, true); // true for append mode
                writer.write("----- Regular Member -----\n");
                writer.write("ID: " + IDRegular_num + "\n");
                writer.write("Name: " + regularname + "\n");
                writer.write("Location: " + regularlocation + "\n");
                writer.write("Phone Number: " + phoneregular + "\n");
                writer.write("Email: " + regularemail + "\n");
                writer.write("Gender: " + regulargender + "\n");
                writer.write("DOB: " + regulardate + "\n");
                writer.write("Membership Start Date: " + regularstart + "\n");
                writer.write("Referral Source: " + regularsource + "\n");
                writer.write("--------------------------\n\n");
                writer.close();
                JOptionPane.showMessageDialog(frame, "Data saved to file!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(frame, "Error saving data!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        else if(ee.getSource()==panelBtsaveP)
        {
            try {
                FileWriter writer = new FileWriter(m, true); // append mode
                writer.write("----- Premium Member -----\n");
                writer.write("ID: " + premiumid + "\n");
                writer.write("Name: " + premiumname + "\n");
                writer.write("Location: " + premiumlocation + "\n");
                writer.write("Phone Number: " + premiumphnum + "\n");
                writer.write("Email: " + premiumemail + "\n");
                writer.write("Gender: " + (premiummale.isSelected() ? "Male" : premiumfemale.isSelected() ? "Female" : "Not selected") + "\n");
                writer.write("DOB: " + p_d.getSelectedItem() + " " + p_mm.getSelectedItem() + ", " + p_y.getSelectedItem() + "\n");
                writer.write("Membership Start Date: " + premiumstart + "\n");
                writer.write("Referral Source: " + premiumsource + "\n");
                writer.write("---------------------------\n\n");
                writer.close();
                JOptionPane.showMessageDialog(frame, "Premium member data saved!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(frame, "Error saving premium member data!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[]args)
    {
        new GYMGUI();
    }
}