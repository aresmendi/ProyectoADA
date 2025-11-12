package dao;


import java.util.List;


public interface DaoMongo <T,K>{
    K crear(T t);
    List<T> buscarPorRangoPuntuacion(int min, int max);

}