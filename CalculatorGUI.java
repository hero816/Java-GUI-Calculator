import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculatorGUI extends JFrame implements ActionListener {

    JTextField textField;
    JButton[] numberButtons = new JButton[10];
    JButton add, sub, mul, div, eq, clr;
    double num1, num2, result;
    char operator;

    CalculatorGUI() {

        setTitle("Calculator");
        setSize(300,400);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        textField = new JTextField();
        textField.setBounds(30,30,220,30);
        add(textField);

        add = new JButton("+");
        sub = new JButton("-");
        mul = new JButton("*");
        div = new JButton("/");
        eq = new JButton("=");
        clr = new JButton("C");

        add.setBounds(200,80,50,40);
        sub.setBounds(200,130,50,40);
        mul.setBounds(200,180,50,40);
        div.setBounds(200,230,50,40);
        eq.setBounds(140,280,110,40);
        clr.setBounds(30,280,100,40);

        add(add); add(sub); add(mul); add(div); add(eq); add(clr);

        add.addActionListener(this);
        sub.addActionListener(this);
        mul.addActionListener(this);
        div.addActionListener(this);
        eq.addActionListener(this);
        clr.addActionListener(this);

        int x = 30, y = 80;

        for(int i=0;i<10;i++){
            numberButtons[i] = new JButton(""+i);
            numberButtons[i].setBounds(x,y,50,40);
            numberButtons[i].addActionListener(this);
            add(numberButtons[i]);

            x+=60;

            if((i+1)%3==0){
                x=30;
                y+=50;
            }
        }

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){

        for(int i=0;i<10;i++){
            if(e.getSource()==numberButtons[i]){
                textField.setText(textField.getText()+i);
            }
        }

        if(e.getSource()==add){
            num1 = Double.parseDouble(textField.getText());
            operator='+';
            textField.setText("");
        }

        if(e.getSource()==sub){
            num1 = Double.parseDouble(textField.getText());
            operator='-';
            textField.setText("");
        }

        if(e.getSource()==mul){
            num1 = Double.parseDouble(textField.getText());
            operator='*';
            textField.setText("");
        }

        if(e.getSource()==div){
            num1 = Double.parseDouble(textField.getText());
            operator='/';
            textField.setText("");
        }

        if(e.getSource()==eq){
            num2 = Double.parseDouble(textField.getText());

            switch(operator){
                case '+': result=num1+num2; break;
                case '-': result=num1-num2; break;
                case '*': result=num1*num2; break;
                case '/': result=num1/num2; break;
            }

            textField.setText(""+result);
        }

        if(e.getSource()==clr){
            textField.setText("");
        }
    }

    public static void main(String[] args){
        new CalculatorGUI();
    }
}
