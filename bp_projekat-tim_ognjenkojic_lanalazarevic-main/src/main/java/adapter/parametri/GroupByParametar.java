package adapter.parametri;

import lombok.Getter;
import query.clause.Clause;
import query.clause.GroupBy;

import java.util.ArrayList;
import java.util.List;
@Getter
public class GroupByParametar extends Parametar{
    private List<String> kolone;
    private int f=0;

    public GroupByParametar(List<String> kolone){
        this.kolone = new ArrayList<>(kolone);
    }
    @Override
    public void make(Clause clause) {
        GroupBy groupBy = (GroupBy) clause;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{ \n_id:");
        if(groupBy.getKolone().isEmpty()){
            stringBuilder.append(" null,\n");
        }else{
            if(groupBy.getKolone().size()>1){
                stringBuilder.append(" {");
                int br=1, j = groupBy.getKolone().size();
                for (String s:
                        groupBy.getKolone()) {
                    if(s.contains(".")){
                        stringBuilder.append(s.substring(s.indexOf(".")+1) + ": \"$"+s +"\"");
                    } else {
                        stringBuilder.append(s + ": \"$"+s +"\"");
                    }

                    if(br<j)
                        stringBuilder.append(",\n");
                    br++;
                }
                stringBuilder.append(" },\n");
            } else {
                stringBuilder.append(" \"$"+ groupBy.getKolone().get(0)+"\",\n");
            }
        }
        int b=1, i = kolone.size();
        for (String s:
                kolone) {
            if(s.startsWith("count(")){
                if(s.substring(6,s.length()-1).equalsIgnoreCase("*"))
                    stringBuilder.append("count: { $sum: 1}");
                else
                    stringBuilder.append("count: { $sum: { $cond: [{ $gt: [\"$"+s.substring(6,s.length()-1)+"\", null] }, 1, 0] }}");
            }else{
                stringBuilder.append(s.substring(0,3)+s.substring(4,s.length()-1));
                stringBuilder.append(": { $");
                stringBuilder.append(s.substring(0,3)+ ": \"$"+ s.substring(4,s.length()-1)+"\"");
                stringBuilder.append(" }");
            }
            if(b<i)
                stringBuilder.append(",\n");
            b++;
        }
        stringBuilder.append("\n}");
        setParametar(stringBuilder.toString());
    }
}
