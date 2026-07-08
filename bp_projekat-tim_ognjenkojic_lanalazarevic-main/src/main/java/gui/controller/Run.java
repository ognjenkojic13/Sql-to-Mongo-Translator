package gui.controller;

import adapter.Adapter;
import adapter.AdapterImpl;
import adapter.MongoQuery;
import gui.MainFrame;
import lombok.Getter;
import lombok.Setter;
import query.Parser;
import query.SqlQuery;
import query.Validator;
import query.clause.Clause;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.util.List;

@Getter
@Setter
public class Run extends AbstractAction {
    private String tekst;
    private Parser parser;
    private Validator validator;
    private SqlQuery sqlQuery;
    private Adapter adapter;


    @Override
    public void actionPerformed(ActionEvent e) {
        tekst = MainFrame.getInstance().getTextArea().getText();
        parser = new Parser(tekst);
        validator = new Validator();
        sqlQuery = parser.napraviQuery();
        List<String> poruke = validator.validating(sqlQuery);
        if(poruke.isEmpty()){
            for(Clause c:sqlQuery.getClauses()){
                System.out.println(c.toString());
            }
            MainFrame.getInstance().getLabel().setText(" ");
            adapter = new AdapterImpl(sqlQuery, MainFrame.getInstance().getAppCore().getDatabase());
            MongoQuery mongoQuery = adapter.convert();
            System.out.println(mongoQuery.getParametars());
            MainFrame.getInstance().getAppCore().readDataFromTable(mongoQuery);
        }else{
            StringBuilder poruka = new StringBuilder();
            for (String s : poruke) {
                poruka.append(s);
                poruka.append(". ");
            }
            MainFrame.getInstance().getLabel().setText(poruka.toString());

        }
    }
}
