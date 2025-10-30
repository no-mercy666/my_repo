public class Musical extends Book {
    private String composer;
    private int songsCount;
    private int durationMinutes;

    public Musical() { this("Мюзикл по книге", "Автор", 2018, 0.0, "Композитор", 12, 140); }
    public Musical(String title, String author, int year, double rating,
                   String composer, int songsCount, int durationMinutes) {
        super(title, author, year, rating);
        setComposer(composer); setSongsCount(songsCount); setDurationMinutes(durationMinutes);
    }

    public String getComposer() { return composer; }
    public void setComposer(String composer) { this.composer = (composer == null || composer.isBlank()) ? "Композитор" : composer; }
    public int getSongsCount() { return songsCount; }
    public void setSongsCount(int songsCount) { this.songsCount = Math.max(0, songsCount); }
    public int getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(int durationMinutes) { this.durationMinutes = Math.max(1, durationMinutes); }

    @Override public String getKind() { return "Мюзикл"; }
    @Override public String special() { return "Постановка: " + composer + ", номеров: " + songsCount + ", " + durationMinutes + " мин"; }

    @Override public String toString() {
        return super.toString() + String.format(", composer='%s', songs=%d, duration=%d", composer, songsCount, durationMinutes);
    }
}