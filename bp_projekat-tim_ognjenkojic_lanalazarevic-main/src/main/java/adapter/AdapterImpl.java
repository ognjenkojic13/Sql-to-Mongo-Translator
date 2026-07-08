package adapter;

import adapter.parametri.*;
import adapter.template.*;
import data.Row;
import database.Database;
import lombok.Getter;
import query.SqlQuery;
import query.clause.*;

import java.util.ArrayList;
import java.util.List;
@Getter
public class AdapterImpl implements   Adapter{
    private int brojac;
    private String pre;
    private SqlQuery sqlQuery;
    private Database database;
    private int template;

    public AdapterImpl(SqlQuery sqlQuery, Database database){
        this.sqlQuery = sqlQuery;
        this.database = database;
        brojac=0;
        pre=" ";
    }
    @Override
    public MongoQuery convert() {
        List<Parametar> parametars = new ArrayList<>();
        List<String> strings = new ArrayList<>();
        int f=1, b=0;
        for (Clause c:
             sqlQuery.getClauses()) {
            if(c instanceof Select){
                ProjectParametar projectParametar = new ProjectParametar();
                projectParametar.make(c);
                if(!projectParametar.getFun().isEmpty()){
                    strings.addAll(projectParametar.getFun());
                    f=3;
                }
                parametars.add(projectParametar);
            } else if (c instanceof Sort) {
                SortParametar sortParametar = new SortParametar();
                sortParametar.make(c);
                parametars.add(sortParametar);
            } else if(c instanceof From){
                FromParametar fromParametar = new FromParametar();
                fromParametar.make(c);
                parametars.add(fromParametar);
            } else if(c instanceof Where){
                Where where = (Where) c;
                resolveSubQueries(where);
                FindParametar findParametar = new FindParametar();
                findParametar.make(where);
                parametars.add(findParametar);
            } else if (c instanceof Join) {
                brojac++;
                JoinParametar joinParametar = new JoinParametar(brojac, pre);
                joinParametar.make(c);
                pre = joinParametar.getu();
                parametars.add(joinParametar);
                f=2;
            } else if (c instanceof GroupBy) {
                GroupByParametar groupByParametar = new GroupByParametar(strings);
                groupByParametar.make(c);
                parametars.add(groupByParametar);
                b=1;
            }
        }
        if(b == 0 && f == 3){
            GroupByParametar groupByParametar = new GroupByParametar(strings);
            GroupBy groupBy = new GroupBy();
            groupByParametar.make(groupBy);
            parametars.add(groupByParametar);
        }
        if(brojac==2)
            f=4;
        template=f;
        return new MongoQuery(parametars, getTemplate());
    }

    private Template getTemplate() {
        if(template == 1){
            return  new Template1();
        }else if(template == 2){
            return new Template2();
        } else if(template == 3){
            return  new Template3();
        } else {
            return new Template4();
        }
    }

    private void resolveSubQueries(Where where){
        for (Compare compare : where.getCompares()) {
            if (compare.getSubQuery() != null) {
                AdapterImpl subAdapter = new AdapterImpl(compare.getSubQuery(), database);
                MongoQuery subMongoQuery = subAdapter.convert();
                List<Row> rows = database.getDataFromTable(subMongoQuery);
                List<Object> values = new ArrayList<>();
                for (Row row : rows) {
                    values.addAll(row.getFields().values());
                }
                compare.setVrednost(formatSubQueryValues(compare.getOperator(), values));
                compare.setSubQuery(null);
            }
        }
    }

    private String formatSubQueryValues(String operator, List<Object> values){
        if (operator.equalsIgnoreCase("in")) {
            StringBuilder sb = new StringBuilder("in(");
            for (int i = 0; i < values.size(); i++) {
                sb.append(formatQuoted(values.get(i)));
                if (i < values.size() - 1)
                    sb.append(",");
            }
            sb.append(")");
            return sb.toString();
        }
        return values.isEmpty() ? "null" : values.get(0).toString();
    }

    private String formatQuoted(Object value){
        if (value instanceof Number)
            return value.toString();
        return "\"" + value + "\"";
    }
}
