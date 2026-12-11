public class Magazine extends LibraryItem {
    private final int issueNumber;

    public Magazine(int catalogueId, String title, int issueNumber) {
        super(catalogueId, title, "Magazine", 0.25);
        this.issueNumber = issueNumber;
    }

    @Override
    public String getExtraDetail() {
        return "Issue: " + issueNumber;
    }
}
