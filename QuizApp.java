import java.sql.*;
import java.util.*;

// ✅ User model
class User {
    String username;
    int score;

    User(String username) {
        this.username = username;
        this.score = 0;
    }
}

// ✅ Question model
class Question {
    int id;
    String question;
    String option1;
    String option2;
    String option3;
    String option4;
    int correctOption;

    Question(int id, String question, String option1, String option2, String option3, String option4, int correctOption) {
        this.id = id;
        this.question = question;
        this.option1 = option1;
        this.option2 = option2;
        this.option3 = option3;
        this.option4 = option4;
        this.correctOption = correctOption;
    }
}

// ✅ Service class for DB operations
class QuizService {
    private final Connection conn;

    QuizService(Connection conn) {
        this.conn = conn;
    }

    void saveUser(User user) {
        try (PreparedStatement stmt = conn.prepareStatement("INSERT INTO users (username, score) VALUES (?, ?)")) {
            stmt.setString(1, user.username);
            stmt.setInt(2, user.score);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("❌ Error saving user: " + e.getMessage());
        }
    }

    List<Question> loadQuestions() {
        List<Question> questions = new ArrayList<>();
        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery("SELECT * FROM questions")) {
            while (rs.next()) {
                questions.add(new Question(
                    rs.getInt("id"),
                    rs.getString("question"),
                    rs.getString("option1"),
                    rs.getString("option2"),
                    rs.getString("option3"),
                    rs.getString("option4"),
                    rs.getInt("correct_option")
                ));
            }
        } catch (SQLException e) {
            System.out.println("❌ Error loading questions: " + e.getMessage());
        }
        return questions;
    }

    void showLeaderboard() {
        System.out.println("\n🏆 Leaderboard:");
        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery("SELECT username, score FROM users ORDER BY score DESC LIMIT 10")) {
            while (rs.next()) {
                System.out.println(rs.getString("username") + " → " + rs.getInt("score"));
            }
        } catch (SQLException e) {
            System.out.println("❌ Error showing leaderboard: " + e.getMessage());
        }
    }
}

// ✅ Main Application
public class QuizApp {
    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/quizdb", "root", "password");
             Scanner sc = new Scanner(System.in)) {

            QuizService service = new QuizService(conn);

            System.out.print("👤 Enter your username: ");
            User user = new User(sc.nextLine());

            List<Question> questions = service.loadQuestions();

            for (Question q : questions) {
                System.out.println("\n❓ " + q.question);
                System.out.println("1. " + q.option1);
                System.out.println("2. " + q.option2);
                System.out.println("3. " + q.option3);
                System.out.println("4. " + q.option4);
                System.out.print("➡️ Your answer: ");
                int ans = sc.nextInt();

                if (ans == q.correctOption) {
                    user.score++;
                    System.out.println("✅ Correct!");
                } else {
                    System.out.println("❌ Wrong! Correct answer: " + q.correctOption);
                }
            }

            System.out.println("\n🎯 Final Score: " + user.score);
            service.saveUser(user);

            // ✅ Menu using modern switch
            System.out.println("\nChoose an action:\n1. Retry Quiz\n2. View Leaderboard\n3. Exit");
            int action = sc.nextInt();

            switch (action) {
                case 1 -> main(args); // restart app
                case 2 -> service.showLeaderboard();
                case 3 -> System.out.println("👋 Goodbye!");
                default -> System.out.println("❌ Invalid choice.");
            }

        } catch (SQLException e) {
            System.out.println("❌ Database connection failed: " + e.getMessage());
        }
    }
}
