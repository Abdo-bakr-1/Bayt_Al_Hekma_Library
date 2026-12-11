public abstract class LibraryItem {
    private final int catalogueId;
    private final String title;
    private final String typeName;
    private final double dailyLateFee;
    private int borrowerId;

    public LibraryItem(int catalogueId, String title, String typeName, double dailyLateFee) {
        this.catalogueId = catalogueId;
        this.title = title == null ? "" : title.trim();
        this.typeName = typeName;
        this.dailyLateFee = dailyLateFee;
        this.borrowerId = 0;
    }

    public int getCatalogueId() {
        return catalogueId;
    }

    public String getTitle() {
        return title;
    }

    public int getBorrowerId() {
        return borrowerId;
    }

    public boolean isAvailable() {
        return borrowerId == 0;
    }

    public boolean borrowBy(int memberId) {
        if (memberId <= 0 || !isAvailable()) {
            return false;
        }
        borrowerId = memberId;
        return true;
    }

    public boolean returnBy(int memberId) {
        if (memberId <= 0 || borrowerId != memberId) {
            return false;
        }
        borrowerId = 0;
        return true;
    }

    public double calculateLateFee(int daysLate) {
        if (daysLate <= 0) {
            return 0.0;
        }
        return dailyLateFee * daysLate;
    }

    public abstract String getExtraDetail();

    public String getSummary() {
        String status = isAvailable() ? "Available" : "Borrowed by Member ID: " + borrowerId;
        return typeName + " | ID: " + catalogueId + " | Title: " + title
                + " | " + getExtraDetail() + " | " + status;
    }
}
