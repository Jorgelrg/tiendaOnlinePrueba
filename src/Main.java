import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        //variables
        String nombre;
        int id;
        double precio;
        int stock;

        Inventario producto1Inventario = new Inventario();


        inicioBucle:
        while (true){

            System.out.println("╔════════════════════════════════════════════════╗");
            System.out.println("║           Bienvenido a tiendaOnline            ║");
            System.out.println("╠════════════════════════════════════════════════╣");
            System.out.println("║                    Menú                        ║");
            System.out.println("╠════════════════════════════════════════════════╣");
            System.out.println("║          [1] Agregar Productos                 ║");
            System.out.println("║          [2] Mostrar  Productos                ║");
            System.out.println("║          [3] Buscar  Productos                 ║");
            System.out.println("║          [4] Actualizar Productos              ║");
            System.out.println("║          [5] Eliminar Productos                ║");
            System.out.println("║          [6] Salir                             ║");
            System.out.println("╠════════════════════════════════════════════════╣");
            System.out.println("║               Elige una opción                 ║");
            System.out.println("╚════════════════════════════════════════════════╝");

            int opcionMenu = teclado.nextInt();
            switch (opcionMenu){
                case 1:
                    System.out.println("1. Agregar Productos");
                    System.out.println("Ingresa el nombre del producto: ");
                    teclado.nextLine();
                    nombre = teclado.nextLine();
                    System.out.println("Ingresa el Id");
                    id = teclado.nextInt();
                    System.out.println("Ingresa el precio");
                    precio = teclado.nextDouble();
                    System.out.println("Ingresa el stock disponible");
                    stock = teclado.nextInt();
                    Producto productoNuevo = new Producto(nombre, id, precio, stock);
                    producto1Inventario.agregarProducto(productoNuevo);
                    System.out.println("Producto agregado exitosamente");


                    break;

                case 2:
                    System.out.println("2. Mostrar Productos");
                    producto1Inventario.mostrarProductos();
                    break;

                case 3:
                    System.out.println("3. Buscar Productos");
                    System.out.println("Ingresa el Id del producto");
                    id = teclado.nextInt();
                    Producto productoBuscado = producto1Inventario.buscarProducto(id);
                    if (productoBuscado == null){
                        System.out.println("Producto no encontrado, revisa el id");
                    }
                    else {
                        System.out.println(productoBuscado);
                    }
                    break;

                case 4:
                    System.out.println("4. Actualizar Productos");
                    System.out.println("Ingrese el Id del producto");
                    id = teclado.nextInt();
                    System.out.println("Ingrese el nuevo Precio");
                    precio = teclado.nextDouble();
                    System.out.println("Ingrese el nuevo Stock");
                    stock = teclado.nextInt();
                    System.out.println(producto1Inventario.actualizarProducto(id,precio,stock));

                    break;

                case 5:
                    System.out.println("5. Eliminar Productos");
                    System.out.println("Ingresa el Id del producto");
                    id = teclado.nextInt();
                    Producto productoEliminado = producto1Inventario.eliminarProducto(id);
                    if(productoEliminado == null){
                        System.out.println("No existe el producto, revisa el id");
                    }
                    else {
                        System.out.println("Producto Eliminado correctamente");
                    }
                    break;


                case 6:
                    System.out.println("Saliendo...");
                    break inicioBucle;

                default:
                    System.out.println("Opcion no reconocida");
                    break;
            }
        }

        teclado.close();
    }
}


