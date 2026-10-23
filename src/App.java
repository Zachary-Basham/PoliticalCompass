
import java.awt.Toolkit;
import java.awt.event.*;
import java.io.File;
import java.util.Scanner;
import javax.swing.*;

public class App {
    static boolean nextPressed = false;
    static int questionNumber = 1;
    static double liberal = 0;
    static double religous = 0;
    static double progressive = 0;
    static double globalist = 0;
    static double communist = 0;
    static double liberalPossible = 0;
    static double religousPossible = 0;
    static double progressivePossible = 0;
    static double globalistPossible = 0;
    static double communistPossible = 0;
    public static void main(String[] args) throws Exception {
        JLabel question = new JLabel();
        JFrame frame = new JFrame();
        JSlider slider = new JSlider();
        JButton next = new JButton();
        double screenWidth = Toolkit.getDefaultToolkit().getScreenSize().getWidth();
        double screenHeight = Toolkit.getDefaultToolkit().getScreenSize().getHeight();

        frame.setLayout(null);
        frame.setSize((int)screenWidth,(int)screenHeight);

        question.setSize(900, 50);
        question.setHorizontalAlignment(SwingConstants.CENTER);
        question.setLocation(frame.getWidth()/2-450,frame.getHeight()/2-70);

        slider.setSize(200, 20);
        slider.setLocation(frame.getWidth()/2-100,frame.getHeight()/2-10);

        next.setSize(70,40);
        next.setText("Next");
        next.setLocation(frame.getWidth()/2-35,frame.getHeight()/2+20);

        frame.add(slider);
        frame.add(next);
        frame.add(question);
        frame.setVisible(true);
        
        next.addActionListener((ActionEvent e) -> {
            nextPressed = true;
        });

        try (Scanner scanner = new Scanner(new File("Questions.txt"))) {
            String type;
            int value;
            while (scanner.hasNextLine()) {
                String test = scanner.nextLine();
                question.setText(test);
                while (!nextPressed) {
                    System.out.print("");
                }
                nextPressed = false;
                try (Scanner lineScanner = new Scanner(scanner.nextLine())) {
                    while (lineScanner.hasNext()) {
                        type = lineScanner.next();
                        value = lineScanner.nextInt();
                        switch (type) {
                            case "Communist": {
                                communist+=value*((double)slider.getValue()/50-1);
                                communistPossible+=Math.abs(value);
                                break;
                            }
                            case "Progressive" : {
                                progressive+=value*((double)slider.getValue()/50-1);
                                progressivePossible+=Math.abs(value);
                                break;
                            }
                            case "Globalist": {
                                globalist+=value*((double)slider.getValue()/50-1); 
                                globalistPossible+=Math.abs(value);
                                break;
                            }
                            case "Liberal": {
                                liberal+=value*((double)slider.getValue()/50-1);
                                liberalPossible+=Math.abs(value);
                                break;
                            }
                            case "Religous": {
                                religous+=value*((double)slider.getValue()/50-1);
                                religousPossible+=Math.abs(value);
                                break;
                            }
                        }
                    }
                }
                slider.setValue(50);
                questionNumber++;
            }
            frame.setVisible(false);
            System.out.println("Communism " + Math.round((communist+communistPossible)/(communistPossible*2)*100));
            System.out.println("Religion " + Math.round((religous+religousPossible)/(religousPossible*2)*100));
            System.out.println("Globalism " + Math.round((globalist+globalistPossible)/(globalistPossible*2)*100));
            System.out.println("Liberalism " + Math.round((liberal+liberalPossible)/(liberalPossible*2)*100));
            System.out.println("Progressive " + Math.round((progressive+progressivePossible)/(progressivePossible*2)*100));
        }
        
    }
}
