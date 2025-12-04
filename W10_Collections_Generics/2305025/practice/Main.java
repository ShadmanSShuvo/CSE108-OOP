import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        List<Movie> movieList = new ArrayList<>();
        
        // Read movies from file
        try {
            BufferedReader br = new BufferedReader(new FileReader("movies.txt"));
            while (true) {
                String line = br.readLine();
                if (line == null) {
                    break;
                }
                String[] values = line.split(",");
                if (values.length != 9) {
                    System.out.println("Skipping malformed line: " + line);
                    continue;
                }
                Movie temp = new Movie();
                try {
                    temp.setTitle(values[0]);
                    temp.setYear(Integer.parseInt(values[1]));
                    temp.setGenre1(values[2]);
                    temp.setGenre2(values[3]);
                    temp.setGenre3(values[4]);
                    temp.setTime(Integer.parseInt(values[5]));
                    temp.setCompany(values[6]);
                    temp.setBudget(Integer.parseInt(values[7]));
                    temp.setRevenue(Integer.parseInt(values[8]));
                    movieList.add(temp);
                } catch (NumberFormatException e) {
                    System.out.println("Skipping line with invalid number format: " + line);
                }
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        // Print all movies
        for (Movie s : movieList) {
            System.out.println(s);
        }

        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\nEnter Option:");
            System.out.println("1) Search By Movie Title");
            System.out.println("2) Search By Release Year");
            System.out.println("3) Search By Genre");
            System.out.println("4) Search By Production Company");
            System.out.println("5) Search By Running Time");
            System.out.println("6) List of Top 10 Movies");
            System.out.println("7) List of Production Companies and the Count of their Produced Movies");
            System.out.println("8) Exit");
            
            int choice;
            try {
                choice = sc.nextInt();
            } catch (Exception e) {
                System.out.println("Invalid option. Please choose between 1 and 8.");
                sc.nextLine(); // Clear invalid input
                continue;
            }

            switch (choice) {
                case 1:
                    sc.nextLine(); // Clear the newline
                    String s = sc.nextLine();
                    boolean found = false;
                    for (Movie t : movieList) {
                        if (t.getTitle().equalsIgnoreCase(s)) {
                            System.out.println(t);
                            found = true;
                        }
                    }
                    if (!found) {
                        System.out.println("No such movie with this name");
                    }
                    break;

                case 2:
                    int year = sc.nextInt();
                    found = false;
                    for (Movie t : movieList) {
                        if (t.getYear() == year) {
                            System.out.println(t);
                            found = true;
                        }
                    }
                    if (!found) {
                        System.out.println("No such movie with this release year");
                    }
                    break;

                case 3:
                    sc.nextLine(); // Clear the newline
                    s = sc.nextLine();
                    found = false;
                    for (Movie t : movieList) {
                        if ((t.getGenres()[0] != null && t.getGenres()[0].equals(s)) ||
                            (t.getGenres()[1] != null && t.getGenres()[1].equals(s)) ||
                            (t.getGenres()[2] != null && t.getGenres()[2].equals(s))) {
                            System.out.println(t);
                            found = true;
                        }
                    }
                    if (!found) {
                        System.out.println("No such movie with this genre");
                    }
                    break;

                case 4:
                    sc.nextLine(); // Clear the newline
                    s = sc.nextLine();
                    found = false;
                    for (Movie t : movieList) {
                        if (t.getCompany().equalsIgnoreCase(s)) {
                            System.out.println(t);
                            found = true;
                        }
                    }
                    if (!found) {
                        System.out.println("No such movie with this production company");
                    }
                    break;

                case 5:
                    System.out.println("Enter minimum running time:");
                    int minTime = sc.nextInt();
                    System.out.println("Enter maximum running time:");
                    int maxTime = sc.nextInt();
                    found = false;
                    for (Movie t : movieList) {
                        if (t.getTime() >= minTime && t.getTime() <= maxTime) {
                            System.out.println(t);
                            found = true;
                        }
                    }
                    if (!found) {
                        System.out.println("No such movie with this running time range");
                    }
                    break;

                case 6:
                    List<Movie> copyList = new ArrayList<>(movieList);
                    copyList.sort((m1, m2) -> Integer.compare(m2.getRevenue() - m2.getBudget(), m1.getRevenue() - m1.getBudget()));
                    for (int i = 0; i < Math.min(10, copyList.size()); i++) {
                        System.out.println(copyList.get(i));
                    }
                    break;

                case 7:
                    Map<String, Integer> pCount = new HashMap<>();
                    for (Movie m : movieList) {
                        String strCom = m.getCompany();
                        pCount.put(strCom, pCount.getOrDefault(strCom, 0) + 1);
                    }
                    for (Map.Entry<String, Integer> entry : pCount.entrySet()) {
                        System.out.println(entry.getKey() + ": " + entry.getValue() + " movie(s)");
                    }
                    break;

                case 8:
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid option. Please choose between 1 and 8.");
                    break;
            }
        }
    }
}