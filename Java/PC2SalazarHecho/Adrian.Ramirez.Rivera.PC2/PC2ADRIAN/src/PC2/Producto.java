package PC2;

/**
 *
 * @author ADRIAN JOSE FELIX RAMIREZ RIVERA
 */
public abstract class Producto implements ProductoElectronico{
    private String codigo;
    private String nombre;
    private String marca;
    private String modelo;
    private int precio;
    private int stock;

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    
    public abstract void reservar();
    public abstract void almacenar();
    public abstract void reportarInfo();
}
