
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
    static double conservativePossible = 0;
    static double secularPossible = 0;
    static double traditionalistPossible = 0;
    static double nationalistPossible = 0;
    static double capitalistPossible = 0;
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
        JButton back = new JButton();
        double screenWidth = Toolkit.getDefaultToolkit().getScreenSize().getWidth();
        double screenHeight = Toolkit.getDefaultToolkit().getScreenSize().getHeight();

        frame.setLayout(null);
        frame.setSize((int)screenWidth,(int)screenHeight);

        question.setSize(500, 50);
        question.setHorizontalAlignment(SwingConstants.CENTER);
        question.setLocation(frame.getWidth()/2-250,frame.getHeight()/2-70);

        slider.setSize(200, 20);
        slider.setLocation(frame.getWidth()/2-100,frame.getHeight()/2-10);

        back.setSize(70,40);
        back.setText("Back");
        back.setLocation(frame.getWidth()/2-110,frame.getHeight()/2+20);

        next.setSize(70,40);
        next.setText("Next");
        next.setLocation(frame.getWidth()/2+40,frame.getHeight()/2+20);

        frame.add(slider);
        frame.add(back);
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
                            case "Communist" -> {
                                communist+=value*((double)slider.getValue()/50-1);
                                communistPossible+=Math.abs(value);
                                capitalistPossible+=Math.abs(value);
                            }
                            case "Progressive" -> {
                                progressive+=value*((double)slider.getValue()/50-1);
                                progressivePossible+=Math.abs(value);
                                traditionalistPossible+=Math.abs(value);
                            }
                            case "Globalist" -> {
                                globalist+=value*((double)slider.getValue()/50-1); 
                                globalistPossible+=Math.abs(value);
                                nationalistPossible+=Math.abs(value);
                            }
                            case "Liberal" -> {
                                liberal+=value*((double)slider.getValue()/50-1);
                                liberalPossible+=Math.abs(value);
                                conservativePossible+=Math.abs(value);
                            }
                            case "Religous" -> {
                                religous+=value*((double)slider.getValue()/50-1);
                                religousPossible+=Math.abs(value);
                                secularPossible+=Math.abs(value);
                            }
                        }
                    }
                }
                try (Scanner lineScanner = new Scanner(scanner.nextLine())) {
                    while (lineScanner.hasNext()) {
                        type = lineScanner.next();
                        value = lineScanner.nextInt();
                        switch (type) {
                            case "Capialist" -> {
                                communist-=value*((double)slider.getValue()/50-1);
                                capitalistPossible+=Math.abs(value);
                            }
                            case "Traditionalist" -> {
                                progressive-=value*((double)slider.getValue()/50-1);
                                traditionalistPossible+=Math.abs(value);
                            }
                            case "Globalist" -> {
                                globalist-=value*((double)slider.getValue()/50-1); 
                                nationalistPossible+=Math.abs(value);
                            }
                            case "Liberal" -> {
                                liberal-=value*((double)slider.getValue()/50-1);
                                conservativePossible+=Math.abs(value);
                            }
                            case "Religous" -> {
                                religous-=value*((double)slider.getValue()/50-1);
                                secularPossible+=Math.abs(value);
                            }
                        }
                    }
                }
                slider.setValue(50);
                questionNumber++;
            }
            frame.setVisible(false);
            System.out.println("Communism " + Math.round((communist+capitalistPossible)/(communistPossible+capitalistPossible)*100));
            System.out.println("Religion " + Math.round((religous+secularPossible)/(religousPossible+secularPossible)*100));
            System.out.println("Globalism " + Math.round((globalist+nationalistPossible)/(globalistPossible+nationalistPossible)*100));
            System.out.println("Liberalism " + Math.round((liberal+conservativePossible)/(liberalPossible+conservativePossible)*100));
            System.out.println("Progressive " + Math.round((progressive+traditionalistPossible)/(progressivePossible+traditionalistPossible)*100));
        }
        
    }
}
