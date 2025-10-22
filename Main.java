package com.techlab.inicio.preEntrega;
import java.util.InputMismatchException;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args){

        //Iniciar Variables
        Scanner entrada = new Scanner(System.in);
        String buscar, nombre;
        int menu = 0, id, idProducto, stock,numeroDeProductos, cantidad, idPedido=1, idPedidos, idFactura, option=0;
        double precio, costo;
        ArrayList<Producto> productos = new ArrayList<>();
        ArrayList<Pedido> pedido = new ArrayList<>();
        ArrayList<Factura> factura = new ArrayList<>();

        //Ingreso de Datos de Prueba
        productos.add(new Producto("Cafe",4500,20));
        productos.add(new Producto("Chocolate",2000,10));
        productos.add(new Producto("Harina PAN",3500,12));
        productos.add(new Producto("Caramelo de Menta",500,100));

        System.out.println("*************************************************");
        System.out.println("********************INICIO***********************");
        System.out.println("*************************************************");

        //Menu
        while (menu != 99){
            System.out.println("");
            System.out.println("---------Menu Principal--------");
            System.out.println("-Agregar un Producto ------ (1)");
            System.out.println("-Listar Productos --------- (2)");
            System.out.println("-Buscar un Producto ------- (3)");
            System.out.println("-Actualizar un Producto --- (4)");
            System.out.println("-Eliminar un Producto ----- (5)");
            System.out.println("-Crear un Pedido ---------- (6)");
            System.out.println("-Lista los Pedidos -------- (7)");
            System.out.println("-Imprimir Factura --------- (8)");
            System.out.println("-Salir del sistema -------- (0)");
            System.out.println("-------------------------------");
            System.out.println(" ");
            System.out.println("Ingresar una opción: ....");
            menu = ingresoEntero();
            switch(menu){
                case 0:
                    menu= 99;
                    break;
                case 1:
                    System.out.println("Ingresar el nombre del producto: ....");
                    nombre = entrada.nextLine();
                    System.out.println("Ingresar el precio del producto: ....");
                    precio = ingresoDouble();
                    System.out.println("Ingresar el stock del producto: ....");
                    stock = ingresoEntero();
                    productos.add(new Producto(nombre, precio, stock));
                    break;

                case 2:
                    Producto.mostrarProductos(productos);
                    break;
                case 3:
                    System.out.println("Ingresar Producto a buscar:   ");
                    buscar = entrada.nextLine();
                    Producto.buscadorProductos(productos,buscar);
                    break;
                case 4:
                    System.out.println("Ingresar ID del Producto a buscar:   ");
                    id = ingresoEntero();
                    Producto.actualizarProductos(productos,id);
                    break;
                case 5:
                    System.out.println("Ingresar ID del Producto a eliminar:   ");
                    id = ingresoEntero();
                    Producto.eliminarProducto(productos,id);
                    break;
                case 6:
                    costo = 0;
                    System.out.println("Cuantos productos desea agregar:   ");
                    numeroDeProductos = entrada.nextInt();
                    Producto.mostrarProductos(productos);
                    for(int i=0; i < numeroDeProductos; i++){
                        System.out.println("Ingresar ID del Producto a agregar:   ");
                        idProducto = ingresoEntero();
                        System.out.println("Ingresar la cantidad de Producto a agregar:   ");
                        cantidad = ingresoEntero();
                        if(Producto.verificarStock(productos,idProducto, cantidad) == true){
                            pedido.add(new Pedido(idPedido,idProducto, cantidad));
                            costo = costo + Producto.calcularCosto(productos,idProducto, cantidad);
                        }
                    }
                    factura.add(new Factura(idPedido, costo));
                    idPedido++;
                    break;
                case 7:
                    System.out.println("Ingresar ID del Pedido:   ");
                    idPedidos = ingresoEntero();
                    Pedido.mostrarPedido(pedido,idPedidos, productos);
                    break;
                case 8:
                    System.out.println("Ingresar ID de la factura a Mostrar:   ");
                    idFactura = ingresoEntero();
                    Factura.mostrarFactura(factura,idFactura, pedido, productos);
                    break;
                default:
            }
        }
        entrada.close();
        System.out.println("********************FIN***********************");
        System.out.println("**********************************************");
    }

    public static int ingresoEntero(){
        int entero=100;
        Scanner entrada = new Scanner(System.in);
        boolean valid = false;
        while (!valid) {
            System.out.print("Ingrese un valor Entero: ...");
            try {
                entero = entrada.nextInt();
                valid = true;
            } catch (InputMismatchException e) {
                System.out.println("ERROR! Por favor ingrese un número entero.");
                entrada.nextLine();
            }
        }
        return entero;
    }

    public static double ingresoDouble(){
        double doble=0.1;
        Scanner entrada = new Scanner(System.in);
        boolean valid = false;
        while (!valid) {
            try {
                doble = entrada.nextDouble();
                valid = true;
            } catch (InputMismatchException e) {
                System.out.println("ERROR! Por favor ingrese un número double.");
                entrada.nextLine();
            }
        }
        return doble;
    }

}
