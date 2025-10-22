package com.techlab.inicio.preEntrega;


import java.util.ArrayList;

public class Pedido {

    private int idPedido, contador=1, producto, cantidad;


    public Pedido(int idPedido, int idProducto,int cantidad){
        this.producto = idProducto;
        this.cantidad =  cantidad;
        this.idPedido = idPedido;
    }

    static void mostrarPedido(ArrayList<Pedido> pedido, int idPedidos,ArrayList<Producto> productos){
        System.out.println("---------Listado de Productos------------");
        for(Pedido objeto : pedido) {
            if(objeto.obtenerId() == idPedidos) {
                System.out.println("Producto: "+Producto.buscarNombre(productos,objeto.obtenerIdProducto())+" Cantidad: "+objeto.obtenerCantidad()+" Costo: "+Producto.buscarCosto(productos,objeto.obtenerIdProducto())*objeto.obtenerCantidad());
            }
        }
        System.out.println("-----------------------------------------");
    }

    public int obtenerId(){
        return idPedido;
    }

    public int obtenerIdProducto(){
        return producto;
    }

    public int obtenerCantidad(){
        return cantidad;
    }

    @Override
    public String toString() {
        return "Nro Pedido: "+this.idPedido+" Producto: "+this.producto+" Cantidad: "+this.cantidad+".";
    }
}
