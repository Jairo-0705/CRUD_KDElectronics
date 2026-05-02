package com.mycompany.crud_kdelectronics.principal;

import com.mycompany.crud_kdelectronics.dao.ProductoDAO;
import com.mycompany.crud_kdelectronics.modelo.Producto;
import java.util.Scanner;

public class Main {

    public static void mostrarMenu() {
        System.out.println("\n===== CRUD KD-Electronics =====");
        System.out.println("1. Registrar producto");
        System.out.println("2. Consultar producto por codigo");
        System.out.println("3. Actualizar producto");
        System.out.println("4. Eliminar producto (logico)");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opcion: ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductoDAO dao = new ProductoDAO();
        int opcion;

        do {
            mostrarMenu();
            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {
                case 1:
                    Producto nuevo = new Producto();

                    System.out.print("Codigo del producto: ");
                    nuevo.setCodigoProducto(sc.nextLine());

                    System.out.print("Nombre: ");
                    nuevo.setNombre(sc.nextLine());

                    System.out.print("Descripcion: ");
                    nuevo.setDescripcion(sc.nextLine());

                    System.out.print("Precio base: ");
                    nuevo.setPrecioBase(Double.parseDouble(sc.nextLine()));

                    System.out.print("Precio de venta: ");
                    nuevo.setPrecioVenta(Double.parseDouble(sc.nextLine()));

                    System.out.print("Categoria: ");
                    nuevo.setCategoria(sc.nextLine());

                    System.out.print("Cantidad disponible: ");
                    nuevo.setCantidadDisponible(Integer.parseInt(sc.nextLine()));

                    nuevo.setEstado("Activo");

                    if (dao.crearProducto(nuevo)) {
                        System.out.println("Producto registrado correctamente.");
                    } else {
                        System.out.println("No se pudo registrar el producto.");
                    }
                    break;

                case 2:
                    System.out.print("Ingrese el codigo del producto a consultar: ");
                    String codigoConsulta = sc.nextLine();

                    Producto productoConsultado = dao.consultarProductoPorCodigo(codigoConsulta);

                    if (productoConsultado != null) {
                        System.out.println("\n--- Producto encontrado ---");
                        System.out.println("Codigo: " + productoConsultado.getCodigoProducto());
                        System.out.println("Nombre: " + productoConsultado.getNombre());
                        System.out.println("Descripcion: " + productoConsultado.getDescripcion());
                        System.out.println("Precio base: " + productoConsultado.getPrecioBase());
                        System.out.println("Precio venta: " + productoConsultado.getPrecioVenta());
                        System.out.println("Categoria: " + productoConsultado.getCategoria());
                        System.out.println("Cantidad disponible: " + productoConsultado.getCantidadDisponible());
                        System.out.println("Estado: " + productoConsultado.getEstado());
                    } else {
                        System.out.println("Producto no encontrado.");
                    }
                    break;

                case 3:
                    System.out.print("Ingrese el codigo del producto a actualizar: ");
                    String codigoActualizar = sc.nextLine();

                    Producto productoActualizar = dao.consultarProductoPorCodigo(codigoActualizar);

                    if (productoActualizar != null) {
                        System.out.print("Nuevo nombre: ");
                        productoActualizar.setNombre(sc.nextLine());

                        System.out.print("Nueva descripcion: ");
                        productoActualizar.setDescripcion(sc.nextLine());

                        System.out.print("Nuevo precio base: ");
                        productoActualizar.setPrecioBase(Double.parseDouble(sc.nextLine()));

                        System.out.print("Nuevo precio de venta: ");
                        productoActualizar.setPrecioVenta(Double.parseDouble(sc.nextLine()));

                        System.out.print("Nueva categoria: ");
                        productoActualizar.setCategoria(sc.nextLine());

                        System.out.print("Nueva cantidad disponible: ");
                        productoActualizar.setCantidadDisponible(Integer.parseInt(sc.nextLine()));

                        if (dao.actualizarProducto(productoActualizar)) {
                            System.out.println("Producto actualizado correctamente.");
                        } else {
                            System.out.println("No se pudo actualizar el producto.");
                        }
                    } else {
                        System.out.println("Producto no encontrado.");
                    }
                    break;

                case 4:
                    System.out.print("Ingrese el codigo del producto a eliminar lógicamente: ");
                    String codigoEliminar = sc.nextLine();

                    if (dao.eliminarLogicamenteProducto(codigoEliminar)) {
                        System.out.println("Producto marcado como inactivo correctamente.");
                    } else {
                        System.out.println("No se pudo realizar la eliminación logica.");
                    }
                    break;

                case 0:
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 0);

        sc.close();
    }
}