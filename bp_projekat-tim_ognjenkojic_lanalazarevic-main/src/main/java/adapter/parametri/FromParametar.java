package adapter.parametri;

import query.clause.Clause;
import query.clause.From;

public class FromParametar extends Parametar{
    @Override
    public void make(Clause clause) {

        StringBuilder string = new StringBuilder();
        From from = (From) clause;
        string.append(from.getTabela());
        setParametar(string.toString());
    }

}
