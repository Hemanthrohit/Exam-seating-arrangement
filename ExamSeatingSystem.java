import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class ExamSeatingSystem {
    public static void main(String[] args) {
        Connection connection = null;
        Scanner scanner = new Scanner(System.in);

        try {
            // Connect to your database
            String jdbcUrl = "jdbc:mysql://localhost:3306/examseating";
            String username = "root";
            String password = "Examseating@123";
            connection = DriverManager.getConnection(jdbcUrl, username, password);

            while (true) {
                System.out.println("Exam Seating Arrangement System");
                System.out.println("1. Add Rooms");
                System.out.println("2. Assign Students");
                System.out.println("3. Room Data");
                System.out.println("4. Exit");
                System.out.print("Enter your choice: ");
                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                switch (choice) {
                    case 1:
                        // Add Rooms
                        System.out.print("Enter the total number of rooms: ");
                        int totalRooms = scanner.nextInt();
                        scanner.nextLine(); // Consume newline

                        // Loop to add rooms
                        for (int i = 0; i < totalRooms; i++) {
                            System.out.print("Enter the room name: ");
                            String roomName = scanner.nextLine();
                            System.out.print("Enter the number of seats in the room: ");
                            int seats = scanner.nextInt();
                            scanner.nextLine(); // Consume newline

                            // Insert room data into the database
                            insertRoom(connection, roomName, seats);
                        }
                        break;

                    case 2:
                        // Assign Students
                        System.out.print("Enter student ID: ");
                        int studentId = scanner.nextInt();
                        scanner.nextLine(); // Consume newline
                        System.out.print("Enter student name: ");
                        String studentName = scanner.nextLine();
                        System.out.print("Enter student batch: ");
                        String studentBatch = scanner.nextLine();
                        System.out.print("Enter room name for assignment: ");
                        String roomName = scanner.nextLine();
                        System.out.print("Enter seat number: ");
                        int seatNumber = scanner.nextInt();
                        scanner.nextLine(); // Consume newline

                        // Assign the student to a seat in the room
                        assignStudentToRoom(connection, studentId, studentName, studentBatch, roomName, seatNumber);
                        break;

                    case 3:
                        // Room Data
                        System.out.println("Room Data:");
                        displayRoomData(connection);
                        break;

                    case 4:
                        // Exit the program
                        System.out.println("Exiting the program.");
                        System.exit(0);
                        break;

                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
                scanner.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    private static void insertRoom(Connection connection, String roomName, int seats) throws SQLException {
        String insertQuery = "INSERT INTO rooms (room_name, seats) VALUES (?, ?)";
        PreparedStatement preparedStatement = connection.prepareStatement(insertQuery);
        preparedStatement.setString(1, roomName);
        preparedStatement.setInt(2, seats);
        preparedStatement.executeUpdate();
        System.out.println("Room added successfully.");
    }

    private static void assignStudentToRoom(Connection connection, int studentId, String studentName, String studentBatch, String roomName, int seatNumber) throws SQLException {
        String insertQuery = "INSERT INTO students (student_id, student_name, student_batch, room_name, seat_number) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement preparedStatement = connection.prepareStatement(insertQuery);
        preparedStatement.setInt(1, studentId);
        preparedStatement.setString(2, studentName);
        preparedStatement.setString(3, studentBatch);
        preparedStatement.setString(4, roomName);
        preparedStatement.setInt(5, seatNumber);
        preparedStatement.executeUpdate();
        System.out.println("Student assigned to a room successfully.");
    }

    private static void displayRoomData(Connection connection) throws SQLException {
        String query = "SELECT * FROM rooms";
        PreparedStatement preparedStatement = connection.prepareStatement(query);
        ResultSet resultSet = preparedStatement.executeQuery();
        while (resultSet.next()) {
            String roomName = resultSet.getString("room_name");
            int seats = resultSet.getInt("seats");
            System.out.println("Room: " + roomName + ", Seats: " + seats);

            // Retrieve and display students assigned to the room
            displayStudentsInRoom(connection, roomName);
        }
    }

    private static void displayStudentsInRoom(Connection connection, String roomName) throws SQLException {
        String query = "SELECT * FROM students WHERE room_name = ?";
        PreparedStatement preparedStatement = connection.prepareStatement(query);
        preparedStatement.setString(1, roomName);
        ResultSet resultSet = preparedStatement.executeQuery();
        System.out.println("Students in Room " + roomName + ":");
        while (resultSet.next()) {
            int studentId = resultSet.getInt("student_id");
            String studentName = resultSet.getString("student_name");
            String studentBatch = resultSet.getString("student_batch");
            int seatNumber = resultSet.getInt("seat_number");
            System.out.println("ID: " + studentId + ", Name: " + studentName + ", Batch: " + studentBatch + ", Seat Number: " + seatNumber);
        }
    }
    
}
