package domain;

/**
 * Класс для данных книги
 */
public class Book {
    private Long id;
    private String title;
    private String binding;
    private String publisher;
    private Integer publicationYear;
    private String genre;
    private Long idAuthor;
    private Author author;

    public Book() {
    }

    public Book(String title, String binding, String publisher,
                Integer publicationYear, String genre, Author author) {
        this.title = title;
        this.binding = binding;
        this.publisher = publisher;
        this.publicationYear = publicationYear;
        this.genre = genre;
        this.author = author;
        if (author != null) {
            this.idAuthor = author.getId();
        }
    }

    public Book(Long id, String title, String binding, String publisher,
                Integer publicationYear, String genre, Long idAuthor, Author author) {
        this.id = id;
        this.title = title;
        this.binding = binding;
        this.publisher = publisher;
        this.publicationYear = publicationYear;
        this.genre = genre;
        this.idAuthor = idAuthor;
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
    public Long getIdAuthor() { return idAuthor; }
    public void setIdAuthor(Long idAuthor) { this.idAuthor = idAuthor; }
    public Author getAuthorObject() { return author; }
    public void setAuthorObject(Author author) {
        this.author = author;
        this.idAuthor = author == null ? null : author.getId();
    }
    public String getAuthor() { return author == null ? null : author.getFullName(); }

    @Override
    public String toString() {
        return "Book {" +
                "Id = " + id +
                ", title = " + title +
                ", binding = " + binding +
                ", publisher = " + publisher +
                ", publicationYear = " + publicationYear +
                ", genre = " + genre +
                ", author = " + getAuthor() +
                "}";
    }
}
