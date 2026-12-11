public class Member {
    private final int membershipId;
    private final String name;
    private final String typeName;
    private final int borrowingLimit;
    private int heldCount;

    public Member(int membershipId, String name, String typeName, int borrowingLimit) {
        this.membershipId = membershipId;
        this.name = name == null ? "" : name.trim();
        this.typeName = typeName;
        this.borrowingLimit = borrowingLimit;
        this.heldCount = 0;
    }

    public int getMembershipId() {
        return membershipId;
    }

    public String getName() {
        return name;
    }

    public int getBorrowingLimit() {
        return borrowingLimit;
    }

    public int getHeldCount() {
        return heldCount;
    }

    public boolean canBorrow() {
        return heldCount < borrowingLimit;
    }

    public void addBorrowed() {
        if (canBorrow()) {
            heldCount++;
        }
    }

    public void removeBorrowed() {
        if (heldCount > 0) {
            heldCount--;
        }
    }

    public String getExtraDetail() {
        return "";
    }

    public String getSummary() {
        String extra = getExtraDetail();
        String detail = extra.isEmpty() ? "" : " | " + extra;
        return typeName + " | ID: " + membershipId + " | Name: " + name
                + detail + " | Held: " + heldCount + "/" + borrowingLimit;
    }
}
