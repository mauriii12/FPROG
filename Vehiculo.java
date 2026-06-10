public class Vehiculo {

    private String Patente;
    private String Nombre;
    private String Color;
    private String Modelo;
    private float Precio;
    private int Stock;

    public Vehiculo(String Patente,String Nombre,String Color,String Modelo,Float Precio,int Stock){

        this.Patente = Patente;
        this.Nombre = Nombre;
        this.Color = Color;
        this.Modelo = Modelo;
        this.Precio = Precio;
        this.Stock = Stock;
    }

    public String getPatente(){
        return this.Patente;
    }
    public String setPatente(String Patente){
        this.Patente = Patente;
        return this.Patente;
    }

    public String getNombre(){
        return this.Nombre;
    }

    public String setNombre(String Nombre){
        this.Nombre = Nombre;
        return this.Nombre;
    }

    public String  getColor(){
        return this.Color;
    }
    public String setColor(String Color){
        this.Color = Color;
        return this.Color;
    }

    public String getModelo(){
        return this.Modelo;
    }

    public String setModelo(String Modelo){
        this.Modelo = Modelo;
        return this.Modelo;
    }

    public Float getPrecio(){
        return this.Precio;
    }

    public Float setPrecio(float Precio){
        this.Precio = Precio;
        return this.Precio;
    }

    public int getStock(){
        return this.Stock;
    }

    public int setStock(int Stock){
        this.Stock = Stock;
        return this.Stock;
    }

    
}