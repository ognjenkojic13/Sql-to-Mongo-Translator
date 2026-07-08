package adapter.parametri;

import lombok.Getter;
import query.clause.Clause;
import query.clause.Select;


import java.util.ArrayList;
import java.util.List;

@Getter
public class ProjectParametar extends Parametar{
    private List<String> fun;

    @Override
    public void make(Clause clause) {
        int flag=0;
        fun = new ArrayList<>();
        StringBuilder string = new StringBuilder();
        Select select = (Select) clause;
        string.append("{");
        if(!select.getColumns().get(0).equalsIgnoreCase("*")){
            int ag=0, brr=0;
            for(String s: select.getColumns()){
                if (s.startsWith("max(") || s.startsWith("min(") || s.startsWith("avg(") || s.startsWith("sum(")
                        || s.startsWith("count(")) {
                    ag = 1;
                }else{
                    brr++;
                }
            }
            if(ag == 0){
                int b=1, i = select.getColumns().size();
                for(String s: select.getColumns()){
                    if(s.equalsIgnoreCase("_id"))
                        flag=1;
                    if(s.contains(".")){
                        string.append("\""+s.substring(s.indexOf(".")+1)+"\"");
                        string.append(":" +"\"$"+s+"\"");
                    } else {
                        string.append(s);
                        string.append(":1");
                    }

                    if(b<i)
                        string.append(",");
                    b++;

                }
                if(flag == 0){
                    string.append(", _id:0");
                }
            }else{
                int b=1, i = select.getColumns().size();
                for(String s: select.getColumns()){
                    if(s.equalsIgnoreCase("_id"))
                        flag=1;
                    if(s.startsWith("max(") || s.startsWith("min(") || s.startsWith("avg(") || s.startsWith("sum(")){
                        fun.add(s);
                        string.append(s.substring(0,3)+s.substring(4,s.length()-1));
                        string.append(":1");
                    } else if (s.startsWith("count(")) {
                        fun.add(s);
                        string.append("count:1");
                    } else {
                        if(brr>1){
                            if(s.contains(".")){
                                string.append(s.substring(s.indexOf(".")+1));
                                string.append(":");
                                string.append(" \"$_id"+s.substring(s.indexOf("."))+"\"");
                            } else{
                                string.append(s);
                                string.append(":");
                                string.append(" \"$_id."+s+"\"");
                            }
                        } else {
                            if(s.contains(".")){
                                string.append(s.substring(s.indexOf(".")+1));
                                string.append(":");
                                string.append(" \"$_id\"");
                            } else{
                                string.append(s);
                                string.append(":");
                                string.append(" \"$_id\"");
                            }
                        }
                    }
                    if(b<i)
                        string.append(",");
                    b++;

                }
                if(flag == 0){
                    string.append(", _id:0");
                }
            }

        }
        string.append("}");
        setParametar(string.toString());
    }
}
