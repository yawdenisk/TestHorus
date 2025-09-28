package org.example;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

interface Cabinet {
    // zwraca dowolny element o podanej nazwie
    Optional<Folder>
    findFolderByName(String name);

    // zwraca wszystkie foldery podanego rozmiaru SMALL/MEDIUM/LARGE
    List<Folder> findFoldersBySize(String size);

    //zwraca liczbę wszystkich obiektów tworzących strukturę
    int count();
}

public class FileCabinet implements Cabinet {
    private List<Folder> folders;

    @Override
    public Optional<Folder> findFolderByName(String name) {
        return allFoldersStream()
                .filter(f -> f.getName(). equals(name))
                .findFirst();
    }

    @Override
    public List<Folder> findFoldersBySize(String size) {
        return allFoldersStream()
                .filter(f -> f.getSize().equals(size))
                .collect(Collectors.toList());
    }
    @Override
    public int count() {
        return (int) allFoldersStream()
                .count();
    }

    private Stream<Folder> allFoldersStream() {
        return folders.stream()
                .flatMap(this::expandFolder);
    }

    private Stream<Folder> expandFolder(Folder folder) {
        if (folder instanceof MultiFolder multiFolder) {
            return Stream.concat(
                    Stream.of(folder),
                    multiFolder.getFolders().stream().flatMap(this::expandFolder)
            );
        }
        else{
            return Stream.of(folder);
        }
    }
}

interface Folder {
    String getName();
    String getSize();
}

interface MultiFolder extends Folder {
    List<Folder> getFolders();
}