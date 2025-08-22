package interfaces;

import dominio.Celulares;

import java.util.List;

public interface MetodoC {
    public void guardar(Celulares celular);
    public List<Celulares> mostrar();
    public Celulares buscar(int indice);
    public void editar(int indice, Celulares celular);
    public void eliminar(int indice);
}
