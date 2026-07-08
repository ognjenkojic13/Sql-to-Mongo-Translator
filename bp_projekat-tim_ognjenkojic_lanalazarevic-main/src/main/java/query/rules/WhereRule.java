package query.rules;

import query.SqlQuery;
import query.clause.Where;

public class WhereRule implements Rule{


    private SqlQuery sqlQuery;

    private String poruka;

    public WhereRule() {
        poruka = "U where delu upita ne mogu da stoje funkcije agregacije.";
    }


    @Override
    public String test(SqlQuery sql) {
        sqlQuery = sql;
        Where where = null;
        for(int i=0;i<sqlQuery.getClauses().size();i++){
            if (sqlQuery.getClauses().get(i) instanceof Where)
                where = (Where) sqlQuery.getClauses().get(i);
        }
        if(where == null)
            return " ";
        for(int j=0;j<where.getCompares().size();j++){
            String kolona = where.getCompares().get(j).getKolona();
            String vrednost = where.getCompares().get(j).getVrednost();
            if(kolona.startsWith("max(")
                    || kolona.startsWith("min(")
                    || kolona.startsWith("sum(")
                    || kolona.startsWith("avg(")
                    || kolona.startsWith("count(")
                    || (vrednost != null && (vrednost.startsWith("max(")
                    || vrednost.startsWith("min(")
                    || vrednost.startsWith("sum(")
                    || vrednost.startsWith("avg(")
                    || vrednost.startsWith("count(")) ))
                return poruka;
        }

        return " ";
    }
}
