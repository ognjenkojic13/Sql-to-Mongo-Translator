package adapter.template;

import adapter.parametri.FindParametar;
import adapter.parametri.Parametar;
import adapter.parametri.SortParametar;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

import java.util.List;

public class Template1 implements Template {

    public MongoCursor<Document> doc(MongoDatabase d,List<Parametar>p){
        MongoCursor<Document> cursor;

        if(p.size()>2 && p.get(2) instanceof FindParametar){
            if(p.size()>3 && p.get(3) instanceof SortParametar){
                cursor = d.getCollection(p.get(1).getParametar()).find(Document.parse(p.get(2).getParametar())).projection(
                        Document.parse(p.get(0).getParametar())
                ).sort(
                        Document.parse(p.get(3).getParametar())
                ).iterator();
            }
            else
                cursor = d.getCollection(p.get(1).getParametar()).find(Document.parse(p.get(2).getParametar())).projection(
                        Document.parse(p.get(0).getParametar())
                ).iterator();
        } else {
            if(p.size()>2 && p.get(2) instanceof SortParametar)
                cursor = d.getCollection(p.get(1).getParametar()).find().projection(
                        Document.parse(p.get(0).getParametar())
                ).sort(Document.parse(p.get(2).getParametar())).iterator();
            else
                cursor = d.getCollection(p.get(1).getParametar()).find().projection(
                        Document.parse(p.get(0).getParametar())).iterator();
        }
        return cursor;
    }

}
