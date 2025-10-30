public abstract class Book {
    private String title;
    private String author;
    private int year;
    private double rating; // 0..10
    private static int counter = 0;

    public Book() { this("Без названия", "Неизвестный автор", 2000, 0.0); }
    public Book(String title, String author, int year, double rating) {
        setTitle(title); setAuthor(author); setYear(year); setRating(rating);
        counter++;
    }

    public abstract String getKind();
    public abstract String special();

    public void updateRating(double newRating) { setRating(newRating); }
    public boolean isClassic() { return year < 1970; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = (title == null || title.isBlank()) ? "Без названия" : title; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = (author == null || author.isBlank()) ? "Неизвестный автор" : author; }
    public int getYear() { return year; }
    public void setYear(int year) { this.year = Math.max(0, year); }
    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = Math.max(0.0, Math.min(10.0, rating)); }

    public static int getCounter() { return counter; }

    @Override
    public String toString() {
        return String.format("%s{title='%s', author='%s', year=%d, rating=%.1f}",
                getClass().getSimpleName(), title, author, year, rating);
    }
}