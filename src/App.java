public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Java Environment Ready!");
        // Tests if the MySQL JDBC driver class is loaded properly
        Class.forName("com.mysql.cj.jdbc.Driver");
        System.out.println("MySQL Driver successfully loaded!");
    }
}