public class DVD extends LibraryItem {
    private final int durationMinutes;

    public DVD(int catalogueId, String title, int durationMinutes) {
        super(catalogueId, title, "DVD", 1.00);
        this.durationMinutes = durationMinutes;
    }

    @Override
    public String getExtraDetail() {
        return "Duration: " + durationMinutes + " minutes";
    }
}
