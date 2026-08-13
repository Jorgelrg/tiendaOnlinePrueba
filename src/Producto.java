/////////////////////////////////////////producto/////////////////////////////////////////////////////

public class Producto {
    //Atributos
    private String nombre;
    private int    id;
    private double precio;
    private int    stock;

    // Constructor
    public Producto(String nombre, int id, double precio, int stock){
        this.nombre = nombre;
        this.id     = id;
        this.precio = precio;
        this.stock =  stock;
    }

    //Métodos


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre +
                "\nID: " + id +
                "\nPrecio: " + precio +
                "\nStock: " + stock;
    }
}





