public class Movie {
    /*
     * Title
o Year of Release
o Genre (A movie can have up to three different genres)
o Running Time (in minutes)
o Production Company
o Budget
o Revenue
     */
    private String title;
    private int year;
    private final String[] genres = new String[3];
    private int time;
    private String company;
    private int budget;
    private int revenue;


    public Movie(int budget, String company, int revenue, int time, String title, int year) {
        this.budget = budget;
        this.company = company;
        this.revenue = revenue;
        this.time = time;
        this.title = title;
        this.year = year;
    }

    public Movie() {
    }
    

    public void setTitle(String title) {
        this.title = title;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setGenre1(String genres) {
        this.genres[0] = genres;
    }
    public void setGenre2(String genres) {
        this.genres[1]= genres;
    }
    public void setGenre3(String genres) {
        this.genres[2] = genres;
    }
    public void setTime(int time) {
        this.time = time;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public void setBudget(int budget) {
        this.budget = budget;
    }

    public void setRevenue(int revenue) {
        this.revenue = revenue;
    }

    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }

    public String[] getGenres() {
        return genres;
    }

    public int getTime() {
        return time;
    }

    public String getCompany() {
        return company;
    }

    public int getBudget() {
        return budget;
    }

    public int getRevenue() {
        return revenue;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Movie{");
        sb.append("title=").append(title);
        sb.append(", year=").append(year);
        sb.append(", genres=").append(genres);
        sb.append(", time=").append(time);
        sb.append(", company=").append(company);
        sb.append(", budget=").append(budget);
        sb.append(", revenue=").append(revenue);
        sb.append('}');
        return sb.toString();
    }

    
}
