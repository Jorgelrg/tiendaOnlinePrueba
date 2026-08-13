
///////////////////////////////////////////inventario//////////////////////////////////////////////

import java.util.ArrayList;

public class Inventario {

    private ArrayList<Producto> productos;

    public Inventario() {
        productos = new ArrayList<>();
    }

    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    public void mostrarProductos(){
        for (Producto p : productos) {
            System.out.println(p);
        }
    }

    public Producto buscarProducto(int id){
        for (Producto p : productos) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public String actualizarProducto(int id, double precio, int stock){
        for (Producto p : productos) {
            if (p.getId() == id) {
                p.setPrecio(precio);
                p.setStock(stock);
                return "Producto actualizado correctamente";
            }
        }
        return "Producto no encontrado, revisa el id";
    }

    public Producto eliminarProducto(int id){
        for (Producto p : productos) {
            if (p.getId() == id) {
                productos.remove(p);
                return p;
            }
        }
        return null;
    }
}