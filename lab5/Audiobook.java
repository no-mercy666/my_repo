public class Audiobook extends Book {
    private String narrator;
    private int lengthMinutes;
    private int bitrateKbps;

    public Audiobook() { this("Аудиокнига", "Автор", 2020, 0.0, "Диктор", 300, 128); }
    public Audiobook(String title, String author, int year, double rating,
                     String narrator, int lengthMinutes, int bitrateKbps) {
        super(title, author, year, rating);
        setNarrator(narrator); setLengthMinutes(lengthMinutes); setBitrateKbps(bitrateKbps);
    }

    public String getNarrator() { return narrator; }
    public void setNarrator(String narrator) { this.narrator = (narrator == null || narrator.isBlank()) ? "Диктор" : narrator; }
    public int getLengthMinutes() { return lengthMinutes; }
    public void setLengthMinutes(int lengthMinutes) { this.lengthMinutes = Math.max(0, lengthMinutes); }
    public int getBitrateKbps() { return bitrateKbps; }
    public void setBitrateKbps(int bitrateKbps) { this.bitrateKbps = Math.max(32, bitrateKbps); }

    @Override public String getKind() { return "Аудиокнига"; }
    @Override public String special() { return "Читает " + narrator + ", длительность " + lengthMinutes + " мин"; }

    @Override public String toString() {
        return super.toString() + String.format(", narrator='%s', length=%d, bitrate=%dkbps", narrator, lengthMinutes, bitrateKbps);
    }
}