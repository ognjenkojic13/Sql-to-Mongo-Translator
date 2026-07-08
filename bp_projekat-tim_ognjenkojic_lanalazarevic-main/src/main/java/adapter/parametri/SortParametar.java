package adapter.parametri;

import query.clause.Clause;
import query.clause.Sort;

public class SortParametar extends Parametar{
    @Override
    public void make(Clause clause) {


        StringBuilder string = new StringBuilder();
        Sort sort = (Sort) clause;
        string.append("{");
        int b=1, i = sort.getKolone().size();
        for(int j=0; j<sort.getKolone().size(); j++){
            if(sort.getKolone().get(j).contains(".")){
                string.append("\""+sort.getKolone().get(j)+"\"");
            } else {
                string.append(sort.getKolone().get(j));
            }

            string.append(":");
            string.append(sort.getVrednost().get(j));
            if(b<i)
                string.append(",");
            b++;
        }
        string.append("}");
        setParametar(string.toString());
    }
}
