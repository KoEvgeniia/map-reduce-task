package ru.liga.library.repository;

import ru.liga.library.model.AudioBook;

import java.util.ArrayList;
import java.util.List;

public class LibraryRepositoryImpl implements LibraryRepository {

    private final List<AudioBook> db;

    public LibraryRepositoryImpl(List<AudioBook> db) {
        this.db = db;
    }

    @Override
    public List<AudioBook> findAll() {
        return new ArrayList<>(db);
    }
}
