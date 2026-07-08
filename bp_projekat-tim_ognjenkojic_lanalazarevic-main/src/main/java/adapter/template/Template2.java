package adapter.template;

import adapter.parametri.*;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;


import java.util.Arrays;
import java.util.List;

public class Template2 implements Template{
    @Override
    public MongoCursor<Document> doc(MongoDatabase d, List<Parametar> p) {
        MongoCursor<Document> cursor;
        if(p.size()>3 && p.get(3) instanceof FindParametar){
            if(p.size()>4 && p.get(4) instanceof GroupByParametar) {
                if (p.size() > 5 && p.get(5) instanceof SortParametar) {
                    if (p.get(0).getParametar().equalsIgnoreCase("{}"))
                        cursor = d.getCollection(p.get(1).getParametar()).aggregate(Arrays.asList(
                                Document.parse("{ $match:" + p.get(3).getParametar() + "}"),
                                Document.parse(p.get(2).getParametar()),
                                Document.parse("{ $unwind: \"$" + ((JoinParametar) p.get(2)).getUnwind() + "\" }"),
                                Document.parse("{ $group: " + p.get(4).getParametar() + "}"),
                                Document.parse("{ $sort:" + p.get(5).getParametar() + "}")
                        )).iterator();
                    else
                        cursor = d.getCollection(p.get(1).getParametar()).aggregate(Arrays.asList(
                                Document.parse("{ $match:" + p.get(3).getParametar() + "}"),
                                Document.parse(p.get(2).getParametar()),
                                Document.parse("{ $unwind: \"$" + ((JoinParametar) p.get(2)).getUnwind() + "\" }"),
                                Document.parse("{ $group: " + p.get(4).getParametar() + "}"),
                                Document.parse("{ $project:" + p.get(0).getParametar() + "}"),
                                Document.parse("{ $sort:" + p.get(5).getParametar() + "}")
                        )).iterator();
                } else {
                    if (p.get(0).getParametar().equalsIgnoreCase("{}"))
                        cursor = d.getCollection(p.get(1).getParametar()).aggregate(Arrays.asList(
                                Document.parse("{ $match:" + p.get(3).getParametar() + "}"),
                                Document.parse(p.get(2).getParametar()),
                                Document.parse("{ $unwind: \"$" + ((JoinParametar) p.get(2)).getUnwind() + "\" }"),
                                Document.parse("{ $group: " + p.get(4).getParametar() + "}")
                        )).iterator();
                    else
                        cursor = d.getCollection(p.get(1).getParametar()).aggregate(Arrays.asList(
                                Document.parse("{ $match:" + p.get(3).getParametar() + "}"),
                                Document.parse(p.get(2).getParametar()),
                                Document.parse("{ $unwind: \"$" + ((JoinParametar) p.get(2)).getUnwind() + "\" }"),
                                Document.parse("{ $group: " + p.get(4).getParametar() + "}"),
                                Document.parse("{ $project:" + p.get(0).getParametar() + "}")
                        )).iterator();
                }
            } else {
                if (p.size() > 4 && p.get(4) instanceof SortParametar) {
                    if (p.get(0).getParametar().equalsIgnoreCase("{}"))
                        cursor = d.getCollection(p.get(1).getParametar()).aggregate(Arrays.asList(
                                Document.parse("{ $match:" + p.get(3).getParametar() + "}"),
                                Document.parse(p.get(2).getParametar()),
                                Document.parse("{ $unwind: \"$" + ((JoinParametar) p.get(2)).getUnwind() + "\" }"),
                                Document.parse("{ $sort:" + p.get(4).getParametar() + "}")
                        )).iterator();
                    else
                        cursor = d.getCollection(p.get(1).getParametar()).aggregate(Arrays.asList(
                                Document.parse("{ $match:" + p.get(3).getParametar() + "}"),
                                Document.parse(p.get(2).getParametar()),
                                Document.parse("{ $unwind: \"$" + ((JoinParametar) p.get(2)).getUnwind() + "\" }"),
                                Document.parse("{ $project:" + p.get(0).getParametar() + "}"),
                                Document.parse("{ $sort:" + p.get(4).getParametar() + "}")
                        )).iterator();
                } else {
                    if (p.get(0).getParametar().equalsIgnoreCase("{}"))
                        cursor = d.getCollection(p.get(1).getParametar()).aggregate(Arrays.asList(
                                Document.parse("{ $match:" + p.get(3).getParametar() + "}"),
                                Document.parse(p.get(2).getParametar()),
                                Document.parse("{ $unwind: \"$" + ((JoinParametar) p.get(2)).getUnwind() + "\" }")
                        )).iterator();
                    else
                        cursor = d.getCollection(p.get(1).getParametar()).aggregate(Arrays.asList(
                                Document.parse("{ $match:" + p.get(3).getParametar() + "}"),
                                Document.parse(p.get(2).getParametar()),
                                Document.parse("{ $unwind: \"$" + ((JoinParametar) p.get(2)).getUnwind() + "\" }"),
                                Document.parse("{ $project:" + p.get(0).getParametar() + "}")
                        )).iterator();
                }
            }
        } else {
            if(p.size()>3 && p.get(3) instanceof GroupByParametar){
                if(p.size()>4 && p.get(4) instanceof SortParametar){
                    if(p.get(0).getParametar().equalsIgnoreCase("{}"))
                        cursor = d.getCollection(p.get(1).getParametar()).aggregate(Arrays.asList(
                                Document.parse(p.get(2).getParametar()),
                                Document.parse("{ $unwind: \"$" + ((JoinParametar) p.get(2)).getUnwind() + "\" }"),
                                Document.parse("{ $group: " + p.get(3).getParametar() + "}"),
                                Document.parse("{ $sort:" + p.get(4).getParametar()+ "}")
                        )).iterator();
                    else
                        cursor = d.getCollection(p.get(1).getParametar()).aggregate(Arrays.asList(
                                Document.parse(p.get(2).getParametar()),
                                Document.parse("{ $unwind: \"$" + ((JoinParametar) p.get(2)).getUnwind() + "\" }"),
                                Document.parse("{ $group: " + p.get(3).getParametar() + "}"),
                                Document.parse("{ $project:" + p.get(0).getParametar() + "}"),
                                Document.parse("{ $sort:" + p.get(4).getParametar()+ "}")
                        )).iterator();
                } else{
                    if(p.get(0).getParametar().equalsIgnoreCase("{}"))
                        cursor = d.getCollection(p.get(1).getParametar()).aggregate(Arrays.asList(
                                Document.parse(p.get(2).getParametar()),
                                Document.parse("{ $unwind: \"$" + ((JoinParametar) p.get(2)).getUnwind() + "\" }"),
                                Document.parse("{ $group: " + p.get(3).getParametar() + "}")
                        )).iterator();
                    else
                        cursor = d.getCollection(p.get(1).getParametar()).aggregate(Arrays.asList(
                                Document.parse(p.get(2).getParametar()),
                                Document.parse("{ $unwind: \"$" + ((JoinParametar) p.get(2)).getUnwind() + "\" }"),
                                Document.parse("{ $group: " + p.get(3).getParametar() + "}"),
                                Document.parse("{ $project:" + p.get(0).getParametar() + "}")
                        )).iterator();
                }
            } else {
                if(p.size()>3 && p.get(3) instanceof SortParametar){
                    if(p.get(0).getParametar().equalsIgnoreCase("{}"))
                        cursor = d.getCollection(p.get(1).getParametar()).aggregate(Arrays.asList(
                                Document.parse(p.get(2).getParametar()),
                                Document.parse("{ $unwind: \"$" + ((JoinParametar) p.get(2)).getUnwind() + "\" }"),
                                Document.parse("{ $sort:" + p.get(3).getParametar()+ "}")
                        )).iterator();
                    else
                        cursor = d.getCollection(p.get(1).getParametar()).aggregate(Arrays.asList(
                                Document.parse(p.get(2).getParametar()),
                                Document.parse("{ $unwind: \"$" + ((JoinParametar) p.get(2)).getUnwind() + "\" }"),
                                Document.parse("{ $project:" + p.get(0).getParametar() + "}"),
                                Document.parse("{ $sort:" + p.get(3).getParametar()+ "}")
                        )).iterator();
                } else{
                    if(p.get(0).getParametar().equalsIgnoreCase("{}"))
                        cursor = d.getCollection(p.get(1).getParametar()).aggregate(Arrays.asList(
                                Document.parse(p.get(2).getParametar()),
                                Document.parse("{ $unwind: \"$" + ((JoinParametar) p.get(2)).getUnwind() + "\" }")
                        )).iterator();
                    else
                        cursor = d.getCollection(p.get(1).getParametar()).aggregate(Arrays.asList(
                                Document.parse(p.get(2).getParametar()),
                                Document.parse("{ $unwind: \"$" + ((JoinParametar) p.get(2)).getUnwind() + "\" }"),
                                Document.parse("{ $project:" + p.get(0).getParametar() + "}")
                        )).iterator();
                }
            }

        }
        return cursor;
    }
}
