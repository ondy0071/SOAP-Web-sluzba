package utb.fai.soapservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import utb.fai.soapservice.Model.AuthorPersistent;
import utb.fai.soapservice.Model.BookPersistent;
import utb.fai.soapservice.Repository.AuthorRepository;
import utb.fai.soapservice.Repository.BookRepository;

@Service
public class LibraryService {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    public AuthorPersistent getAuthor(long authorId) {
        return authorRepository.findById(authorId)
                .orElseThrow(() -> new IllegalArgumentException("Author not found"));
    }

    public BookPersistent getBook(long bookId) {
        return bookRepository.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Book not found"));
    }

    public AuthorPersistent createAuthor(AuthorPersistent author) {
        if (author == null) {
            throw new IllegalArgumentException("Author is missing");
        }
        if (author.getName() == null || author.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Name is empty");
        }
        if (author.getName().trim().contains(" ")) {
            throw new IllegalArgumentException("Name must be one word");
        }
        if (author.getSurname() == null || author.getSurname().trim().isEmpty()) {
            throw new IllegalArgumentException("Surname is empty");
        }
        if (author.getSurname().trim().contains(" ")) {
            throw new IllegalArgumentException("Surname must be one word");
        }

        AuthorPersistent newAuthor = new AuthorPersistent();
        newAuthor.setName(author.getName().trim());
        newAuthor.setSurname(author.getSurname().trim());
        return authorRepository.save(newAuthor);
    }

    public void deleteAuthor(long authorId) {
        AuthorPersistent author = getAuthor(authorId);
        authorRepository.delete(author);
    }

    public BookPersistent createBook(BookPersistent book, long authorId) {
        if (book == null) {
            throw new IllegalArgumentException("Book is missing");
        }
        if (book.getTitle() == null || book.getTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("Title is empty");
        }

        AuthorPersistent author = getAuthor(authorId);

        BookPersistent newBook = new BookPersistent();
        newBook.setTitle(book.getTitle().trim());
        newBook.setAuthor(author);
        return bookRepository.save(newBook);
    }

    public BookPersistent updateBook(long bookId, BookPersistent book, long authorId) {
        if (book == null) {
            throw new IllegalArgumentException("Book is missing");
        }
        if (book.getTitle() == null || book.getTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("Title is empty");
        }

        BookPersistent existingBook = getBook(bookId);
        AuthorPersistent author = getAuthor(authorId);

        existingBook.setTitle(book.getTitle().trim());
        existingBook.setAuthor(author);
        return bookRepository.save(existingBook);
    }

    public void deleteBook(long bookId) {
        BookPersistent book = getBook(bookId);
        bookRepository.delete(book);
    }
}