package adapter.parametri;

import lombok.Getter;
import lombok.Setter;
import query.clause.Clause;
@Getter
@Setter
public abstract class Parametar {



    private String parametar;



    public abstract void make(Clause clause);

    @Override
    public String toString() {
        return parametar;
    }
}
