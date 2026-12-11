import java.util.List;
import java.util.Scanner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

public class FoodOrderingApplication {

    static Scanner sc = new Scanner(System.in);
    static JdbcTemplate jdbc;

    public static void main(String[] args) {

        DriverManagerDataSource ds = new DriverManagerDataSource();

        ds.setDriverClassName("org.postgresql.Driver");
        ds.setUrl("jdbc:postgresql://localhost:5432/foodordering");
        ds.setUsername("Arputharaj");
        ds.setPassword("3282d");

        jdbc = new JdbcTemplate(ds);

        while (true) {

            System.out.println("\n===== FOOD ORDERING SYSTEM =====");
            System.out.println("1. Add Food Item");
            System.out.println("2. View Food Items");
            System.out.println("3. Update Food Item");
            System.out.println("4. Delete Food Item");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addFood();
                    break;

                case 2:
                    viewFood();
                    break;

                case 3:
                    updateFood();
                    break;

                case 4:
                    deleteFood();
                    break;

                case 5:
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }

    static void addFood() {

        sc.nextLine();

        System.out.print("Enter Food Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        sc.nextLine();

        System.out.print("Enter Category: ");
        String category = sc.nextLine();

        System.out.print("Available (true/false): ");
        boolean availability = sc.nextBoolean();

        String sql = "INSERT INTO menu(name, price, category, availability) VALUES(?,?,?,?)";

        jdbc.update(sql, name, price, category, availability);

        System.out.println("Food Added Successfully");
    }

    static void viewFood() {

        String sql = "SELECT * FROM menu WHERE availability = true";

        List<String> foods = jdbc.query(sql, (rs, rowNum) ->
                rs.getInt("id") + " | " +
                rs.getString("name") + " | " +
                rs.getDouble("price") + " | " +
                rs.getString("category") + " | " +
                rs.getBoolean("availability")
        );

        foods.forEach(System.out::println);
    }

    static void updateFood() {

        System.out.print("Enter Food ID: ");
        int id = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter New Food Name: ");
        String name = sc.nextLine();

        System.out.print("Enter New Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Availability (true/false): ");
        boolean availability = sc.nextBoolean();

        String sql = "UPDATE menu SET name=?, price=?, availability=? WHERE id=?";

        int result = jdbc.update(sql, name, price, availability, id);

        System.out.println(result > 0 ? "Food Updated Successfully" : "Food Not Found");
    }

    static void deleteFood() {

        System.out.print("Enter Food ID: ");
        int id = sc.nextInt();

        String sql = "DELETE FROM menu WHERE id=?";

        int result = jdbc.update(sql, id);

        System.out.println(result > 0 ? "Food Deleted Successfully" : "Food Not Found");
    }
}