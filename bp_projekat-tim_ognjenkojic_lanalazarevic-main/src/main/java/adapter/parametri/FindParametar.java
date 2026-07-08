package adapter.parametri;

import query.clause.Clause;
import query.clause.Compare;
import query.clause.Where;

public class FindParametar extends Parametar{
    @Override
    public void make(Clause clause) {

        StringBuilder stringBuilder = new StringBuilder();
        Where where = (Where) clause;
        if(where.getCompares().size()>1){
            int and=0, or=0, brojac=1;
            for (String s:
                    where.getSpajanje()) {
                if(s.equalsIgnoreCase("or"))
                    or++;
                else
                    and++;
            }
            if(and == 2 || or == 2 || (and == 1 & where.getSpajanje().size()==1) || (or == 1 & where.getSpajanje().size()==1)){
                stringBuilder.append("{$");
                stringBuilder.append(where.getSpajanje().get(0));
                stringBuilder.append(": [");
                for (Compare c:
                        where.getCompares()) {
                    pravljenje(stringBuilder, c);
                    if(brojac<where.getCompares().size())
                        stringBuilder.append(", ");
                    brojac++;
                }
                stringBuilder.append("]}");
            } else {
                if(where.getSpajanje().get(0).equalsIgnoreCase("and")){
                    stringBuilder.append("{$or: [");
                    stringBuilder.append("{$and: [");
                    for (int i=0; i<2; i++) {
                        pravljenje(stringBuilder, where.getCompares().get(i));
                        if(brojac==1)
                            stringBuilder.append(", ");
                        brojac++;
                    }
                    stringBuilder.append("]}");
                    stringBuilder.append(", ");
                    pravljenje(stringBuilder, where.getCompares().get(2));
                    stringBuilder.append("]}");
                } else {
                    stringBuilder.append("{$or: [");
                    stringBuilder.append("{$and: [");
                    for (int i=1; i<3; i++) {
                        pravljenje(stringBuilder, where.getCompares().get(i));
                        if(brojac==1)
                            stringBuilder.append(", ");
                        brojac++;
                    }
                    stringBuilder.append("]}");
                    stringBuilder.append(", ");

                    pravljenje(stringBuilder, where.getCompares().get(0));
                    stringBuilder.append("]}");
                }
            }
        }else{
            pravljenje(stringBuilder, where.getCompares().get(0));
        }
        setParametar(stringBuilder.toString());
    }
    public void pravljenje(StringBuilder stringBuilder, Compare compare){
        stringBuilder.append("{");
        if(compare.getKolona().contains(".")){
            stringBuilder.append("\""+compare.getKolona()+"\"");
        }
        else
            stringBuilder.append(compare.getKolona());
        stringBuilder.append(":");
        if(compare.getVrednost().startsWith("in(") || compare.getVrednost().startsWith("IN(")){
            stringBuilder.append("{$in: [");
            String s = compare.getVrednost().substring(3,compare.getVrednost().length()-1);
            stringBuilder.append(s);
            stringBuilder.append("]}");
        } else if (compare.getOperator().equals("=")){
            if(isNumeric(compare.getVrednost())){
                stringBuilder.append(compare.getVrednost());
            } else {
                stringBuilder.append("\"");
                stringBuilder.append(compare.getVrednost());
                stringBuilder.append("\"");
            }
        } else if (compare.getOperator().equals(">")){
            stringBuilder.append("{$gt:");
            stringBuilder.append(compare.getVrednost());
            stringBuilder.append("}");
        } else if (compare.getOperator().equals("<")){
            stringBuilder.append("{$lt:");
            stringBuilder.append(compare.getVrednost());
            stringBuilder.append("}");
        } else if (compare.getOperator().equals(">=")){
            stringBuilder.append("{$gte:");
            stringBuilder.append(compare.getVrednost());
            stringBuilder.append("}");
        } else if (compare.getOperator().equals("<=")){
            stringBuilder.append("{$lte:");
            stringBuilder.append(compare.getVrednost());
            stringBuilder.append("}");
        } else if (compare.getOperator().equals("like")){
            stringBuilder.append("/");
            if(compare.getVrednost().startsWith("%")){
                if (compare.getVrednost().endsWith("%")){
                    stringBuilder.append(compare.getVrednost().substring(1,compare.getVrednost().length()-1));
                } else {
                    stringBuilder.append(compare.getVrednost().substring(1));
                    stringBuilder.append("$");
                }
            } else {
                stringBuilder.append("^");
                if(compare.getVrednost().endsWith("%"))
                    stringBuilder.append(compare.getVrednost().substring(0, compare.getVrednost().length()-1));
                else
                    stringBuilder.append(compare.getVrednost());
            }
            stringBuilder.append("/");
        }
        stringBuilder.append("}");
    }

    private boolean isNumeric(String value){
        try{
            Double.parseDouble(value);
            return true;
        } catch (NumberFormatException e){
            return false;
        }
    }
}

