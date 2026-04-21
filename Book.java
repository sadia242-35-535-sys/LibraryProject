class Book extends Item {
    private String author;

    public Book(String title, String author) {
        super(title);
        this.author = author;
    }

    @Override
    void displayInfo() {
        System.out.println("Book: " + getTitle() + ", Author: " + author);
    }
}
