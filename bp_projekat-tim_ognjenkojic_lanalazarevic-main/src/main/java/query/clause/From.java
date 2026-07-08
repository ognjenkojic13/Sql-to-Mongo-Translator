package query.clause;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
@Getter
@Setter
public class From extends Clause {

    private String tabela;

    public From() {
        setName("from");
    }


    @Override
    public String toString() {
        return getName() +" " + tabela;
    }
}
