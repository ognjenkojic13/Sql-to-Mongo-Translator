package query;

import query.clause.*;

import java.util.ArrayList;
import java.util.List;

public class Parser {
    private String poruka;
    private List<String> reci;
    private List<String> glavnereci;
    public Parser(String poruka){
        this.poruka = poruka;
        reci = new ArrayList<>();
        glavnereci = new ArrayList<>();
        glavnereci.add("select");
        glavnereci.add("from");
        glavnereci.add("where");
        glavnereci.add("having");
        glavnereci.add("order");
        glavnereci.add("group");
    }

    public SqlQuery napraviQuery(){
        SqlQuery sqlQuery = new SqlQuery();
        reci.addAll(List.of(poruka.split(" ")));
        int i=0;
        while(i<reci.size()){
            if(reci.get(i).equalsIgnoreCase("select")){
                Select select = new Select();
                int j;
                for(j=i+1;j<reci.size();j++){
                    if (glavnereci.contains(reci.get(j).toLowerCase()))
                        break;
                    else{
                        if(reci.get(j).endsWith(","))
                            select.addcolumn(reci.get(j).substring(0,reci.get(j).length()-1));
                        else
                            select.addcolumn(reci.get(j));
                    }
                }
                i = j;
                sqlQuery.addClauses(select);
            }
            else if(reci.get(i).equalsIgnoreCase("from")){
                From from = new From();
                from.setTabela(reci.get(i+1));
                i = i + 2;
                sqlQuery.addClauses(from);
            }
            else if(reci.get(i).equalsIgnoreCase("join")){
                Join join = new Join();
                int j=i+1;
                join.setTabela(reci.get(j++));
                j++;
                join.setAlias(reci.get(j++));
                join.setNacin(reci.get(j++));
                if(join.getNacin().equalsIgnoreCase("using")){
                    join.setIndeks1(reci.get(j).substring(1,reci.get(j).length()-1));
                    join.setIndeks2(" ");
                    j++;
                    System.out.println(j);
                } else {
                    String[] niz = reci.get(j++).split("=");
                    join.setIndeks1(niz[0].substring(1));
                    join.setIndeks2(niz[1].substring(0,niz[1].length()-1));
                }
                i = j;
                sqlQuery.addClauses(join);
            }
            else if(reci.get(i).equalsIgnoreCase("order")){

                Sort sort = new Sort();
                int j=i+2;
                while(j<reci.size()){
                    if (glavnereci.contains(reci.get(j).toLowerCase()))
                        break;
                    else{
                        if(reci.get(j+1).equalsIgnoreCase("asc") ||reci.get(j+1).equalsIgnoreCase("asc,") ) {
                            sort.addkolone(reci.get(j));
                            sort.addvrednost(1);
                            j+=2;
                        }
                        else{
                            sort.addkolone(reci.get(j));
                            sort.addvrednost(-1);
                            j+=2;
                        }
                    }
                }
                i = j;
                sqlQuery.addClauses(sort);
            }
            else if(reci.get(i).equalsIgnoreCase("group")){
                GroupBy groupBy = new GroupBy();
                int j;
                for(j=i+2;j<reci.size();j++){
                    if (glavnereci.contains(reci.get(j).toLowerCase()))
                        break;
                    else{
                        if(reci.get(j).endsWith(","))
                            groupBy.addcolumn(reci.get(j).substring(0,reci.get(j).length()-1));
                        else
                            groupBy.addcolumn(reci.get(j));
                    }
                }
                i = j;
                sqlQuery.addClauses(groupBy);
            }
            else if(reci.get(i).equalsIgnoreCase("where")){
                Where where = new Where();
                int j=i+1;
                while (j<reci.size()){
                    if (glavnereci.contains(reci.get(j).toLowerCase()))
                        break;
                    else{
                        Compare compare = new Compare();
                        compare.setKolona(reci.get(j++));
                        String tok = reci.get(j);
                        if(tok.startsWith("IN(") || tok.startsWith("in(")){
                            compare.setOperator("in");
                            compare.setVrednost(reci.get(j++));
                        } else if(tok.equalsIgnoreCase("in")){
                            compare.setOperator("in");
                            j++;
                            int end = findSubQueryEnd(j);
                            compare.setSubQuery(new Parser(extractSubQuery(j, end)).napraviQuery());
                            j = end + 1;
                        } else {
                            compare.setOperator(reci.get(j++));
                            if(reci.get(j).startsWith("(")){
                                int end = findSubQueryEnd(j);
                                compare.setSubQuery(new Parser(extractSubQuery(j, end)).napraviQuery());
                                j = end + 1;
                            } else {
                                compare.setVrednost(reci.get(j++));
                            }
                        }
                        where.addcompares(compare);
                        if(j>=reci.size())
                            break;
                        if(reci.get(j).equalsIgnoreCase("and") || reci.get(j).equalsIgnoreCase("or") ){
                            where.addspajanje(reci.get(j++));
                        }
                    }
                }
                i = j;
                sqlQuery.addClauses(where);
            }
        }
        return sqlQuery;
    }

    private int findSubQueryEnd(int start){
        int depth = 0;
        for(int k=start;k<reci.size();k++){
            for(char c : reci.get(k).toCharArray()){
                if(c=='(') depth++;
                else if(c==')') depth--;
            }
            if(depth==0)
                return k;
        }
        return reci.size()-1;
    }

    private String extractSubQuery(int start, int end){
        StringBuilder sb = new StringBuilder();
        for(int k=start;k<=end;k++){
            String t = reci.get(k);
            if(k==start)
                t = t.substring(1);
            if(k==end && t.endsWith(")"))
                t = t.substring(0, t.length()-1);
            sb.append(t);
            if(k<end)
                sb.append(" ");
        }
        return sb.toString();
    }
}
