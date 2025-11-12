package dao;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.result.InsertOneResult;

import model.Resenya;

import org.bson.Document;
import org.bson.conversions.Bson;

import java.util.ArrayList;
import java.util.List;

public class ResenyaDao implements DaoMongo<Resenya, Document> {

    @Override
    public Document create(Resenya t) {
        if (t == null) 
            throw new IllegalArgumentException("Reseña no puede ser nulo");
        
        try  {
        	MongoDatabase db = ConexionMongo.getDatabase();
            MongoCollection<Document> coleccion = db.getCollection(Resenya.COLLECTION_NAME);
            
            Integer nuevoId = obtenerSiguienteId(coleccion);
            t.setResenyaId(nuevoId);
            
            Document doc = toDocument(t);
            InsertOneResult result = coleccion.insertOne(doc);
            
            if (result.getInsertedId() == null) {
                throw new RuntimeException("El INSERT no insertó el documento correctamente");
            }
            
            return doc;
        } catch (Exception e) {
            String msg = String.format("Error creando reseña | Message=%s", e.getMessage());
            throw new RuntimeException(msg, e);
        }
    }
@Override
    public List<Resenya> buscarPorRangoPuntuacion(int min, int max) {
        List<Resenya> resultado = new ArrayList<>();
        
        try  {
        	MongoDatabase db = ConexionMongo.getDatabase();
            MongoCollection<Document> coleccion = db.getCollection(Resenya.COLLECTION_NAME);
            
            Bson rangoFiltro = Filters.and(
                Filters.gte("puntuacion", min),
                Filters.lte("puntuacion", max)
            );
            
            try (MongoCursor<Document> cursor = coleccion.find(rangoFiltro).iterator()) {
                while (cursor.hasNext()) {
                    resultado.add(toResenya(cursor.next()));
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Error buscando reseñas por rango de puntuación", e);
        }
        
        return resultado;
    }

    // Métodos auxiliares
    private Document toDocument(Resenya r) {
        return new Document()
            .append("resenyaId", r.getResenyaId())
            .append("excuId", r.getExcuId())
            .append("comentario", r.getComentario())
            .append("puntuacion", r.getPuntuacion());
    }

    private Resenya toResenya(Document doc) {
        return new Resenya(
            doc.getInteger("resenyaId"),
            doc.getInteger("excuId"),
            doc.getString("comentario"),
            doc.getInteger("puntuacion")
        );
    }

    private Integer obtenerSiguienteId(MongoCollection<Document> coleccion) {
        Document ultimaResenya = coleccion.find()
            .sort(new Document("resenyaId", -1))
            .limit(1)
            .first();
        
        if (ultimaResenya == null) {
            return 1;
        }
        
        Integer ultimoId = ultimaResenya.getInteger("resenyaId");
        return (ultimoId != null ? ultimoId : 0) + 1;
    }
}