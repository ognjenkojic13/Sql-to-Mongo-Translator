package query.clause;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Join extends Clause{

    private String tabela;
    private String alias;
    private String indeks1;
    private String indeks2;
    private String nacin;

    public Join(){
        setName("join");
    }
    @Override
    public String toString() {
        return getName() + " " + tabela +" " + nacin +" " + indeks1 +" " + indeks2;
    }
}
