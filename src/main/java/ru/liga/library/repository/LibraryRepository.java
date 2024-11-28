package ru.liga.library.repository;

import ru.liga.library.model.AudioBook;

import java.util.List;

public interface LibraryRepository {

    List<AudioBook> findAll();
}
