package query.clause;

import lombok.Getter;
import lombok.Setter;
import query.SqlQuery;

@Getter
@Setter
public class Compare extends Clause{
    private String kolona;
    private String operator = "";
    private String vrednost;
    private SqlQuery subQuery;

    public Compare() {
        setName("compare");

    }

    @Override
    public String toString() {
        if(subQuery != null)
            return kolona +" " + operator +" (subquery)";
        return  kolona +" " + operator +" " + vrednost ;
    }
}
