public class Library {
    private final LibraryItem[] items = new LibraryItem[10];
    private int itemCount = 0;

    private final Member[] members = new Member[10];
    private int memberCount = 0;

    public boolean hasItemSpace() {
        return itemCount < items.length;
    }

    public boolean hasMemberSpace() {
        return memberCount < members.length;
    }

    public boolean addItem(LibraryItem item) {
        if (item == null || item.getCatalogueId() <= 0 || item.getTitle().isBlank()) {
            System.out.println("Invalid item details");
            return false;
        }
        if (!hasItemSpace()) {
            System.out.println("Catalogue is full");
            return false;
        }
        if (findItem(item.getCatalogueId()) != null) {
            System.out.println("Item ID " + item.getCatalogueId() + " already exists");
            return false;
        }
        items[itemCount++] = item;
        return true;
    }

    public boolean registerMember(Member member) {
        if (member == null || member.getMembershipId() <= 0 || member.getName().isBlank()) {
            System.out.println("Invalid member details");
            return false;
        }
        if (!hasMemberSpace()) {
            System.out.println("Member register is full");
            return false;
        }
        if (findMember(member.getMembershipId()) != null) {
            System.out.println("Member ID " + member.getMembershipId() + " already exists");
            return false;
        }
        members[memberCount++] = member;
        return true;
    }

    public LibraryItem findItem(int id) {
        for (int i = 0; i < itemCount; i++) {
            if (items[i].getCatalogueId() == id) {
                return items[i];
            }
        }
        return null;
    }

    public Member findMember(int id) {
        for (int i = 0; i < memberCount; i++) {
            if (members[i].getMembershipId() == id) {
                return members[i];
            }
        }
        return null;
    }

    public boolean borrowItem(int memberId, int itemId) {
        Member member = findMember(memberId);
        if (member == null) {
            System.out.println("Member ID " + memberId + " not found");
            return false;
        }
        LibraryItem item = findItem(itemId);
        if (item == null) {
            System.out.println("Item ID " + itemId + " not found");
            return false;
        }
        if (!item.isAvailable()) {
            System.out.println("Item ID " + itemId + " is already borrowed by Member ID " + item.getBorrowerId());
            return false;
        }
        if (!member.canBorrow()) {
            System.out.println(member.getName() + " reached the borrowing limit "
                    + member.getHeldCount() + "/" + member.getBorrowingLimit());
            return false;
        }
        item.borrowBy(memberId);
        member.addBorrowed();
        return true;
    }

    public double returnItem(int memberId, int itemId, int daysLate) {
        if (daysLate < 0) {
            System.out.println("Late days cannot be negative");
            return -1;
        }
        Member member = findMember(memberId);
        if (member == null) {
            System.out.println("Member ID " + memberId + " not found");
            return -1;
        }
        LibraryItem item = findItem(itemId);
        if (item == null) {
            System.out.println("Item ID " + itemId + " not found");
            return -1;
        }
        if (item.isAvailable()) {
            System.out.println("Item ID " + itemId + " is not borrowed");
            return -1;
        }
        if (item.getBorrowerId() != memberId) {
            System.out.println("Item ID " + itemId + " is held by Member ID "
                    + item.getBorrowerId() + " not Member ID " + memberId);
            return -1;
        }
        double fee = item.calculateLateFee(daysLate);
        item.returnBy(memberId);
        member.removeBorrowed();
        return fee;
    }

    public void displayItems() {
        if (itemCount == 0) {
            System.out.println("No items in the library yet");
            return;
        }
        for (int i = 0; i < itemCount; i++) {
            System.out.println(items[i].getSummary());
        }
    }

    public void displayMembers() {
        if (memberCount == 0) {
            System.out.println("No members registered yet");
            return;
        }
        for (int i = 0; i < memberCount; i++) {
            System.out.println(members[i].getSummary());
        }
    }
}
