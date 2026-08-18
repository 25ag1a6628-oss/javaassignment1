
abstract class LibraryItem {

    protected String title;
    protected int itemId;
    protected boolean isIssued;

    public LibraryItem(String title, int itemId) {
        this.title = title;
        this.itemId = itemId;
        this.isIssued = false;
    }

    // Abstract method
    public abstract int calculateFine(int daysLate);

    // Concrete method
    public void displayInfo() {
        System.out.println("Title : " + title);
        System.out.println("Item ID : " + itemId);
        System.out.println("Issued : " + isIssued);
    }

    // Getters
    public String getTitle() {
        return title;
    }

    public int getItemId() {
        return itemId;
    }

    public boolean isIssued() {
        return isIssued;
    }

    // Setters
    public void setTitle(String title) {
        this.title = title;
    }

    public void setItemId(int itemId) {
        this.itemId = itemId;
    }

    public void setIssued(boolean issued) {
        isIssued = issued;
    }
}


// Interface
interface Issuable {

    void issueItem();

    void returnItem();
}


// Book class
class Book extends LibraryItem implements Issuable {

    private String author;

    public Book(String title, int itemId, String author) {
        super(title, itemId);
        this.author = author;
    }

    @Override
    public int calculateFine(int daysLate) {
        return daysLate * 5;
    }

    @Override
    public void issueItem() {
        if (!isIssued) {
            isIssued = true;
            System.out.println(title + " issued.");
        } else {
            System.out.println(title + " is already issued.");
        }
    }

    @Override
    public void returnItem() {
        isIssued = false;
        System.out.println(title + " returned.");
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    @Override
    public String toString() {
        return "Item : " + title
                + " (Book)"
                + " | ID : " + itemId
                + " | Author : " + author;
    }
}


// Magazine class
class Magazine extends LibraryItem implements Issuable {

    private int issueNumber;

    public Magazine(String title, int itemId, int issueNumber) {
        super(title, itemId);
        this.issueNumber = issueNumber;
    }

    @Override
    public int calculateFine(int daysLate) {
        return daysLate * 2;
    }

    @Override
    public void issueItem() {
        if (!isIssued) {
            isIssued = true;
            System.out.println(title + " issued.");
        } else {
            System.out.println(title + " is already issued.");
        }
    }

    @Override
    public void returnItem() {
        isIssued = false;
        System.out.println(title + " returned.");
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    public void setIssueNumber(int issueNumber) {
        this.issueNumber = issueNumber;
    }

    @Override
    public String toString() {
        return "Item : " + title
                + " (Magazine)"
                + " | ID : " + itemId
                + " | Issue No : " + issueNumber;
    }
}


// Main class
public class LibraryManagementSystem {

    public static void main(String[] args) {

        // Create 2 books
        Book book1 = new Book(
                "Java Programming",
                101,
                "Herbert Schildt"
        );

        Book book2 = new Book(
                "Clean Code",
                102,
                "Robert C. Martin"
        );

        // Create 2 magazines
        Magazine magazine1 = new Magazine(
                "National Geographic",
                201,
                150
        );

        Magazine magazine2 = new Magazine(
                "Time Magazine",
                202,
                75
        );

        // Issue all items
        book1.issueItem();
        book2.issueItem();
        magazine1.issueItem();
        magazine2.issueItem();

        System.out.println();

        // Return items
        book1.returnItem();
        book2.returnItem();
        magazine1.returnItem();
        magazine2.returnItem();

        System.out.println("\n----- Library Fine Report -----");

        // Runtime polymorphism
        LibraryItem[] items = {
                book1,
                magazine1,
                book2,
                magazine2
        };

        int[] lateDays = {4, 4, 2, 2};

        for (int i = 0; i < items.length; i++) {

            int fine = items[i].calculateFine(lateDays[i]);

            System.out.println(
                    "Item : " + items[i].getTitle()
                    + " | " + items[i].getClass().getSimpleName()
                    + " | Fine for "
                    + lateDays[i]
                    + " days late : Rs. "
                    + fine
            );
        }

        System.out.println("\n----- Item Details -----");

        for (LibraryItem item : items) {
            System.out.println(item);
        }
    }
}