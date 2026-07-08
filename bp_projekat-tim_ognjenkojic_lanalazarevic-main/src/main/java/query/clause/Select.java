package query.clause;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
@Getter
@Setter
public class Select extends Clause{
    private List<String> columns;
    public Select(){
        setName("select");
        this.columns = new ArrayList<>();
    }

    public void addcolumn(String column){
        columns.add(column);
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i<columns.size(); i++){
            sb.append(columns.get(i));
            sb.append(" ");
        }
        return getName() +" "+ sb;
    }
}
