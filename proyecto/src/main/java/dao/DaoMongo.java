package dao;


import java.util.List;


public interface DaoMongo <T,K>{
    K create(T t);
    List<T> buscarPorRangoPuntuacion(int min, int max);

}