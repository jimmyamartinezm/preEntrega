package com.techlab.inicio.preEntrega;

import java.util.ArrayList;
import java.util.Scanner;

public class Producto {

    private int id;
    private static int contador= 1;
    private String nombre;
    private double precio;
    private int stock;
    static Scanner entrada = new Scanner(System.in);

    public Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.setPrecio(precio);
        this.setStock(stock);
        this.id = contador++;
    }

    static void mostrarProductos(ArrayList productos){
        System.out.println("++++++++++LISTADO DE PRODUCTOS+++++++++++");
        for(int i=0; i < productos.size(); i++) {
            System.out.println(productos.get(i));
        }
        System.out.println("++++++++++++++++++++++++++++++++++++++++++");
    }

    public static void buscadorProductos(ArrayList<Producto> productos, String buscar) {
        for(Producto objeto : productos) {
            if(objeto.obtenerNombre().equalsIgnoreCase(buscar)){
                System.out.println("SI");
            }
        }
    }

   public static double calcularCosto(ArrayList<Producto> productos,int idProducto,int cantidad){
        double costoProducto = 0;
       for(Producto objeto : productos) {
           if(objeto.obtenerId() == idProducto){
               costoProducto = objeto.getPrecio() * cantidad;
           }
       }
        return costoProducto;
    }

    public static void actualizarProductos(ArrayList<Producto> productos, int id) {
        for(Producto objeto : productos) {
            if(objeto.obtenerId() == id){
                System.out.println("Ingresar (1) para modificar Precio o (2) para modificar Stock....");
                 int buscar = entrada.nextInt();
                 if(buscar == 1){
                     System.out.println("Ingresar precio actualizado...");
                     double precio = entrada.nextDouble();
                     if(precio > 0){
                         objeto.setPrecio(precio);
                         System.out.println("Precio actualizado correctamente.");
                     }else{
                         System.out.println("Valor invalido, por favor intente de nuevo.");
                     }

                 } else if (buscar == 2) {
                     System.out.println("Ingresar stock actualizado...");
                     int stock = entrada.nextInt();
                     if(stock > 0){
                         objeto.setStock(stock);
                         System.out.println("Stock actualizado correctamente.");
                     }else{
                         System.out.println("Valor invalido, por favor intente de nuevo.");
                     }
                 }else{
                     System.out.println("Opción Invalida, intentar de nuevo.");
                 }

            }else{
                System.out.println("El producto ingresado no existe.");
            }
        }
    }

    public static void eliminarProducto(ArrayList<Producto> productos, int id) {
        for(Producto objeto : productos) {
            if(objeto.obtenerId() == id){
                System.out.println("Por favor confirmar eliminación.. (S) Si o (N) No..");
                String opcion = entrada.nextLine();
                if(opcion.equalsIgnoreCase("s")){
                    productos.remove(objeto);
                    System.out.println("El producto fue eliminado satisfactoriamente.");
                }else{
                    System.out.println("El producto no fue eliminado.");
                }
            }else{
                break;
            }
        }
        //System.out.println("El producto ingresado no existe.");
    }


    public String obtenerNombre(){
        return nombre;
    }

    public static String buscarNombre(ArrayList<Producto> productos,int idProducto) {
        String resultado = "";
        for (Producto objeto : productos) {
            if (objeto.obtenerId() == idProducto) {
                resultado=  objeto.obtenerNombre();
            }
        }
        return resultado;
    }

    public static double buscarCosto(ArrayList<Producto> productos,int idProducto) {
        double resultado = 0;
        for (Producto objeto : productos) {
            if (objeto.obtenerId() == idProducto) {
                resultado=  objeto.getPrecio();
            }
        }
        return resultado;
    }

    public int obtenerId(){
        return id;
    }

    public double getPrecio(){
        return precio;
    }

    private void setPrecio(double precio){
        if(precio > 0) {
            this.precio = precio;
        }
    }

    private void setStock(int stock){
        if(stock > 0){
            this.stock =  stock;
        }
    }

    public static boolean verificarStock(ArrayList<Producto> productos, int id, int cantidad){
        boolean bandera = false;
        for(Producto objeto : productos) {
            if(objeto.obtenerId() == id){
                if(objeto.stock >cantidad){
                    objeto.setStock(objeto.stock-cantidad);
                    bandera = true;
                }else{
                    System.out.println("El stock es insuficiente para procesar el pedido.");
                   bandera = false;
                }
            }
        }
        return bandera;
    }

    @Override
    public String toString() {
        return "ID "+this.id+" Nombre: "+this.nombre+" Precio: "+this.precio+" Stock: "+this.stock+".";
    }

}
