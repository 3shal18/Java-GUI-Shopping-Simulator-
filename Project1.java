/* Name: Eshal Subhani
   Course: CNT 4714 – Fall 2025
   Assignment title: Project 1 – An Event-driven Enterprise Simulation
   Date: Sunday September 7, 2025
*/


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Project1 extends JFrame{

   // Adjust Window Sizes
   private static final int WINDOW_WIDTH = 450; //pixels
   private static final int WINDOW_HEIGHT = 235; //pixels
   private static final int FIELD_WIDTH = 20;   //characters
   private static final int AREA_WIDTH = 40;   //characters


    // JFrame - main window
    // Labels and fields
    private JLabel itemID = new JLabel("Enter ID for item #1:", SwingConstants.RIGHT);
    private JTextField ID = new JTextField(FIELD_WIDTH);

    private JLabel quantity = new JLabel("Enter quantity for item #1:", SwingConstants.RIGHT);
    private JTextField quantityNum = new JTextField(FIELD_WIDTH);

    private JLabel details = new JLabel("Details for Item #1:", SwingConstants.RIGHT);
    private JTextField detailsTag = new JTextField(FIELD_WIDTH); 

    private JLabel subtotal = new JLabel("Current Subtotal for Item #1:",SwingConstants.RIGHT);
    private JTextField subtotalTag = new JTextField(FIELD_WIDTH);

    // Shopping Cart Area 
    private JLabel shopCart = new JLabel("Your Shopping Cart Is Currently Empty");
    private JTextField blank1 = new JTextField(FIELD_WIDTH);
    private JTextField blank2= new JTextField(FIELD_WIDTH);
    private JTextField blank3 = new JTextField(FIELD_WIDTH);
    private JTextField blank4 = new JTextField(FIELD_WIDTH);
    private JTextField blank5 = new JTextField(FIELD_WIDTH);
    

    // Action Buttons 
    private JButton search = new JButton("Search for Item #1");
    private JButton addItem = new JButton ("Add Item");
    private JButton DeleteLastItem = new JButton ("Delete Last Item From The Cart");
    private JButton CheckOut = new JButton("Check Out");
    private JButton EmptyCart = new JButton("Empty Cart - Start A New Order");
    private JButton Exit = new JButton("Exit");

    // Cart Info
    private itemInventory itemSelection = null; 
    private itemInventory[] cartBoxes = new itemInventory[5];
    int itemCart; // # of items in cart
    double cartSubtotal; // total price 


    public Project1() {
        // Window setup
        setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Disable text fields
        detailsTag.setEditable(false); 
        subtotalTag.setEditable(false);
        subtotalTag.setBackground(Color.LIGHT_GRAY);
        detailsTag.setBackground(Color.LIGHT_GRAY);

        Container a = getContentPane(); 
        GridLayout grid6by2 = new GridLayout(6,2,8,4);
        GridLayout grid7by2 = new GridLayout(7,2,8,4);

        JPanel northPanel = new JPanel();
        JPanel centerPanel = new JPanel();
        JPanel southPanel = new JPanel();

        shopCart.setForeground(Color.YELLOW);

        // Add cart slots
        centerPanel.add(shopCart);
        centerPanel.add(blank1);
        centerPanel.add(blank2);
        centerPanel.add(blank3);
        centerPanel.add(blank4);
        centerPanel.add(blank5);

        // Make cart slots not editable
        blank1.setEditable(false);
        blank2.setEditable(false);
        blank3.setEditable(false);
        blank4.setEditable(false);
        blank5.setEditable(false);

        // Layout setup
        northPanel.setLayout(grid6by2); 
        centerPanel.setLayout(grid7by2); 
        southPanel.setLayout(grid6by2);
        a.add(northPanel, BorderLayout.NORTH);
        a.add(centerPanel,BorderLayout.CENTER);
        a.add(southPanel,BorderLayout.SOUTH);

        // Colors for GUI
        centerPanel.setBackground(Color.pink);
        southPanel.setBackground(Color.CYAN);
        a.setBackground(Color.DARK_GRAY);

        itemID.setForeground(Color.PINK);
        quantity.setForeground(Color.PINK);
        details.setForeground(Color.PINK);
        subtotal.setForeground(Color.PINK);
    

        // Add components to window
        northPanel.add(itemID);
        northPanel.add(ID);
        northPanel.add(quantity);
        northPanel.add(quantityNum);
        northPanel.add(details);
        northPanel.add(detailsTag);
        northPanel.add(subtotal);
        northPanel.add(subtotalTag);

        // Button actions 
        search.addActionListener(new searchButton());
        Exit.addActionListener(new ExitButton());
        addItem.setEnabled(false);
        DeleteLastItem.setEnabled(false);
        CheckOut.setEnabled(false);
        addItem.addActionListener(new addButton());
        DeleteLastItem.addActionListener((new deleteButton()));
        EmptyCart.addActionListener(new EmptyCartButton());
        CheckOut.addActionListener(new checkOutButton());
    
        // Bottom part with buttons

        JPanel searchPanel = new JPanel(new FlowLayout());
        search.setPreferredSize(new Dimension(200, 40));
        searchPanel.add(search);
        southPanel.add(searchPanel);
        searchPanel.add(addItem);
        addItem.setPreferredSize(new Dimension(200, 40));
        southPanel.add(DeleteLastItem);
        southPanel.add(CheckOut);
        southPanel.add(EmptyCart);
        southPanel.add(Exit);
    } 

    public static void main(String[] args) {
        Project1 gui = new Project1();

        gui.setVisible(true); 
    }

    // Search button class
    private class searchButton implements ActionListener{
        
        public void actionPerformed(ActionEvent e){
            File inputFile = new File("inventory.csv"); 
            FileReader inputFileReader  = null; // To read file 
            BufferedReader inputBufReader = null; // To read lines 
            Scanner aScanner = null; 
            String inventoryLine; 
            String itemIDFromFile;
            boolean found = false; // Check to see if we found items 

            String searchItem = ID.getText(); // Get ID typed in box

            try{
                inputFileReader = new FileReader(inputFile);
                inputBufReader = new BufferedReader(inputFileReader);

                inventoryLine = inputBufReader.readLine(); // Read first line 

                while(inventoryLine != null){
                    aScanner = new Scanner(inventoryLine).useDelimiter("\s*,\s*");
                    itemIDFromFile = aScanner.next();
                    
                    // Check if id matches
                    if(itemIDFromFile.equals(searchItem)){
                        found = true;
                        int qty = Integer.parseInt(quantityNum.getText());
                        itemSelection = new itemInventory(inventoryLine, qty);
                    
                        //Item is out of stock
                        if(itemSelection.isInStock() == false){
                            JOptionPane.showMessageDialog(null, "Sorry... that item is out of stock, please try another item", "Nile Dot Com - ERROR", JOptionPane.ERROR_MESSAGE);
                            ID.setText("");
                            quantityNum.setText("");

                        }
                        // Not enough stock
                        else if(qty > itemSelection.getQuantity()){
                            JOptionPane.showMessageDialog(null, "Insufficient stock. Only "+ itemSelection.getQuantity()+ " on hand. Please reduce the quantity.", "Nile Dot Com - ERROR", JOptionPane.ERROR_MESSAGE);
                            quantityNum.setText("");

                        }
                        else{
                            detailsTag.setText(itemSelection.getItemID()+ " " + itemSelection.getName()+ " $" + String.format("%.2f", itemSelection.getPrice())+ " " + itemSelection.getCartQuantity() + " " + String.format("%.0f", itemSelection.getDiscount()* 100)+ "% $" + String.format("%.2f",itemSelection.getTotalPrice()));
                            addItem.setEnabled(true);
                            search.setEnabled(false);
                            details.setText("Details for Item #"+(itemCart+1)+":");

                        }
                        break;
                    }
                
                    else{
                        inventoryLine = inputBufReader.readLine();
                    }
                }
            
            if (found == false){
                JOptionPane.showMessageDialog(null, "Item ID " + searchItem + " not in file", "Nile Dot Com - ERROR", JOptionPane.ERROR_MESSAGE);
                ID.setText("");
                quantityNum.setText("");

            }
            
            }
            catch(FileNotFoundException fileNotFoundException) {
                JOptionPane.showMessageDialog(null, "Error: File not found", "Nile Dot Com - ERROR", JOptionPane.ERROR_MESSAGE);
            }
            catch(IOException ioException){
                JOptionPane.showMessageDialog(null, "Error: Problem reading from file", "Nile Dot Com - ERROR", JOptionPane.ERROR_MESSAGE);
                
            }
            }
            }
        
    
    
    private class addButton implements ActionListener{
        
        public void actionPerformed(ActionEvent e){
            cartBoxes[itemCart] = itemSelection;
            itemCart++;
            if (itemCart==1){
                blank1.setText("Item 1 - SKU: " + itemSelection.getItemID()+ ", Desc: "+ itemSelection.getName()+", Price Ea. $"+ String.format("%.2f", itemSelection.getPrice())+ ", Qty: " + itemSelection.getCartQuantity() + ", Total: $" + String.format("%.2f",itemSelection.getTotalPrice()));
            }
            else if(itemCart == 2){
                blank2.setText("Item 2 - SKU: " + itemSelection.getItemID()+ ", Desc: "+ itemSelection.getName()+", Price Ea. $"+ String.format("%.2f", itemSelection.getPrice())+ ", Qty: " + itemSelection.getCartQuantity() + ", Total: $" + String.format("%.2f",itemSelection.getTotalPrice()));
            }
            else if(itemCart == 3){
                blank3.setText("Item 3 - SKU: " + itemSelection.getItemID()+ ", Desc: "+ itemSelection.getName()+", Price Ea. $"+ String.format("%.2f", itemSelection.getPrice())+ ", Qty: " + itemSelection.getCartQuantity() + ", Total: $" + String.format("%.2f",itemSelection.getTotalPrice()));
            }
            else if(itemCart == 4){
                blank4.setText("Item 4 - SKU: " + itemSelection.getItemID()+ ", Desc: "+ itemSelection.getName()+", Price Ea. $"+ String.format("%.2f", itemSelection.getPrice())+ ", Qty: " + itemSelection.getCartQuantity() + ", Total: $" + String.format("%.2f",itemSelection.getTotalPrice()));
            }
            else if(itemCart == 5){
                blank5.setText("Item 5 - SKU: " + itemSelection.getItemID()+ ", Desc: "+ itemSelection.getName()+", Price Ea. $"+ String.format("%.2f", itemSelection.getPrice())+ ", Qty: " + itemSelection.getCartQuantity() + ", Total: $" + String.format("%.2f",itemSelection.getTotalPrice()));

            }
            cartSubtotal = cartSubtotal + itemSelection.getTotalPrice();
            subtotalTag.setText("$"+String.format("%.2f", cartSubtotal));
            itemID.setText("Enter item ID for Item #" + (itemCart+1));
            quantity.setText("Enter quantity for Item #" + (itemCart+1));
            subtotal.setText("Current Subtotal for " + itemCart + " item(s)");
            shopCart.setText("Your Shopping Cart Currently Contains " + (itemCart +1) + "item(s)");

            ID.setText("");
            quantityNum.setText("");

            addItem.setEnabled(false);
            DeleteLastItem.setEnabled(true);
            CheckOut.setEnabled(true);

            if(itemCart<5){
                addItem.setText("Add Item to #" + (itemCart+1) + " To Cart");
                search.setText("Search For Item #"+(itemCart+1));
                search.setEnabled(true);
            }
            else{
                ID.setEnabled(false);
                quantityNum.setEnabled(false);
            }
    
            itemID.setText ("Enter item ID for item #" + (itemCart+1));// id tag back to 1 copy from delete 
            quantity.setText("Enter quantity for item #" + (itemCart+1));// quantity tag reset to 1
            subtotal.setText ("Current Subtotal for " + (itemCart) + " item(s):");
            search.setText("Search for Item #" + (itemCart+1)); // search reset to 1 
            addItem.setText ("Add Item #" + (itemCart+1) + " To Cart"); // add reset to 1
            subtotalTag.setText("$" + String.format("%.2f", cartSubtotal)); // subtotal text empty string
            shopCart.setText("Your Shopping Cart Currently Contains "+itemCart+" Items"); // shopping cart tag is currently empty tag searchButton.setEnabled (b:true);

        }  
    
    }
    private class deleteButton implements ActionListener{

        
        public void actionPerformed(ActionEvent e){
            if (itemCart==1){
                blank1.setText("");
            }
            else if(itemCart == 2){
                blank2.setText("");
            }
            else if(itemCart == 3){
                blank3.setText("");
            }
            else if(itemCart == 4){
                blank4.setText("");
            }
            else if(itemCart == 5){
                blank5.setText("");

            }
            cartSubtotal= cartSubtotal - cartBoxes[itemCart-1].getTotalPrice();
            itemCart--;

            subtotalTag.setText("$"+String.format("%.2f", cartSubtotal));
            itemID.setText("Enter item ID for Item #" + (itemCart+1));
            quantity.setText("Enter quantity for Item #" + (itemCart+1));
            subtotal.setText("Current Subtotal for " + itemCart + " item(s)");
            search.setText("Search For Item #"+(itemCart+1));
            addItem.setText("Add Item to #" + (itemCart+1) + " To Cart");

            if(itemCart==0){
                shopCart.setText("Your Shopping Cart is Currently Empty");
                DeleteLastItem.setEnabled(false);
                CheckOut.setEnabled(false);
            }
            else{
                shopCart.setText("Your Shopping Cart Currently Contains " + (itemCart +1) + "item(s)");
                search.setEnabled(true);
                ID.setEnabled(true);
                quantity.setEnabled(true);
            }

        }
    }
    
    private class checkOutButton implements ActionListener{
        
        public void actionPerformed(ActionEvent e){

            DateTimeFormatter formatTime = DateTimeFormatter.ofPattern("MMM d, yyyy, h:mm:ssa z");
            ZonedDateTime timeZone = ZonedDateTime.now();

            String date = "Date: ";
            date = date + timeZone.format(formatTime) + "\n";

            date = date + "Number of line items: " + itemCart + "\n";
            date = date + "Item# / ID / Title / Price / Qty / Disc % / Subtotal:\n";
            for(int i=0; i<itemCart;i++){
                date = date + (i+1) + ". " + cartBoxes[i].getItemID() + " " + cartBoxes[i].getName() + " $" + String.format("%.2f", cartBoxes[i].getPrice()) + " " + cartBoxes[i].getCartQuantity() + " " + String.format("%.0f", cartBoxes[i].getDiscount()* 100) + "% $" + String.format("%.2f", cartBoxes[i].getTotalPrice()) + "\n";
            }
            date = date +"\n";
            date = date + "Order subtotal: $" + String.format("%.2f", cartSubtotal) + "\n";
            date = date + "Tax rate: 6%\n";

            double taxAmt = cartSubtotal * 0.06;

            date = date + "Tax amount: $" + String.format("%.2f", taxAmt) + "\n";
            date = date + "ORDER TOTAL: $" + String.format("%.2f", taxAmt + cartSubtotal) + "\n";
            date = date + "Thanks for shopping at Nile Dot Com!" + "\n";

            JOptionPane.showMessageDialog(null, date, "Nile Dot Com - FINAL INVOICE", JOptionPane.INFORMATION_MESSAGE);

            DateTimeFormatter transactionID = DateTimeFormatter.ofPattern("DDMYYYYHHMMSS");

            try{
                FileWriter outputFileWriter = new FileWriter (new File("./transactions.csv"),true);
                BufferedWriter outputBufWriter = new BufferedWriter(outputFileWriter);
                for (int i=0; i<itemCart;i++){
                    outputBufWriter.write(timeZone.format(transactionID)+", " + cartBoxes[i].getItemID() + ", " + cartBoxes[i].getName() + ", " + String.format("%.2f", cartBoxes[i].getPrice()) + ", " + cartBoxes[i].getCartQuantity() + ", " + cartBoxes[i].getDiscount() + ", $" + String.format("%.2f", cartBoxes[i].getTotalPrice()) + ", " + timeZone.format(formatTime)+ "\n");
                }
                outputBufWriter.write("\n");
                outputBufWriter.close();
             }
            catch(IOException ioexception){

            }                 
            search.setEnabled(false);
            addItem.setEnabled(false);
            DeleteLastItem.setEnabled(false);
            CheckOut.setEnabled(false);
            details.setEnabled(false);
            quantity.setEnabled(false);

        }
    }

    private class EmptyCartButton implements ActionListener{
        
        public void actionPerformed(ActionEvent e){

        itemCart = 0;
        cartSubtotal = 0;
        search.setText("Search for Item #" + (itemCart+1)) ; 
        addItem.setText("Add Item to #" + (itemCart+1) + " To Cart");
        itemID.setText("Enter item ID for item #" + (itemCart+1)) ;
        quantity.setText("Enter quantity for item #" + (itemCart+1));
        subtotal.setText("Current Subtotal for " + itemCart + " item(s)");
       // Resetting everything
        quantity.setText("Enter quantity for item #1");
        subtotal.setText("Current Subtotal for 0 item(s):");
        subtotalTag.setText(""); 
        shopCart.setText("Your Shopping Cart is Currently Empty");

        search.setText("Search for Item #1");
        addItem.setText("Add Item #1 To Cart");

        // Reset cart display
        blank1.setText("");
        blank2.setText("");
        blank3.setText("");
        blank4.setText("");
        blank5.setText("");

        // Reset details 
        details.setText("Details for Item #1:");
        detailsTag.setText("");

        // Enable/disable buttons and text fields
        search.setEnabled(true);
        addItem.setEnabled(false);
        DeleteLastItem.setEnabled(false);
        CheckOut.setEnabled(false);

        ID.setEnabled(true);
        quantityNum.setEnabled(true);
        ID.setText("");
        quantityNum.setText("");


    }
}

     private class ExitButton implements ActionListener{
        
        public ExitButton() {
        }

        public void actionPerformed(ActionEvent e){
            System.exit(0);
        }
    }
}




