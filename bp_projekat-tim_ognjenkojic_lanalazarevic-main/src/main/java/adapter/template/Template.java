package adapter.template;

import adapter.parametri.Parametar;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

import java.lang.reflect.Parameter;
import java.util.List;

public interface Template {

     MongoCursor<Document> doc(MongoDatabase d, List<Parametar>p);


}
