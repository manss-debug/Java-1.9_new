package domain;

public class Book {
    private Long id;
    private String title;
    private String binding;
    private String publisher;
    private Integer publicationYear;
    private String genre;
    private Long authorId;
    private Author author;

    public Book() { }

    public Book(Long id, String title, String binding, String publisher,
                Integer publicationYear, String genre, Long authorId, Author author) {
        this.id = id;
        this.title = title;
        this.binding = binding;
        this.publisher = publisher;
        this.publicationYear = publicationYear;
        this.genre = genre;
        this.authorId = authorId;
        this.author = author;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getBinding() { return binding; }
    public void setBinding(String binding) { this.binding = binding; }
    public String getPublisher() { return publisher; }
    public void setPublisher(String publisher) { this.publisher = publisher; }
    public Integer getPublicationYear() { return publicationYear; }
    public void setPublicationYear(Integer publicationYear) { this.publicationYear = publicationYear; }
    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }
    public Long getAuthorId() { return authorId; }
    public void setAuthorId(Long authorId) { this.authorId = authorId; }
    public Author getAuthor() { return author; }
    public void setAuthor(Author author) {
        this.author = author;
        this.authorId = author == null ? null : author.getId();
    }
}
