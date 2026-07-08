package query.clause;

import lombok.Getter;
import lombok.Setter;

import java.awt.geom.Line2D;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
@Getter
@Setter
public class Sort extends Clause{

    private List<String> kolone;
    private List<Integer> vrednost;

    public Sort() {
        setName("orederby");
        kolone = new ArrayList<>();
        vrednost = new ArrayList<>();
    }
    public void addkolone(String column){
        kolone.add(column);
    }
    public void addvrednost(Integer vrednosti){
        vrednost.add(vrednosti);
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i<kolone.size(); i++){
            sb.append(kolone.get(i));
            sb.append(" ");
            sb.append(vrednost.get(i));
        }
        return getName() + " " +  sb;
    }
}
