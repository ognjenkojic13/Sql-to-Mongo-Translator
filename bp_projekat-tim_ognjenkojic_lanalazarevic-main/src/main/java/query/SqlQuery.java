package query;

import lombok.Getter;
import lombok.Setter;
import query.clause.Clause;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class SqlQuery {
    private List<Clause> clauses;
    public SqlQuery(){
        clauses = new ArrayList<>();
    }

    public void addClauses(Clause c){
        clauses.add(c);
    }
}
