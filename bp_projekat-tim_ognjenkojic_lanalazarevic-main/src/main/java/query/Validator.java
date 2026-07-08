package query;

import query.rules.*;

import java.util.ArrayList;
import java.util.List;

public class Validator {


    private List<Rule> rules;

    public Validator() {
        this.rules = new ArrayList<>();
        WhereRule whereRule = new WhereRule();
        AggregationRule aggregationRule = new AggregationRule();
        JoinRule joinRule = new JoinRule();
        MandatoryRule  mandatoryRule = new MandatoryRule();

        rules.add(whereRule);
        rules.add(joinRule);
        rules.add(aggregationRule);
        rules.add(mandatoryRule);
    }


    public List<String> validating (SqlQuery sql){
        List<String> poruke = new ArrayList<>();
        for(int i=0;i<rules.size();i++){
            if(!rules.get(i).test(sql).equals(" "))
                poruke.add(rules.get(i).test(sql));
        }
        return poruke;
    }
}
