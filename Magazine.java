class Magazine extends Item {
    private int issueNumber;

    public Magazine(String title, int issueNumber) {
        super(title);
        this.issueNumber = issueNumber;
    }

    @Override
    void displayInfo() {
        System.out.println("Magazine: " + getTitle() + ", Issue: " + issueNumber);
    }
}
