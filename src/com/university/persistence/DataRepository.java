package com.university.persistence;

import java.io.IOException;

public interface DataRepository {

    void saveData(String filename, Object data) throws IOException;

    Object loadData(String filename) throws IOException, ClassNotFoundException;
}
