import javax.swing.*;

public class Productmain {
    public static void main(String[] args) {
        Product p1 = new Product();

        JOptionPane.showConfirmDialog(null,"Welcome to Product Stock System");
        p1.name = JOptionPane.showInputDialog("Enter product name : ");
        p1.price = Double.parseDouble(JOptionPane.showInputDialog("Entere product price peer items : "));
        p1.quantity = Integer.parseInt(JOptionPane.showInputDialog("Entere product stock : "));
        p1.showInfo();


        int addMore = JOptionPane.showConfirmDialog(null, "Do you want to add more item?"
                , "Select an Option"
                , JOptionPane.YES_NO_CANCEL_OPTION);

        if (addMore == JOptionPane.YES_OPTION){
            p1.addStock(Integer.parseInt(JOptionPane.showInputDialog("How many items to add in stock?")));
        }


        int changePrice = JOptionPane.showConfirmDialog(null,"How much is the new price item?"
                ,"Select an Option"
                ,JOptionPane.YES_NO_CANCEL_OPTION);
        if (changePrice == JOptionPane.YES_OPTION)
            p1.price = Double.parseDouble(JOptionPane.showInputDialog("How much is the new price per item?"));
        p1.changePrice(p1.price);

        System.out.println();
        p1.showInfo();
    }
}






