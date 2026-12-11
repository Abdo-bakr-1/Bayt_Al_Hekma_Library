public class Book extends LibraryItem {
    private final String author;

    public Book(int catalogueId, String title, String author) {
        super(catalogueId, title, "Book", 0.50);
        this.author = author == null ? "" : author.trim();
    }

    @Override
    public String getExtraDetail() {
        return "Author: " + author;
    }
}
