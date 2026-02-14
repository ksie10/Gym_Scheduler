package memoranda.ui;

import javax.swing.*;

public class TrainerPanelTest {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Trainer Panel Test");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.add(new TrainerPanel());
        frame.setVisible(true);
    }
}
