package adapter.parametri;

import lombok.Getter;
import lombok.Setter;
import query.clause.Clause;
import query.clause.Join;

@Getter
@Setter
public class JoinParametar extends Parametar{
    private String unwind;
    private int brojac;
    private String pre;

    public JoinParametar(int brojac, String pre){
        this.brojac = brojac;
        this.pre = pre;
    }
    @Override
    public void make(Clause clause) {
        StringBuilder stringBuilder = new StringBuilder();
        Join join = (Join) clause;
        unwind = join.getAlias();
        if(brojac==2){
            if(join.getNacin().equalsIgnoreCase("using")){
                stringBuilder.append("{\n" +
                        "  $lookup: {\n" +
                        "    from: \"" + join.getTabela() +"\",\n" +
                        "    localField: \""+ pre+"." + join.getIndeks1() +"\",\n" +
                        "    foreignField: \""+ join.getIndeks1() +"\",\n" +
                        "    as: \""+ join.getAlias()+"\"\n" +
                        "  }\n" +
                        "}");
            } else {
                stringBuilder.append("{\n" +
                        "  $lookup: {\n" +
                        "    from: \""+ join.getTabela() +"\",\n" +
                        "    localField: \""+ pre+"." + join.getIndeks1() +"\",\n" +
                        "    foreignField: \""+ join.getIndeks2() +"\",\n" +
                        "    as: \""+ join.getAlias() +"\"\n" +
                        "  }\n" +
                        "}");
            }
        } else {
            if(join.getNacin().equalsIgnoreCase("using")){
                stringBuilder.append("{\n" +
                        "  $lookup: {\n" +
                        "    from: \"" + join.getTabela() +"\",\n" +
                        "    localField: \""+ join.getIndeks1() +"\",\n" +
                        "    foreignField: \""+ join.getIndeks1() +"\",\n" +
                        "    as: \""+ join.getAlias()+"\"\n" +
                        "  }\n" +
                        "}");
            } else {
                stringBuilder.append("{\n" +
                        "  $lookup: {\n" +
                        "    from: \""+ join.getTabela() +"\",\n" +
                        "    localField: \""+ join.getIndeks1() +"\",\n" +
                        "    foreignField: \""+ join.getIndeks2() +"\",\n" +
                        "    as: \""+ join.getAlias() +"\"\n" +
                        "  }\n" +
                        "}");
            }
        }

        setParametar(stringBuilder.toString());
    }

    public String getu(){
        return unwind;
    }
}
