package ru.liga.library.service;

import ru.liga.library.repository.LibraryRepository;

import java.math.BigDecimal;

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
        return BigDecimal.ZERO;
    }
}
