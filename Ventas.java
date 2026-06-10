public class Ventas {
    private int CantidadVentas;
    private String Fecha;

    public int getCantidadVentas(){
        return this.CantidadVentas;
    }
    public int setCantidadVentas(int CantidadVentas){
        this.CantidadVentas = CantidadVentas;
        return CantidadVentas;
    }
    
    public String getFecha(){
        return this.Fecha;
    }

    public String setFecha(String Fecha){
        this.Fecha = Fecha;
        return this.Fecha;
    }
}
