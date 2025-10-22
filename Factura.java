package com.techlab.inicio.preEntrega;

import java.util.ArrayList;

public class Factura {

    private int idFactura, idPedido, idCliente, contador=1;
    private double costoTotal=0;

    public Factura(int idPedido, double costo){
        this.idFactura = contador++;
        this.idPedido = idPedido;
        this.costoTotal =  costo;

    }

    class impuesto extends Factura {
        public impuesto(int idPedido, double costo) {
            super(idPedido, costo);
            double iva = 0.12;
            costo = (costo*0.12)+costo;
        }
    }

    static void mostrarFactura(ArrayList<Factura> facturas, int idFactura, ArrayList<Pedido> pedido,ArrayList<Producto> productos){
        for(Factura objeto : facturas) {
            if(objeto.obtenerId() == idFactura) {
                System.out.println("++++++++++FACTURA+++++++++++++++++++++++++");
                System.out.println("Número de Factura: "+objeto.obtenerId());
                Pedido.mostrarPedido(pedido,objeto.obtenerIdPedido(), productos);
                System.out.println("Costo Total a pagar: "+objeto.obtenerCosto()+"$.");
                System.out.println("++++++++++++++++++++++++++++++++++++++++++");
            }
        }
    }

    public int obtenerId(){
        return idFactura;
    }

    public int obtenerIdPedido(){
        return idPedido;
    }

    public double obtenerCosto(){
        return costoTotal;
    }

    @Override
    public String toString() {
        return "Factura Nro.: "+this.idFactura+" Pedido: "+this.idPedido+" CostoTotal: "+this.costoTotal+".";
    }
}
