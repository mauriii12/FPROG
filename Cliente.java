public class Cliente {
    private String Nombre;
    private int Dni;
    private String Telefono;
    private String Correo;

    public Cliente(String Nombre,int Dni,String Telefono,String Correo){
        this.Nombre = Nombre;
        this.Dni = Dni;
        this.Telefono = Telefono;
        this.Correo = Correo;
    }

    public String getNombre(){
        return this.Nombre;
    }
    public String setNombre(String Nombre){
        this.Nombre =Nombre;
        return this.Nombre;
    }

    public int getDni(){
        return this.Dni;
    }

    public int setDni(int Dni){
        this.Dni = Dni;
        return this.Dni;
    }

    public String getTelefono(){
        return this.Telefono;

    }

    public String setTelefono(String Telefono){
        this.Telefono = Telefono;
        return this.Telefono;
    }
    public String getCorreo(){
        return this.Correo;
    }

    public String setCorreo(String Correo){
        this.Correo = Correo;
        return this.Correo;
    }

}
