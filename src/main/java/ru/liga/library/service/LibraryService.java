package ru.liga.library.service;

import ru.liga.library.model.AudioBook;
import ru.liga.library.repository.LibraryRepository;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

public class LibraryService {

    private final LibraryRepository libraryRepository;


    public LibraryService(LibraryRepository libraryRepository) {
        this.libraryRepository = libraryRepository;
    }


    /**
     * Вычисляет средний рейтинг аудиокниг с продолжительностью более заданного количества минут.
     *
     * @param minDurationMinutes Минимальная продолжительность аудиокниги в минутах.
     * @return Средний рейтинг аудиокниг с продолжительностью более заданного количества минут.
     */
    public BigDecimal calculateAverageRatingForLongBooks(long minDurationMinutes) {
        List<AudioBook> audioBooks = libraryRepository.findAll();
        BigDecimal allLongBooksDuration = audioBooks.stream()
                .filter(book -> book.getDuration().toMinutes() >= minDurationMinutes)
                .map(AudioBook::getRating)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        long allLongBooksCnt = audioBooks.stream()
                .map(AudioBook::getDuration)
                .filter(duration -> duration.toMinutes() >= minDurationMinutes)
                .count();
        if (allLongBooksCnt != 0 ) {
            return allLongBooksDuration.divide(BigDecimal.valueOf(allLongBooksCnt),2, RoundingMode.HALF_UP);
        }
        return BigDecimal.ZERO;
    }
}
