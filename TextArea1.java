import javax.swing.*;           // Imports Swing components (JFrame, JPanel, JButton, JTextArea, etc.)
import java.awt.*;              // Imports AWT layout manager (BorderLayout)
import java.awt.event.*;        // Imports event handling (ActionListener - needed for compilation)

public class TextArea1 {        // Main class for the text area demo application
    public static void main(String[] args) {
        // Create an instance of this class and launch the GUI
        TextArea1 gui = new TextArea1();
        gui.go();
    }

    public void go(){
        // Create the main application window (JFrame)
        JFrame frame = new JFrame();
        
        // Create a panel to hold components (useful for grouping)
        JPanel panel = new JPanel();

        // Create a button with the label "Just Click It!"
        JButton button = new JButton("Just Click It!");

        // Create a multi-line text area with 10 rows and 20 columns
        JTextArea text = new JTextArea(10, 20);
        text.setLineWrap(true);  // Enable automatic line wrapping when text reaches edge
        
        // Add event listener using lambda expression (Java 8+)
        // When button is clicked, append "Button Clicked\n" to the text area
        button.addActionListener(e -> text.append("Button Clicked\n"));

        // Wrap the text area in a scroll pane to handle overflow
        JScrollPane scroller = new JScrollPane(text);
        
        // Configure scroll bars: vertical always visible, horizontal never visible
        scroller.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        scroller.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        // Add the scroll pane (containing text area) to the panel
        panel.add(scroller);

        // Add components to frame using BorderLayout:
        // Panel goes in center (fills most space), button goes at bottom
        frame.getContentPane().add(BorderLayout.CENTER, panel);
        frame.getContentPane().add(BorderLayout.SOUTH, button);

        // Set frame size to 350x300 pixels and make it visible
        frame.setSize(350, 300);
        frame.setVisible(true);
    }
}
