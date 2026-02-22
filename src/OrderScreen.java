import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.awt.*;

public class OrderScreen extends JFrame {

    public OrderScreen(){

         JLabel Inputp = new JLabel("Input product: ");
         JTextField inputfield = new JTextField(50);
         JButton Enterbutt = new JButton("Enter");
         JButton Addseniorbutt = new JButton("Add Senior Discount");
         JButton Clear = new JButton("Clear");


         JTable table = new JTable(new AbstractTableModel() {
             @Override
             public int getRowCount() {
                 return 0;
             }

             @Override
             public int getColumnCount() {
                 return 0;
             }

             @Override
             public Object getValueAt(int rowIndex, int columnIndex) {
                 return null;
             }
         });









        setTitle("OrderScreen");
        setSize(300,200);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();

    }

    private void addConstraints(int x , int y , Component c){
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.gridx = x;
        constraints.gridy = y;
        add(c, constraints);

    }

    private void addConstraints(int x , int y ,int width, Component c){
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.gridwidth = width;
        constraints.gridx = x;
        constraints.gridy = y;
        add(c, constraints);

    }
}
