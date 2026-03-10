



public class InformationEntry1 implements InformationEntry {



    // Fields
    private String content;
    private String author;
    private String timestamp;

    // Constructor
    public InformationEntry1(String content, String author, String timestamp) {
        this.content = content;
        this.author = author;
        this.timestamp = timestamp;
    }

    // Kernel Methods
    @Override
    public void updateContent(String newContent) {
        this.content = newContent;
    }

    // Secondary Methods
    @Override
    public String getContent() {
        return this.content;
    }

    @Override
    public String getAuthor() {
        return this.author;
    }

    @Override
    public String getTimestamp() {
        return this.timestamp;
    }

    // Main method demonstrating usage
    public static void main(String[] args) {

        InformationEntry post =
            new InformationEntry1(
                "Community meeting at 6pm",
                "Harley",
                "2026-02-24"
            );

        System.out.println("Original Content: " + post.getContent());

        post.updateContent("Community meeting moved to 7pm");

        System.out.println("Updated Content: " + post.getContent());
        System.out.println("Author: " + post.getAuthor());
        System.out.println("Timestamp: " + post.getTimestamp());

    }
}
