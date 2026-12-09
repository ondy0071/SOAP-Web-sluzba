package utb.fai.soapservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import com.example.book_web_service.Author;
import com.example.book_web_service.Book;
import com.example.book_web_service.CreateAuthorRequest;
import com.example.book_web_service.CreateAuthorResponse;
import com.example.book_web_service.CreateBookRequest;
import com.example.book_web_service.CreateBookResponse;
import com.example.book_web_service.DeleteAuthorRequest;
import com.example.book_web_service.DeleteAuthorResponse;
import com.example.book_web_service.DeleteBookRequest;
import com.example.book_web_service.DeleteBookResponse;
import com.example.book_web_service.GetAuthorRequest;
import com.example.book_web_service.GetAuthorResponse;
import com.example.book_web_service.GetBookRequest;
import com.example.book_web_service.GetBookResponse;
import com.example.book_web_service.UpdateBookRequest;
import com.example.book_web_service.UpdateBookResponse;

import utb.fai.soapservice.Model.AuthorPersistent;
import utb.fai.soapservice.Model.BookPersistent;

@Endpoint
public class LibraryEndpoint {

    private static final String NAMESPACE_URI = "http://example.com/book-web-service";

    @Autowired
    private LibraryService libraryService;

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getBookRequest")
    @ResponsePayload
    public GetBookResponse getBook(@RequestPayload GetBookRequest request) {
        BookPersistent dbBook = libraryService.getBook(request.getBookId());

        Book soapBook = new Book();
        soapBook.setId(dbBook.getId());
        soapBook.setTitle(dbBook.getTitle());
        soapBook.setAuthorID(dbBook.getAuthor().getId());

        GetBookResponse response = new GetBookResponse();
        response.setBook(soapBook);
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "createBookRequest")
    @ResponsePayload
    public CreateBookResponse createBook(@RequestPayload CreateBookRequest request) {
        BookPersistent tempBook = new BookPersistent();
        tempBook.setTitle(request.getBook().getTitle());

        BookPersistent savedBook = libraryService.createBook(tempBook, request.getBook().getAuthorID());

        Book soapBook = new Book();
        soapBook.setId(savedBook.getId());
        soapBook.setTitle(savedBook.getTitle());
        soapBook.setAuthorID(savedBook.getAuthor().getId());

        CreateBookResponse response = new CreateBookResponse();
        response.setBook(soapBook);
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "updateBookRequest")
    @ResponsePayload
    public UpdateBookResponse updateBook(@RequestPayload UpdateBookRequest request) {
        BookPersistent tempBook = new BookPersistent();
        tempBook.setTitle(request.getBook().getTitle());

        BookPersistent updatedBook = libraryService.updateBook(
                request.getBookId(),
                tempBook,
                request.getBook().getAuthorID()
        );

        Book soapBook = new Book();
        soapBook.setId(updatedBook.getId());
        soapBook.setTitle(updatedBook.getTitle());
        soapBook.setAuthorID(updatedBook.getAuthor().getId());

        UpdateBookResponse response = new UpdateBookResponse();
        response.setBook(soapBook);
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "deleteBookRequest")
    @ResponsePayload
    public DeleteBookResponse deleteBook(@RequestPayload DeleteBookRequest request) {
        libraryService.deleteBook(request.getBookId());

        DeleteBookResponse response = new DeleteBookResponse();
        response.setMessage("Book deleted");
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getAuthorRequest")
    @ResponsePayload
    public GetAuthorResponse getAuthor(@RequestPayload GetAuthorRequest request) {
        AuthorPersistent dbAuthor = libraryService.getAuthor(request.getAuthorId());

        Author soapAuthor = new Author();
        soapAuthor.setId(dbAuthor.getId());
        soapAuthor.setName(dbAuthor.getName());
        soapAuthor.setSurname(dbAuthor.getSurname());

        GetAuthorResponse response = new GetAuthorResponse();
        response.setAuthor(soapAuthor);
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "createAuthorRequest")
    @ResponsePayload
    public CreateAuthorResponse createAuthor(@RequestPayload CreateAuthorRequest request) {
        AuthorPersistent tempAuthor = new AuthorPersistent();
        tempAuthor.setName(request.getAuthor().getName());
        tempAuthor.setSurname(request.getAuthor().getSurname());

        AuthorPersistent savedAuthor = libraryService.createAuthor(tempAuthor);

        Author soapAuthor = new Author();
        soapAuthor.setId(savedAuthor.getId());
        soapAuthor.setName(savedAuthor.getName());
        soapAuthor.setSurname(savedAuthor.getSurname());

        CreateAuthorResponse response = new CreateAuthorResponse();
        response.setAuthor(soapAuthor);
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "deleteAuthorRequest")
    @ResponsePayload
    public DeleteAuthorResponse deleteAuthor(@RequestPayload DeleteAuthorRequest request) {
        libraryService.deleteAuthor(request.getAuthorId());

        DeleteAuthorResponse response = new DeleteAuthorResponse();
        response.setMessage("Author deleted");
        return response;
    }
}