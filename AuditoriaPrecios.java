public class AuditoriaPrecios  {
    private String IdAuditoria;
    private float  PrecioViejo;
    private float PrecioNuevo;
    private String FechaCambio;
    private String PatenteCambio;
    
    public AuditoriaPrecios(String Patente,String IdAuditoria,Float PrecioViejo,float PrecioNuevo,String FechaCambio,String PatenteCambio){

        this.IdAuditoria = IdAuditoria;
        this.PrecioViejo = PrecioViejo;
        this.PrecioNuevo = PrecioNuevo;
        this.FechaCambio = FechaCambio;
        this.PatenteCambio = PatenteCambio;
     
    }

    public String getIdAuditoria(){
        return this.IdAuditoria;
    }
    public String setIdAuditoria(String IdAuditoria){
        this.IdAuditoria = IdAuditoria;
        return this.IdAuditoria;
    }

    public float getPrecioViejo(){
        return this.PrecioViejo;
    }
    public float setPrecioViejo(float PrecioViejo){
        this.PrecioViejo = PrecioViejo;
        return this.PrecioViejo;
    }

    public float getPrecioNuevo(){
        return this.PrecioNuevo;
    }
    public float setPrecioNuevo(float PrecioNuevo){
        this.PrecioNuevo = PrecioNuevo;
        return this.PrecioNuevo;
    }

    public String getFechaCambio(){
        return this.FechaCambio;
    }
    public String setFechaCambio(String FechaCambio){
        this.FechaCambio = FechaCambio;
        return this.FechaCambio;
    }

    public String getPatenteCambio(){
        return this.PatenteCambio;
    }
    public String setPatenteCambio(String PatenteCambio){
        this.PatenteCambio = PatenteCambio;
        return this.PatenteCambio;
    }
}

