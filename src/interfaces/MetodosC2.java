package interfaces;

import dominio.Celulares;

import java.util.List;

public interface MetodosC2 {
    public List<Celulares> buscarMarca(String marca);
    public Celulares buscarModelo(String modelo);
    public void eliminarModelo(Celulares celulares);
}
