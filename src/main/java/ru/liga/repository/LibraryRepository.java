package ru.liga.repository;

import ru.liga.model.AudioBook;

import java.util.List;

public interface LibraryRepository {

    List<AudioBook> findAll();
}
