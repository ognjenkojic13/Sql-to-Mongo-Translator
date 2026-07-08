package query.rules;

import query.SqlQuery;
import query.clause.From;
import query.clause.Join;

public class JoinRule implements Rule{


    private SqlQuery sqlQuery = null;
    private String poruka;

    public JoinRule() {

        poruka= " Ukoliko zelite da spojite tabele pomocu join morate da koristite reci on ili using ";
    }

    @Override
    public String test(SqlQuery sql) {
        sqlQuery=sql;
        Join join = null;
        for(int i=0;i<sqlQuery.getClauses().size();i++){
            if (sqlQuery.getClauses().get(i) instanceof Join)
                join = (Join) sqlQuery.getClauses().get(i);
        }
        if(join == null)
                return " ";
        if(join.getNacin().equalsIgnoreCase("using") || join.getNacin().equalsIgnoreCase("on")){
            return " ";
        } else {
            return poruka;
        }
    }
}
