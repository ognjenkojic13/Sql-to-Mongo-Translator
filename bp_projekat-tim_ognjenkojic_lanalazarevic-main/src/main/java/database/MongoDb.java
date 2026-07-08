package database;

import adapter.MongoQuery;
import com.mongodb.MongoClient;
import com.mongodb.MongoCredential;
import com.mongodb.MongoException;
import com.mongodb.ServerAddress;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;
import data.Row;
import database.settings.Settings;

import org.bson.Document;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

public class MongoDb implements Database{
    private Settings settings;
    private MongoClient connection;

    public MongoDb(Settings settings){
        this.settings = settings;
    }
    public MongoClient getConnection(){

        MongoCredential credential = MongoCredential.createCredential((String) settings.getParameter("mysql_username"), (String) settings.getParameter("mysql_database"), ((String) settings.getParameter("mysql_password")).toCharArray());
        MongoClient mongoClient = new MongoClient(new ServerAddress((String) settings.getParameter("mysql_ip"), 27017),  Arrays.asList(credential));
        System.out.println ("Mongo Database connection established");

        return mongoClient;

    }
    private void closeConnection(){
        try{
            connection.close();
        }
        catch (MongoException e){
            e.printStackTrace();
        }
        finally {
            connection = null;
        }
    }

    @Override
    public List<Row> getDataFromTable(MongoQuery mongoQuery) {
        List<Row> rows = new ArrayList<>();

        try{

            connection = getConnection();
            MongoDatabase database = connection.getDatabase("bp_tim107");
            MongoCursor<Document> cursor = mongoQuery.getTemplate().doc(database, mongoQuery.getParametars());
            if(cursor != null){
                while (cursor.hasNext()){
                    Document d = cursor.next();
                    Row row = new Row();
                    row.setName(mongoQuery.getParametars().get(1).getParametar());
                    Set<String> kljucevi = d.keySet();
                    for(String k: kljucevi){
                        row.addField(k, d.get(k));
                    }
                    rows.add(row);
                }
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        finally {
            this.closeConnection();
        }

        return rows;
    }
}
