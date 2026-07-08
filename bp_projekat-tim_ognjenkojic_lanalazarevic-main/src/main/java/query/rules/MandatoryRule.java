package query.rules;

import query.SqlQuery;
import query.clause.From;
import query.clause.Select;

public class MandatoryRule implements Rule{

    private SqlQuery sqlQuery =null;
    private String poruka;

    public MandatoryRule() {

        poruka = "Upit mora da bude sacinjen bar od prvog select dela pa zatim navodjenje parametara za prikaz, a zatim from dela gde se navodi tabela koju zelite da vidite ";

    }

    @Override
    public String test(SqlQuery sql) {
        sqlQuery=sql;
        if(sqlQuery.getClauses().size()<2)
            return poruka;
        if(sqlQuery.getClauses().get(0)instanceof Select && sqlQuery.getClauses().get(1)instanceof From)
            return " ";
        else {
            return poruka;
        }
    }
}
