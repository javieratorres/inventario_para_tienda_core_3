import com.clases.ComputadoraPortatil;
import com.clases.Televisor;
import com.clases.TiendaElectronica;

public class Application {

    public static void main(String[] args) {
        TiendaElectronica tienda = new TiendaElectronica();

        //Instancia objetos de diferentes tipos de productos electrónicos y agrégalos al inventario de la tienda
        Televisor tv1 = new Televisor("Smart TV Samsung", 450000, 3, 55, "4K UHD");
        Televisor tv2 = new Televisor("LG OLED", 800000, 2, 65, "8K UHD");

        ComputadoraPortatil laptop1 = new ComputadoraPortatil("MacBook Air", 1200000, 4, "Apple", "16GB", 12345);
        ComputadoraPortatil laptop2 = new ComputadoraPortatil("HP Pavilion", 700000, 1, "HP", "8GB", 67890);
        
        // Agregar productos a la tienda
        tienda.agregarProducto(tv1);
        tienda.agregarProducto(tv2);
        tienda.agregarProducto(laptop1);
        tienda.agregarProducto(laptop2);

        // Mostrar productos disponibles
        System.out.println("----- Inventario inicial -----");
        tienda.mostrarProductos();



        //Realizar algunas ventas y verifica que la cantidad disponible de los productos se actualice correctamente.
        System.out.println("------- Realizando ventas-----");
        tienda.realizarVenta("MacBook Air");
        tienda.realizarVenta("LG OLED");
        tienda.realizarVenta("LG OLED");
        tienda.realizarVenta("LG OLED"); 




        //Muestra todos los productos disponibles en el inventario para verificar que se agregaron correctamente.
        System.out.println("---------Inventario actualizado--------");
        tienda.mostrarProductos();
    }
}