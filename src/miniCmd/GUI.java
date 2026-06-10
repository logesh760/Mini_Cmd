package miniCmd;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import javax.swing.*;

public class GUI {

    private JTextArea outArea;
    private JTextField inputField;

    public GUI() {

        JFrame f = new JFrame("Mini-CMD");
        f.setSize(800, 800);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);

        // Output Area
        outArea = new JTextArea();
        outArea.setEditable(false);
        outArea.setBackground(Color.BLACK);
        outArea.setForeground(Color.GREEN);
        outArea.setCaretColor(Color.GREEN);
        outArea.setFont(new Font("Consolas", Font.PLAIN, 16));
        outArea.setLineWrap(true);
        outArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(outArea);

        // Input Field
        inputField = new JTextField();
        inputField.setBackground(Color.BLACK);
        inputField.setForeground(Color.GREEN);
        inputField.setCaretColor(Color.GREEN);
        inputField.setFont(new Font("Consolas", Font.PLAIN, 16));

        // Run Button
        JButton runButton = new JButton("Run");

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(inputField, BorderLayout.CENTER);
        bottomPanel.add(runButton, BorderLayout.EAST);

        f.add(scrollPane, BorderLayout.CENTER);
        f.add(bottomPanel, BorderLayout.SOUTH);

        // Run button click
        runButton.addActionListener(e -> runCommand());

        // Enter key
        inputField.addActionListener(e -> runCommand());

        f.setVisible(true);

        inputField.requestFocusInWindow();

        outArea.append("""
        		
        		
███╗   ███╗██╗███╗   ██╗██╗     ██████╗███╗   ███╗██████╗
████╗ ████║██║████╗  ██║██║    ██╔════╝████╗ ████║██╔══██╗
██╔████╔██║██║██╔██╗ ██║██║    ██║     ██╔████╔██║██║  ██║
██║╚██╔╝██║██║██║╚██╗██║██║    ██║     ██║╚██╔╝██║██║  ██║
██║ ╚═╝ ██║██║██║ ╚████║██║    ╚██████╗██║ ╚═╝ ██║██████╔╝
╚═╝     ╚═╝╚═╝╚═╝  ╚═══╝╚═╝     ╚═════╝╚═╝     ╚═╝╚═════╝
 ┌─────────────────────────────────────────┐
 │            LOKEY TERMINAL               │
 └─────────────────────────────────────────┘

 [+] Kernel : Java Terminal
 [+] User   : Lokey
 [+] Status : Online
 [+] Mode   : Developer

-------------------------------------------
 Available:
 help  | pwd   | list  | mkdir
 read  | write | find  | tree
 copy  | move  | alias | history
-------------------------------------------
        		
        		""");
    }

    private void runCommand() {

        String command = inputField.getText().trim();

        if(command.isEmpty()) {
            return;
        }

        // Clear command handled by GUI
        if(command.equalsIgnoreCase("clear")) {
            outArea.setText("");
            inputField.setText("");
            return;
        }

        outArea.append("root@minicmd:~$> " + command + "\n");

        try {

            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            PrintStream ps = new PrintStream(baos);

            PrintStream oldOut = System.out;

            System.setOut(ps);

            CommandHandler.execute(command);

            System.out.flush();
            System.setOut(oldOut);

            String output = baos.toString();

            if(!output.isEmpty()) {
                outArea.append(output);
            }

            outArea.append("\n");

        } catch(Exception e) {

            outArea.append("Error: " + e.getMessage() + "\n\n");
        }

        inputField.setText("");
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new GUI());
    }
}