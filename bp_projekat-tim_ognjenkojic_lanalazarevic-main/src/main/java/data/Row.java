package data;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.util.HashMap;
import java.util.Map;

@Data
public class Row {

    private String name;
    private Map<String, Object> fields;

    public Row(){
        this.fields = new HashMap<>();

    }

    public void addField(String fieldname,Object value){
        this.fields.put(fieldname,value);
    }

    public void removeField(String fieldName){
        this.fields.remove(fieldName);
    }
}
