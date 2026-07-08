package gui;

import app.AppCore;
import gui.controller.Run;
import lombok.Getter;
import lombok.Setter;

import javax.swing.*;
import java.awt.*;
@Getter
@Setter
public class MainFrame extends JFrame {
    private static MainFrame instance = null;
    private AppCore appCore;
    private JTable jTable;
    private  JButton button;
    private  JLabel label;
    private  JTextArea textArea;

    private MainFrame() {

    }

    public static MainFrame getInstance(){
        if (instance==null){
            instance=new MainFrame();
            instance.initialise();
        }
        return instance;
    }


    private void initialise() {
        Toolkit kit = Toolkit.getDefaultToolkit();
        Dimension screenSize = kit.getScreenSize();
        int screenHeight = screenSize.height;
        int screenWidth = screenSize.width;
        setPreferredSize(new Dimension(screenWidth/2+100,screenHeight/2));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Live SQL/Mongo");
        JPanel text = new JPanel();
        text.setLayout(new FlowLayout(FlowLayout.CENTER));
        JPanel dugme = new JPanel();
        dugme.setLayout(new FlowLayout(FlowLayout.CENTER));
        JPanel labela = new JPanel();
        labela.setLayout(new FlowLayout(FlowLayout.CENTER));
        jTable = new JTable();
        jTable.setPreferredScrollableViewportSize(new Dimension(screenWidth/2+100,250));
        jTable.setFillsViewportHeight(true);
        getContentPane().setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));
        JLabel l = new JLabel("Unesite SQL upit:");
        button = new JButton("Run");
        button.addActionListener(new Run());
        label = new JLabel(" ");
        textArea = new JTextArea(3,80);
        textArea.setLineWrap(true);
        text.add(l);
        text.add(textArea);
        dugme.add(button);
        labela.add(label);
        add(text);
        add(dugme);
        add(labela);
        add(new JScrollPane(jTable));


        this.pack();
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    public void setAppCore(AppCore appCore) {
        this.appCore = appCore;
        this.jTable.setModel(appCore.getTableModel());
    }
}
