package implementacion;

import dominio.Celulares;
import interfaces.MetodoC;
import interfaces.MetodosC2;

import java.util.ArrayList;
import java.util.List;

public class LogicaMetodosC implements MetodoC, MetodosC2 {
    private List<Celulares> lista = new ArrayList<>();

    //Validar que el modelo no se repita
    @Override
    public void guardar(Celulares celular) {
        //Algoritmo
        //1. Ciclo para recorrer los registros de la lista
        //2. condicional -- if
        //3. bandera booleana
        boolean bandera = true;
        for (Celulares c : lista){
            if (c.getModelo().equals(celular.getModelo())){
                System.out.println("El modelo ya esta registrado!");
                bandera = false;
                break;
            }
        }
        if (bandera){
            lista.add(celular);
            System.out.println("Se guardo con éxito!");
        }
    }

    @Override
    public List<Celulares> mostrar() {
        return lista;
    }

    @Override
    public Celulares buscar(int indice) {
        return lista.get(indice);
    }

    @Override
    public void editar(int indice, Celulares celular) {
        lista.set(indice, celular);
    }

    @Override
    public void eliminar(int indice) {
        lista.remove(indice);
    }

    @Override
    public List<Celulares> buscarMarca(String marca) {
        List<Celulares> temp = lista.stream()
                //.limit(1)
                .filter(n -> n.getMarca().equalsIgnoreCase(marca))
                .toList();
        if (!temp.isEmpty()){
            return temp;
        }
        else return null;
    }

    @Override
    public Celulares buscarModelo(String modelo) {
        List<Celulares> temp = lista.stream()
                .limit(1)
                .filter(n -> n.getModelo().equalsIgnoreCase(modelo))
                .toList();
        if (!temp.isEmpty()){
            return temp.getFirst();
        }
        else return null;
    }

    @Override
    public void eliminarModelo(Celulares celulares) {
        lista.remove(celulares);
    }
}
