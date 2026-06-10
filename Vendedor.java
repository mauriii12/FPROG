public class Vendedor extends Cliente {
 
    private int IdVenta;

    public Vendedor(String Nombre, int Dni, String Telefono, String Correo, int IdVenta) {
        super(Nombre, Dni, Telefono, Correo);
        this.IdVenta = IdVenta;
    }

    public int getIdVenta(){
        return this.IdVenta;
    }

    public int setIdVenta(int IdVenta){
        this.IdVenta = IdVenta;
        return this.IdVenta;
    }


   
    
    
}
