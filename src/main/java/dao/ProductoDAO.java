package com.mycompany.crud_kdelectronics.dao;

import com.mycompany.crud_kdelectronics.conexion.ConexionBD;
import com.mycompany.crud_kdelectronics.modelo.Producto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProductoDAO {

    public boolean crearProducto(Producto producto) {
        String sql = "INSERT INTO productos (codigo_producto, nombre, descripcion, precio_base, precio_venta, categoria, cantidad_disponible, estado) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, producto.getCodigoProducto());
            ps.setString(2, producto.getNombre());
            ps.setString(3, producto.getDescripcion());
            ps.setDouble(4, producto.getPrecioBase());
            ps.setDouble(5, producto.getPrecioVenta());
            ps.setString(6, producto.getCategoria());
            ps.setInt(7, producto.getCantidadDisponible());
            ps.setString(8, "Activo");

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Error al crear producto: " + e.getMessage());
            return false;
        }
    }

    public Producto consultarProductoPorCodigo(String codigo) {
        String sql = "SELECT * FROM productos WHERE codigo_producto = ?";
        Producto producto = null;

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, codigo);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                producto = new Producto();
                producto.setCodigoProducto(rs.getString("codigo_producto"));
                producto.setNombre(rs.getString("nombre"));
                producto.setDescripcion(rs.getString("descripcion"));
                producto.setPrecioBase(rs.getDouble("precio_base"));
                producto.setPrecioVenta(rs.getDouble("precio_venta"));
                producto.setCategoria(rs.getString("categoria"));
                producto.setCantidadDisponible(rs.getInt("cantidad_disponible"));
                producto.setEstado(rs.getString("estado"));
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar producto: " + e.getMessage());
        }

        return producto;
    }

    public boolean actualizarProducto(Producto producto) {
        String sql = "UPDATE productos SET nombre = ?, descripcion = ?, precio_base = ?, precio_venta = ?, categoria = ?, cantidad_disponible = ? WHERE codigo_producto = ?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, producto.getNombre());
            ps.setString(2, producto.getDescripcion());
            ps.setDouble(3, producto.getPrecioBase());
            ps.setDouble(4, producto.getPrecioVenta());
            ps.setString(5, producto.getCategoria());
            ps.setInt(6, producto.getCantidadDisponible());
            ps.setString(7, producto.getCodigoProducto());

            int filas = ps.executeUpdate();
            return filas > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar producto: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminarLogicamenteProducto(String codigo) {
        String sql = "UPDATE productos SET estado = 'Inactivo' WHERE codigo_producto = ?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, codigo);
            int filas = ps.executeUpdate();
            return filas > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar lógicamente el producto: " + e.getMessage());
            return false;
        }
    }
}