public class Film extends Book {
    private String director;
    private int durationMinutes;
    private String ageRating;

    public Film() { this("Фильм по книге", "Автор", 2015, 0.0, "Режиссёр", 120, "12+"); }
    public Film(String title, String author, int year, double rating,
                String director, int durationMinutes, String ageRating) {
        super(title, author, year, rating);
        setDirector(director); setDurationMinutes(durationMinutes); setAgeRating(ageRating);
    }

    public String getDirector() { return director; }
    public void setDirector(String director) { this.director = (director == null || director.isBlank()) ? "Режиссёр" : director; }
    public int getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(int durationMinutes) { this.durationMinutes = Math.max(1, durationMinutes); }
    public String getAgeRating() { return ageRating; }
    public void setAgeRating(String ageRating) { this.ageRating = (ageRating == null || ageRating.isBlank()) ? "0+" : ageRating; }

    @Override public String getKind() { return "Фильм"; }
    @Override public String special() { return "Экранизация, режиссёр: " + director + ", " + durationMinutes + " мин, " + ageRating; }

    @Override public String toString() {
        return super.toString() + String.format(", director='%s', duration=%d, age='%s'", director, durationMinutes, ageRating);
    }
}