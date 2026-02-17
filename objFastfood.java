public class objFastfood {
    private String tipoComida;
    private String tamaño;
    private String descripcion;
    private double precio;
    
    public objFastfood(String tipoComida, String tamaño, String descripcion, double precio){
        this.tipoComida=tipoComida;
        this.tamaño=tamaño;
        this.descripcion=descripcion;
        this.precio=precio;
    }

    public String getTipoComida(){
        return tipoComida;
    }
    public String gettamaño(){
        return tamaño;
    }
    public String getDesripcion(){
        return descripcion;
    }
    public double getPrecio(){
        return precio;
    }
    
    public void setTipoComida(String tipoComida){
        this.tipoComida=tipoComida;
    }
    public void setTamaño(String tamaño){
        this.tamaño=tamaño;
    }
    public void setDescripcion(String descripcion){
        this.descripcion=descripcion;
    }
    public void setPrecio(double precio){
        this.precio=precio;
    }

    public void mostrarFastfood(){
        System.out.println("");
    }


}


