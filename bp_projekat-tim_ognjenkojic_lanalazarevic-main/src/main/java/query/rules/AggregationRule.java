package query.rules;

import query.SqlQuery;
import query.clause.GroupBy;
import query.clause.Select;

public class AggregationRule implements Rule{

    private SqlQuery sqlQuery = null;
    private String poruka;

    public AggregationRule() {

        poruka = "Sve kolone navedene pored funkcije agregacije koje stoje u selectu moraju da se takodje stave i u group by deo";

    }

    @Override
    public String test(SqlQuery sql) {
        sqlQuery = sql;
        Select select = null;
        GroupBy groupby = null;
        for(int i=0;i<sqlQuery.getClauses().size();i++){
            if (sqlQuery.getClauses().get(i) instanceof Select)
                select = (Select) sqlQuery.getClauses().get(i);
            if (sqlQuery.getClauses().get(i) instanceof GroupBy)
                groupby = (GroupBy) sqlQuery.getClauses().get(i);
        }
        if(select != null){
            if(select.getColumns().size()>1){
                for(int j=0;j<select.getColumns().size();j++){
                    if(select.getColumns().get(j).startsWith("max(")
                            || select.getColumns().get(j).startsWith("min(")
                            || select.getColumns().get(j).startsWith("sum(")
                            || select.getColumns().get(j).startsWith("avg(")
                            || select.getColumns().get(j).startsWith("count(")){
                        for(int k=0;k<select.getColumns().size();k++){
                            if(!select.getColumns().get(k).startsWith("max(")
                                    && !select.getColumns().get(k).startsWith("min(")
                                    && !select.getColumns().get(k).startsWith("sum(")
                                    && !select.getColumns().get(k).startsWith("avg(")
                                    && !select.getColumns().get(k).startsWith("count(")){
                                if(groupby == null || groupby.getKolone().isEmpty() || !groupby.getKolone().contains(select.getColumns().get(k))){
                                    return poruka;
                                }
                            }
                        }
                    }
                }
            }
        }
        return " ";
    }
}
