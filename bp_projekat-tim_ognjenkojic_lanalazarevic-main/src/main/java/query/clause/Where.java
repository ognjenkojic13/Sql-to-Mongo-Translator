package query.clause;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
@Getter
@Setter
public class Where extends Clause{

    private List<Compare> compares;
    private List<String> spajanje;

    public Where() {
        setName("where");
        compares = new ArrayList<>();
        spajanje = new ArrayList<>();
    }

    public void addcompares(Compare compar){
        compares.add(compar);

    }
    public void addspajanje(String spajanja){
        spajanje.add(spajanja);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        int j=0;
        for (Compare compare : compares) {
            sb.append(" ");
            sb.append(compare.toString());
            sb.append(" ");
            if (j < spajanje.size())
                sb.append(spajanje.get(j++));
        }

        return getName() + sb;
    }
}
