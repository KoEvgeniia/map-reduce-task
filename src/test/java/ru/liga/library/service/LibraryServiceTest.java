package ru.liga.library.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.liga.library.model.AudioBook;
import ru.liga.library.model.Author;
import ru.liga.library.repository.LibraryRepository;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class LibraryServiceTest {

    private LibraryRepository libraryRepository;
    private LibraryService libraryService;

    @BeforeEach
    void setUp() {
        libraryRepository = mock(LibraryRepository.class);
        libraryService = new LibraryService(libraryRepository);
    }

    @Test
    void calculateAverageRatingForLongBooks_ShouldReturnAverageRatingForBooksLongerThan600Minutes() {
        List<AudioBook> books = List.of(
                new AudioBook("Book1", new Author(1L, "John", "Doe", LocalDate.of(1980, 5, 12)), Duration.ofMinutes(700), "Fantasy", BigDecimal.valueOf(4.5)),
                new AudioBook("Book2", new Author(2L, "Jane", "Smith", LocalDate.of(1990, 7, 25)), Duration.ofMinutes(800), "Science Fiction", BigDecimal.valueOf(4.8)),
                new AudioBook("Book3", new Author(3L, "George", "Johnson", LocalDate.of(1975, 2, 19)), Duration.ofMinutes(500), "Biography", BigDecimal.valueOf(4.2)),
                new AudioBook("Book4", new Author(4L, "Emma", "Brown", LocalDate.of(1985, 8, 30)), Duration.ofMinutes(450), "History", BigDecimal.valueOf(4.7)),
                new AudioBook("Book5", new Author(5L, "Michael", "Davis", LocalDate.of(1983, 11, 5)), Duration.ofMinutes(120), "Science Fiction", BigDecimal.valueOf(4.9)),
                new AudioBook("Book6", new Author(6L, "Olivia", "Miller", LocalDate.of(2000, 3, 13)), Duration.ofMinutes(700), "Fantasy", BigDecimal.valueOf(4.3)),
                new AudioBook("Book7", new Author(7L, "James", "Wilson", LocalDate.of(1995, 10, 15)), Duration.ofMinutes(120), "Biography", BigDecimal.valueOf(4.6)),
                new AudioBook("Book8", new Author(8L, "Sophia", "Taylor", LocalDate.of(1992, 1, 10)), Duration.ofMinutes(650), "Fantasy", BigDecimal.valueOf(5.0)),
                new AudioBook("Book9", new Author(9L, "Liam", "Martinez", LocalDate.of(1994, 6, 18)), Duration.ofMinutes(900), "Science Fiction", BigDecimal.valueOf(4.4)),
                new AudioBook("Book10", new Author(10L, "Isabella", "Harris", LocalDate.of(1988, 4, 2)), Duration.ofMinutes(1000), "History", BigDecimal.valueOf(4.6))
        );
        when(libraryRepository.findAll()).thenReturn(books);

        BigDecimal averageRating = libraryService.calculateAverageRatingForLongBooks(600);
        BigDecimal expectedAverageRating = BigDecimal.valueOf(4.60).setScale(2, RoundingMode.HALF_UP);

        assertThat(averageRating).isEqualTo(expectedAverageRating);
        verify(libraryRepository, times(1)).findAll();
    }

    @Test
    void calculateAverageRatingForLongBooks_ShouldReturnZero_WhenNoBooksMatchCriteria() {
        List<AudioBook> books = List.of(
                new AudioBook("Book1", new Author(1L, "John", "Doe", LocalDate.of(1980, 5, 12)), Duration.ofMinutes(300), "Fantasy", BigDecimal.valueOf(4.5)),
                new AudioBook("Book2", new Author(2L, "Jane", "Smith", LocalDate.of(1990, 7, 25)), Duration.ofMinutes(200), "Science Fiction", BigDecimal.valueOf(4.8)),
                new AudioBook("Book3", new Author(3L, "George", "Johnson", LocalDate.of(1975, 2, 19)), Duration.ofMinutes(400), "Biography", BigDecimal.valueOf(4.2)),
                new AudioBook("Book4", new Author(4L, "Emma", "Brown", LocalDate.of(1985, 8, 30)), Duration.ofMinutes(350), "History", BigDecimal.valueOf(4.7))
        );
        when(libraryRepository.findAll()).thenReturn(books);

        BigDecimal averageRating = libraryService.calculateAverageRatingForLongBooks(600);

        assertThat(averageRating).isEqualTo(BigDecimal.ZERO);
        verify(libraryRepository, times(1)).findAll();
    }
}