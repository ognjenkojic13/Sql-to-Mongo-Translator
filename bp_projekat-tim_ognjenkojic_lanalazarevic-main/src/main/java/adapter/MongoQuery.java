package adapter;

import adapter.parametri.Parametar;
import adapter.template.Template;
import lombok.Getter;

import java.util.List;

@Getter
public class MongoQuery {
    private final List<Parametar> parametars;
    private final Template template;

    public MongoQuery(List<Parametar> parametars, Template template){
        this.parametars = parametars;
        this.template = template;
    }
}
