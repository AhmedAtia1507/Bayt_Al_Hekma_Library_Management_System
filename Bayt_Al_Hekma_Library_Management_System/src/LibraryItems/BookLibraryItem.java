package LibraryItems;

public class BookLibraryItem extends LibraryItem {
    public static final double DAILY_LATE_FEES = 0.5;

    private String author;

    public BookLibraryItem(int catalogId, String title, int borrowerMemberId, String author) {
        super(catalogId, title, borrowerMemberId);
        setAuthor(author);
    }

    public BookLibraryItem(int catalogId, String title, String author) {
        super(catalogId, title);
        setAuthor(author);
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        if ( author.isBlank() ) {
            return;
        }
        this.author = author;
    }

    @Override
    public String getItemType() {
        return "Book";
    }

    @Override
    public double getDailyLateFees() {
        return DAILY_LATE_FEES;
    }

    @Override
    public String getExtraDetail() {
        return ( "Author: " + this.author );
    }
}
