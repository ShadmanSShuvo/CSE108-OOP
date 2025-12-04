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
        
        try{    
            BufferedReader br = new BufferedReader(new FileReader("movies.txt"));
            while (true) {
                Movie temp = new Movie();
                String line = br.readLine();
                if (line == null) {
                    break;
                }
                String[] values = line.split(",");
                int indx = 0;
                for (String value : values) {

                    switch (indx) {
                        case 0:
                            temp.setTitle(value);
                            break;
                        case 1:
                            temp.setYear(Integer.parseInt(value));
                            break;
                        case 2:
                            temp.setGenre1(value);
                            break;

                        case 3:
                            temp.setGenre2(value);
                            break;
                        case 4:
                            temp.setGenre3(value);
                            break;
                        case 5:
                            temp.setTime(Integer.parseInt(value));
                            break;
                        case 6:
                            temp.setCompany(value);
                            break;
                        case 7:
                            temp.setBudget(Integer.parseInt(value));
                            break;
                        case 8:
                            temp.setRevenue(Integer.parseInt(value));
                            break;
                        default:
                            throw new AssertionError();
                    }
                    indx++;

                }
                movieList.add(temp);
                System.out.println();
            }
            br.close();
        } catch(IOException e){
            System.out.println(e.getMessage());
        }
        Scanner sc = new Scanner(System.in);
        for (Movie s : movieList) {
            System.out.println(s);
        }
        /*
         *  1) Search By Movie Title
            2) Search By Release Year
            3) Search By Genre
            4) Search By Production Company
            5) Search By Running Time
            6) List of Top 10 Movies
            7) List of Production Companies and the Count of their Produced Movies
            8) Exit
         */

       
        while (true) {
            System.out.println("Enter Option:");
            System.out.println("1) Search By Movie Title");
            System.out.println("2) Search By Release Year");
            System.out.println("3) Search By Genre");
            System.out.println("4) Search By Production Company");
            System.out.println("5) Search By Running Time");
            System.out.println("6) List of Top 10 Movies");
            System.out.println("7) List of Production Companies and the Count of their Produced Movies");
            System.out.println("8) Exit");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    String s = sc.nextLine();
                    int searchIndex = -1;
                    for (int i = 0; i < movieList.size(); i++) {
                        Movie t = movieList.get(i);
                        if (t.getTitle().equals(s)) {
                            searchIndex = i;
                        }
                    }
                    
                    if (searchIndex != -1) {
                        System.out.println(movieList.get(searchIndex));
                    }
                    break;
                case 2:
                    int tmp = sc.nextInt();
                    searchIndex = -1;
                    for (int i = 0; i < movieList.size(); i++) {
                        Movie t = movieList.get(i);
                        if (t.getYear()==tmp) {
                            searchIndex = i;
                            System.out.println(movieList.get(searchIndex));
                        }
                    }
                    
                    
                    break;
                case 3:
                    s = sc.nextLine();
                    searchIndex = -1;
                    for (int i = 0; i < movieList.size(); i++) {
                        Movie t = movieList.get(i);
                        if (t.getGenres()[0].equals(s) || t.getGenres()[1].equals(s)|| t.getGenres()[2].equals(s)) {
                            searchIndex = i;
                            System.out.println(movieList.get(searchIndex));
                        }
                    }
                    
                    

                    break;
                case 4:
                    s = sc.nextLine();
                    searchIndex = -1;
                    for (int i = 0; i < movieList.size(); i++) {
                        Movie t = movieList.get(i);
                        if (t.getCompany().equals(s)) {
                            searchIndex = i;
                            System.out.println(movieList.get(searchIndex));
                        }
                    }
                    
                    

                    break;
                case 5:
                    tmp = sc.nextInt();
                    searchIndex = -1;
                    for (int i = 0; i < movieList.size(); i++) {
                        Movie t = movieList.get(i);
                        if (t.getTime()==tmp) {
                            searchIndex = i;
                            System.out.println(movieList.get(searchIndex));
                        }
                    }
                    break;
                case 6:
                    List<Movie> copyList = new ArrayList<>();
                    copyList = movieList;
                    
                    copyList.sort((m1, m2) -> Integer.compare(m2.getRevenue(), m1.getRevenue()));
                    for(int i=0; i<10; i++){
                        System.out.println(copyList.get(i));
                    }
                    break;
                case 7:
                    Map<String, Integer> pCount = new HashMap<>();
                    for(Movie m: movieList){
                        String strCom = m.getCompany();
                        pCount.put(strCom, pCount.getOrDefault(m, 0)+1);
                    }

                    for(Map.Entry<String, Integer> entry: pCount.entrySet()){
                        System.out.println(entry.getKey() + ": " + entry.getValue() + ": movie(s)");
                    }
                    break;
                case 8:

                    break;

                default:

                    break;
            }
        }
        

    }
}
