import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

import static java.lang.System.exit;

public class SortedListGUI extends JFrame {
    JPanel mainPnl;
    JPanel inputPnl;
    JPanel stringPnl;
    JPanel searchPnl;
    JPanel contentPnl;
    JPanel buttonPnl;

    JTextField enterStringField;
    JTextField searchField;
    JButton enterBtn;
    JButton searchBtn;

    JTextArea contentTextArea;
    JScrollPane contentScrollPane;

    JButton exitBtn;

    public SortedListGUI() {
        super("SortedList");
        mainPnl = new JPanel();
        mainPnl.setLayout(new BorderLayout(5,5));

        createInputPnl();
        mainPnl.add(inputPnl, BorderLayout.NORTH);

        createContentPnl();
        mainPnl.add(contentPnl, BorderLayout.CENTER);

        createButtonPnl();
        mainPnl.add(buttonPnl, BorderLayout.SOUTH);

        add(mainPnl);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(400, 600);
    }

    private void createInputPnl() {
        inputPnl = new JPanel();
        inputPnl.setLayout(new BoxLayout(inputPnl, BoxLayout.Y_AXIS));

        createStringPnl();
        inputPnl.add(stringPnl);
        createSearchPnl();
        inputPnl.add(searchPnl);
    }

    private void createStringPnl(){
        stringPnl = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        enterStringField = new JTextField(15);
        enterBtn = new JButton("Add String");

        stringPnl.add(new JLabel("Enter String:"));
        stringPnl.add(enterStringField);
        stringPnl.add(enterBtn);
    }

    private void createSearchPnl(){
        searchPnl = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        searchField = new JTextField(15);
        searchBtn = new JButton("Search");

        searchPnl.add(new JLabel("Search String:"));
        searchPnl.add(searchField);
        searchPnl.add(searchBtn);
    }

    private void createContentPnl(){
        contentPnl = new JPanel();

        JTextArea contentTextArea = new JTextArea(25,20);
        JScrollPane contentScroll = new JScrollPane(contentTextArea);

        contentPnl.add(contentScroll);
    }

    private void createButtonPnl(){
        buttonPnl = new JPanel();
        exitBtn = new JButton("Exit");

        exitBtn.addActionListener((ActionEvent e) -> exit(0));
        buttonPnl.add(exitBtn);
    }
}
