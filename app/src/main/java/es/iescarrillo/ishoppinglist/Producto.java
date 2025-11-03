package es.iescarrillo.ishoppinglist;

import java.io.Serializable;
import java.util.ArrayList;

public class Producto implements Serializable {
    public static ArrayList<Producto> listaProductos = new ArrayList<Producto>();

    private int id;
    private String nombreProducto;
    private String notaInformativa;
    private boolean estadoCompra;

    public Producto(String nombreProducto, String notaInformatica, boolean estadoCompra) {
        this.id = generarNuevoId();
        this.nombreProducto = nombreProducto;
        this.notaInformativa = notaInformatica;
        this.estadoCompra = estadoCompra;
    }

    public int getId() {
        return id;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public String getNotaInformativa() {
        return notaInformativa;
    }

    public boolean isEstadoCompra() {
        return estadoCompra;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public void setNotaInformativa(String notaInformativa) {
        this.notaInformativa = notaInformativa;
    }

    public void setEstadoCompra(boolean estadoCompra) {
        this.estadoCompra = estadoCompra;
    }

    /**
     * Devuelve una representación en texto del producto,
     * mostrando su ID, nombre y si está pendiente o no.
     */
    @Override
    public String toString() {
        String estado = estadoCompra ? "Pendiente" : "Comprado";
        return id + " - " + nombreProducto + " (" + estado + ")";
    }

    /**
     * Devuelve una lista con los productos que están pendientes de compra.
     *
     * @return Lista de productos con estadoCompra = true
     */
    public static ArrayList<Producto> listarProductosPendientes() {
        ArrayList<Producto> listaProductosPendientes = new ArrayList<Producto>();
        for (Producto producto : Producto.listaProductos) {
            if (producto.isEstadoCompra()) {
                listaProductosPendientes.add(producto);
            }
        }
        return listaProductosPendientes;
    }

    /**
     * Devuelve una lista con los productos que ya no están pendientes de compra.
     *
     * @return Lista de productos con estadoCompra = false
     */
    public static ArrayList<Producto> listarProductosNoPendientes() {
        ArrayList<Producto> listaProductosPendientes = new ArrayList<Producto>();
        for (Producto producto : Producto.listaProductos) {
            if (!producto.isEstadoCompra()) {
                listaProductosPendientes.add(producto);
            }
        }
        return listaProductosPendientes;
    }

    /**
     * Genera un nuevo ID único para cada producto basándose en el ID más alto existente.
     *
     * @return Nuevo ID incrementado
     */
    private static int generarNuevoId() {
        int maxId = 0;
        for (Producto p : listaProductos) {
            if (p.getId() > maxId) {
                maxId = p.getId();
            }
        }
        return maxId + 1;
    }




}
