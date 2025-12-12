package JDBC_MINIPROJECT;
import java.sql.*;
import java.util.Scanner;

public class Task4 {

    public static void main(String[] args) throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/tododb", "root", ""
        );

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- To-Do List Application ---");
            System.out.println("1. Add Task");
            System.out.println("2. Mark Task as Done");
            System.out.println("3. Delete Task");
            System.out.println("4. View All Tasks");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();  // consume newline

            switch (choice) {

                case 1:
                    System.out.print("Enter task description: ");
                    String title = sc.nextLine();
                    PreparedStatement psAdd = con.prepareStatement(
                            "INSERT INTO tasks (title, status) VALUES (?, FALSE)"
                    );
                    psAdd.setString(1, title);
                    psAdd.executeUpdate();
                    System.out.println("Task added successfully.");
                    break;

                case 2:
                    System.out.print("Enter task ID to mark as done: ");
                    int doneId = sc.nextInt();
                    PreparedStatement psDone = con.prepareStatement(
                            "UPDATE tasks SET status=TRUE WHERE id=?"
                    );
                    psDone.setInt(1, doneId);
                    int updated = psDone.executeUpdate();
                    if (updated > 0)
                        System.out.println("Task marked as done.");
                    else
                        System.out.println("Invalid Task ID.");
                    break;

                case 3:
                    System.out.print("Enter task ID to delete: ");
                    int delId = sc.nextInt();
                    PreparedStatement psDel = con.prepareStatement(
                            "DELETE FROM tasks WHERE id=?"
                    );
                    psDel.setInt(1, delId);
                    int deleted = psDel.executeUpdate();
                    if (deleted > 0)
                        System.out.println("Task deleted successfully.");
                    else
                        System.out.println("Invalid Task ID.");
                    break;

                case 4:
                    Statement st = con.createStatement();
                    ResultSet rs = st.executeQuery("SELECT * FROM tasks ORDER BY id");

                    System.out.println("--- To-Do List ---");
                    while (rs.next()) {
                        int id = rs.getInt("id");
                        String taskTitle = rs.getString("title");
                        boolean status = rs.getBoolean("status");
                        String displayStatus = status ? "[X]" : "[ ]";
                        System.out.println(id + ". " + displayStatus + " " + taskTitle);
                    }
                    break;

                case 5:
                    System.out.println("Exiting... Goodbye!");
                    con.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}

