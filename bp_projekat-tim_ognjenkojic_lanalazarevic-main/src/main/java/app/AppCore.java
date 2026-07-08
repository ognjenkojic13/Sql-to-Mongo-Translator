package app;

import adapter.MongoQuery;
import data.Row;
import database.Database;
import database.MongoDb;
import database.settings.Settings;
import database.settings.SettingsImplementation;
import gui.table.TableModel;
import lombok.Getter;
import lombok.Setter;
import utils.Constants;

import java.util.List;

@Getter
@Setter
public class AppCore {

    private Database database;
    private Settings settings;
    private TableModel tableModel;

    public AppCore(){
        this.settings = initSettings();
        this.database = new MongoDb(this.settings);
        this.tableModel = new TableModel();
    }


    private Settings initSettings(){
        Settings settingsImplementation =  new SettingsImplementation();
        settingsImplementation.addParameter("mysql_ip", Constants.MYSQL_IP);
        settingsImplementation.addParameter("mysql_database",Constants.MYSQL_DATABASE);
        settingsImplementation.addParameter("mysql_username",Constants.MYSQL_USERNAME);
        settingsImplementation.addParameter("mysql_password",Constants.MYSQL_PASSWORD);
        return settingsImplementation;
    }

    public void readDataFromTable(MongoQuery mongoQuery){
        List<Row> rows = this.database.getDataFromTable(mongoQuery);
        this.tableModel.setRows(rows);
    }


}
