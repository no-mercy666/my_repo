public class Main {
    public static void main(String[] args) {
        Book[] works = new Book[] {
            new Audiobook("Мастер и Маргарита (аудио)", "М. Булгаков", 1967, 9.2, "И. Смоктуновский", 720, 192),
            new Film("Мастер и Маргарита (фильм)", "М. Булгаков", 1967, 8.3, "В. Бортко", 200, "16+"),
            new Musical("Мастер и Маргарита (мюзикл)", "М. Булгаков", 1967, 8.0, "Композитор N", 18, 160),
            new Audiobook(), new Film(), new Musical()
        };

        for (Book b : works) {
            System.out.println(b);
            System.out.println("Тип: " + b.getKind());
            System.out.println("Особенность: " + b.special());
            b.updateRating(b.getRating() + 0.1); // общая логика базового класса
            System.out.println("isClassic=" + b.isClassic() + ", newRating=" + b.getRating());
            System.out.println();
        }
        System.out.println("Создано объектов Book (всего): " + Book.getCounter()); // статический счётчик
    }
}