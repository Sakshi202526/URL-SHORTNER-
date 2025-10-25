import java.util.*;

public class urlshort {  
    private static final String BASE_URL = "https://short.ly/";
    private static final String CHAR_SET = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final int KEY_LENGTH = 6;

    private Map<String, String> urlMap; // short -> long
    private Random random;

    public urlshort() {
        urlMap = new HashMap<>();
        random = new Random();
    }

    
    private String generateKey() {
        StringBuilder key = new StringBuilder();
        for (int i = 0; i < KEY_LENGTH; i++) {
            key.append(CHAR_SET.charAt(random.nextInt(CHAR_SET.length())));
        }
        return key.toString();
    }

    
    public String shortenURL(String longURL) {
        String key = generateKey();
        while (urlMap.containsKey(key)) {
            key = generateKey(); 
        }
        urlMap.put(key, longURL);
        return BASE_URL + key;
    }

   
    public String getOriginalURL(String shortURL) {
        String key = shortURL.replace(BASE_URL, "");
        return urlMap.getOrDefault(key, "URL not found!");
    }

  
    public void displayAll() {
        System.out.println("\nStored URLs:");
        for (Map.Entry<String, String> entry : urlMap.entrySet()) {
            System.out.println(BASE_URL + entry.getKey() + " → " + entry.getValue());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        urlshort shortener = new urlshort();
        int choice;

        do {
            System.out.println("\n===== URL SHORTENER MENU =====");
            System.out.println("1. Shorten a new URL");
            System.out.println("2. Retrieve original URL");
            System.out.println("3. Display all URLs");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter long URL: ");
                    String longURL = sc.nextLine();
                    String shortURL = shortener.shortenURL(longURL);
                    System.out.println("Shortened URL: " + shortURL);
                    break;

                case 2:
                    System.out.print("Enter shortened URL: ");
                    String shortLink = sc.nextLine();
                    System.out.println("Original URL: " + shortener.getOriginalURL(shortLink));
                    break;

                case 3:
                    shortener.displayAll();
                    break;

                case 4:
                    System.out.println("Exiting... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 4);

        sc.close();
    }
}
