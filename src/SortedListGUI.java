import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import static java.lang.System.exit;

public class SortedListGUI extends JFrame implements ActionListener {
    final SortedList sortedList;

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
        this.sortedList = new SortedList();

        mainPnl = new JPanel();
        mainPnl.setLayout(new BorderLayout(5,5));

        createInputPnl();
        mainPnl.add(inputPnl, BorderLayout.NORTH);

        createContentPnl();
        mainPnl.add(contentPnl, BorderLayout.CENTER);

        createButtonPnl();
        mainPnl.add(buttonPnl, BorderLayout.SOUTH);

        enterBtn.addActionListener(this);
        searchBtn.addActionListener(this);
        enterStringField.addActionListener(this);
        searchField.addActionListener(this);

        add(mainPnl);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(400, 600);

        updateDisplay();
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

        contentTextArea = new JTextArea(25,20);
        contentScrollPane = new JScrollPane(contentTextArea);

        contentPnl.add(contentScrollPane);
    }

    private void createButtonPnl(){
        buttonPnl = new JPanel();
        exitBtn = new JButton("Exit");

        exitBtn.addActionListener((ActionEvent e) -> exit(0));
        buttonPnl.add(exitBtn);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == enterBtn || e.getSource() == enterStringField) {
            handleAddAction();
        } else if (e.getSource() == searchBtn || e.getSource() == searchField) {
            handleSearchAction();
        }

        enterStringField.setText("");
        searchField.setText("");
    }

    private void handleAddAction() {
        String input = enterStringField.getText().trim();
        if (!input.isEmpty()) {
            contentTextArea.setText("");
            sortedList.createSortedListFrom(input);
            logOperation("ORIGINAL INPUT: '" + input + "'");
            logOperation("Created sorted list: \n" + sortedList.toString());
            updateDisplay();
        }
    }

    private void handleSearchAction() {
        String input = searchField.getText().trim();
        if (!input.isEmpty()) {
            String result = sortedList.search(input);
            logOperation("SEARCHED IN THIS LIST: \n'" + sortedList.toString() + "'");
            logOperation("SEARCH RESULT:\n" + result);
            updateDisplay();
        }
    }

    private void updateDisplay() {
        String logContent = contentTextArea.getText();

        contentTextArea.setText(logContent);
        contentTextArea.setCaretPosition(0);
    }

    private void logOperation(String message) {
        contentTextArea.append("\n[OP] " + message + "\n");
    }
}
