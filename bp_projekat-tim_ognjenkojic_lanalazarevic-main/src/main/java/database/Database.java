package database;

import adapter.MongoQuery;
import data.Row;

import java.util.List;

public interface Database {

    List<Row> getDataFromTable(MongoQuery mongoQuery);
}
