import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Objects;

public class ProductScreen extends JFrame {

    private ArrayList<Product> prods = new ArrayList<>();
    public ProductScreen(){

        String[] choice = {"Basic Commodity", "Non Basic Commodity"};
        JComboBox<String> choices = new JComboBox<String>(choice);


        JLabel Sku = new JLabel("Sku: ");
        JLabel Names = new JLabel("Name: ");
        JLabel Prices = new JLabel("Price: ");
        JTextField Tsku = new JTextField(20);
        JTextField TName = new JTextField(20);
        JTextField TPrice= new JTextField(20);
        JButton Save = new JButton("Save");
        JButton Clearbutton = new JButton("Clear");

        setLayout(new GridBagLayout());
        addConstraints(0,0,Sku);
        addConstraints(0,1,Names);
        addConstraints(0,2,Prices);
        addConstraints(1,3,choices);
        addConstraints(1,0,Tsku);
        addConstraints(1,1,TName);
        addConstraints(1,2,TPrice);
        addConstraints(1,4,Save);

        JTable table = new JTable(new AbstractTableModel() {
            String[] columns = {"Sku","Name","Price","Commodities"};
            @Override
            public String getColumnName(int column){
                return columns[column];
            }

            @Override
            public int getRowCount() {
                return prods.size();
            }

            @Override
            public int getColumnCount() {
                return columns.length;
            }

            @Override
            public Object getValueAt(int rowIndex , int columnIndex){
                 Product p = prods.get(rowIndex);

                    switch (columnIndex){
                        case 0 : return p.getSKU();
                        case 1 : return p.getName();
                        case 2 : return p.getPrice();
                        case 3 : return p.getCommodities();
                        default:return null;

                    }

            }


        });

        addConstraints(0,5,50,new JScrollPane(table));

        Save.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            String Skufield = Tsku.getText();
            String Name = TName.getText();
            String Price = TPrice.getText();
            String comms = (String)choices.getSelectedItem();

            if(!Skufield.isEmpty() && !Name.isEmpty() && !Price.isEmpty()){
                prods.add(new Product(Skufield,Name,Price,comms));
                ((AbstractTableModel) table.getModel()).fireTableDataChanged();
            }else{
                JOptionPane.showMessageDialog(null,"Error");

                Sku.setText(" ");
                Names.setText(" ");
                Prices.setText(" ");


            }



            }
        });

        addConstraints(1,6,Clearbutton);
        Clearbutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                prods.clear();
                ((AbstractTableModel) table.getModel()).fireTableDataChanged();
            }
        });





        setTitle("ProductScreen");
        setSize(400,500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
        pack();



    }

    private void clear(){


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
