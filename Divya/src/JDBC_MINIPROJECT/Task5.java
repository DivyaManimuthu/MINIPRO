package JDBC_MINIPROJECT;

import java.sql.*;
import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String playAgain;

        try {
            // 1. Load JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Connect to DB
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/quizdb", "root", ""
            );

            do {
                Statement stmt = con.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT * FROM questions");

                int score = 0;

                while(rs.next()) {
                    System.out.println(rs.getInt("id") + ". " + rs.getString("questionText"));
                    System.out.println("A) " + rs.getString("optionA") + " B) " + rs.getString("optionB") +
                            " C) " + rs.getString("optionC") + " D) " + rs.getString("optionD"));
                    System.out.print("Enter your answer (A/B/C/D): ");
                    String answer = sc.nextLine().toUpperCase();

                    if(answer.charAt(0) == rs.getString("correctOption").charAt(0)) {
                        System.out.println("Correct!\n");
                        score++;
                    } else {
                        System.out.println("Wrong! Correct answer: " + rs.getString("correctOption") + "\n");
                    }
                }

                System.out.println("--- Final Score: " + score + "/" + rs.getRow() + " ---");

                System.out.print("Do you want to play again? (Y/N): ");
                playAgain = sc.nextLine().toUpperCase();

            } while(playAgain.equals("Y"));

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
