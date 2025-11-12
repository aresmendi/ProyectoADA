package dao;

import com.mongodb.client.*;

public class ConexionMongo {
    private static final String URI = "mongodb://localhost:27017";
    private static final String DB_NAME = "resenyasDB";

    private static MongoClient client;

    public static MongoDatabase getDatabase() {
        if (client == null) {
            client = MongoClients.create(URI);
        }
        MongoDatabase db = client.getDatabase(DB_NAME);
        verificarColeccionResenyas(db);
        return db;
    }

    private static void verificarColeccionResenyas(MongoDatabase db) {
        boolean exists = false;

        for (String name : db.listCollectionNames()) {
            if (name.equals("resenyas")) {
                exists = true;
                break;
            }
        }

        if (!exists) {
            System.out.println("La colección resenyas no existe, se creará...");
            db.createCollection("resenyas");
            System.out.println("Colección resenyas creada correctamente.");
        }
    }

    public static void close() {
        if (client != null)
            client.close();
    }
}
