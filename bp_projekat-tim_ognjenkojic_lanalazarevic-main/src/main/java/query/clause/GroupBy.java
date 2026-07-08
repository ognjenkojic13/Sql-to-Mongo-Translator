package query.clause;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
@Getter
@Setter
public class GroupBy extends Clause{

    private List<String> kolone;

    public GroupBy() {
        setName("groupby");
        kolone= new ArrayList<>();
    }

    public void addcolumn(String column){
        kolone.add(column);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i<kolone.size(); i++){
            sb.append(kolone.get(i));
            sb.append(" ");
        }
        return getName() +" " + sb;
    }
}
