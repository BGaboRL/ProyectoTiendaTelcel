package main;

import dominio.Celulares;
import implementacion.LogicaMetodosC;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = null;
        String marca;
        String modelo;
        float precio;
        int stock, menuPrin, indice;

        Celulares celular = null;
        LogicaMetodosC imp = new LogicaMetodosC();

        do {
            System.out.println("Menu Principal");
            System.out.println("1. Alta");
            System.out.println("2. Mostrar");
            System.out.println("3. Buscar");
            System.out.println("4. Editar");
            System.out.println("5. Eliminar");

            System.out.println("6. Buscar por marca");
            System.out.println("7. Buscar por modelo");
            System.out.println("8. Editar buscando por modelo"); //Se pude editar el precio
            System.out.println("9. Eliminar buscando por modelo");
            System.out.println("10. Salir");

            sc = new Scanner(System.in);
            menuPrin = sc.nextInt();

            switch (menuPrin){
                case 1:
                    try {
                        System.out.println("Ingresa la marca");
                        sc = new Scanner(System.in);
                        marca = sc.nextLine();

                        System.out.println("Ingresa el modelo");
                        sc = new Scanner(System.in);
                        modelo = sc.nextLine();

                        System.out.println("Ingresa el precio");
                        sc = new Scanner(System.in);
                        precio = sc.nextFloat();

                        System.out.println("Ingresa el stock");
                        sc = new Scanner(System.in);
                        stock = sc.nextInt();

                        celular = new Celulares(marca, modelo, precio, stock);
                        imp.guardar(celular);
                    }catch (Exception e){
                        System.out.println("Error al guardar " + e.getMessage());
                    }
                    break;
                case 2:
                    if (!imp.mostrar().isEmpty()) {
                        System.out.println(imp.mostrar());
                    }
                    else {
                        System.out.println("No hay registros en la lista!");
                    }
                    break;
                case 3:
                    if (!imp.mostrar().isEmpty()){
                        try{
                            System.out.println("Ingresa el indice del registro a buscar");
                            sc = new Scanner(System.in);
                            indice = sc.nextInt();

                            //Buscar
                            celular = imp.buscar(indice);
                            System.out.println("Registro encontrado: " + celular);
                        }catch (Exception e){
                            System.out.println("Ese registro no existe!");
                        }
                    } else {
                        System.out.println("No hay registros en la lista!");
                    }
                    break;
                case 4:
                    if (!imp.mostrar().isEmpty()){
                        try {
                            System.out.println("Ingrese el indice del registro a editar");
                            sc = new Scanner(System.in);
                            indice = sc.nextInt();

                            //Buscar
                            celular = imp.buscar(indice);
                            System.out.println("Se encontró: " + celular);

                            //Editar
                            System.out.println("Ingrese la nueva marca");
                            sc = new Scanner(System.in);
                            marca = sc.nextLine();
                                //Actualizar el objeto
                            celular.setMarca(marca);
                                //Actualizar en la lista
                            imp.editar(indice, celular);
                            System.out.println("Se edito con éxito!");

                        } catch (Exception e){
                            System.out.println("No se encontraron registros para editar!");
                        }
                    }else {
                        System.out.println("No hay registros para editar!");
                    }
                    break;
                case 5:
                    if (!imp.mostrar().isEmpty()) {
                        try {
                            System.out.println("Ingrese el indice del registro a eliminar");
                            sc = new Scanner(System.in);
                            indice = sc.nextInt();

                            //Eliminacion
                            imp.eliminar(indice);
                            System.out.println("Eliminado correctamente!");
                        } catch (Exception e) {
                            System.out.println("No existe este registro!");
                        }
                    } else {
                        System.out.println("No existen registros!");
                    }
                    break;
                case 6:
                    if (!imp.mostrar().isEmpty()) {
                        System.out.println("Ingrese la marca que desea buscar");
                        sc = new Scanner(System.in);
                        marca = sc.nextLine();

                        if (imp.buscarMarca(marca) == null){
                            System.out.println("No se encontró el registro!");
                        } else { System.out.println("Se encontró: " + imp.buscarMarca(marca)); }

                    } else { System.out.println("No existen registros!"); }

                    break;
                case 7:
                    if (!imp.mostrar().isEmpty()) {
                        System.out.println("Ingrese el modelo que desea buscar");
                        sc = new Scanner(System.in);
                        modelo = sc.nextLine();

                        celular = imp.buscarModelo(modelo);
                        if (celular == null){
                            System.out.println("No se encontró el registro!");
                        } else { System.out.println("Se encontró: " + celular); }

                    } else { System.out.println("No existen registros!"); }

                    break;
                case 8:
                    if (!imp.mostrar().isEmpty()) {
                        System.out.println("Ingrese el modelo que desea editar");
                        sc = new Scanner(System.in);
                        modelo = sc.nextLine();

                        celular = imp.buscarModelo(modelo);
                        if (celular == null){
                            System.out.println("No se encontró el registro que a editar!");
                        } else {
                            System.out.println("Se encontró: " + celular);

                            System.out.println("Ingrese el nuevo precio");
                            sc = new Scanner(System.in);
                            precio = sc.nextFloat();

                            celular.setPrecio(precio);
                            System.out.println("Editado: " + celular);
                        }

                    } else { System.out.println("No existen registros!"); }

                    break;
                case 9:
                    if (!imp.mostrar().isEmpty()) {
                        System.out.println("Ingrese la modelo que desea eliminar");
                        sc = new Scanner(System.in);
                        modelo = sc.nextLine();

                        if (imp.buscarModelo(modelo) == null){
                            System.out.println("No se encontró el registro!");
                        } else {
                            celular = imp.buscarModelo(modelo);
                            imp.eliminarModelo(celular);
                            System.out.println("Se encontró y elimino el registro");
                            System.out.println(imp.mostrar());
                        }

                    } else { System.out.println("No existen registros!"); }

                    break;
            }
        }while (menuPrin != 10);
    }
}

