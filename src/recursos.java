
public class recursos {
    private String nombre;
    private int cantidad;

    public recursos(String nombre, int cantidad) {
        this.nombre = nombre;
        this.cantidad = cantidad;
    }

    public boolean usar(float cantidad){
    if(cantidad<=this.cantidad){
        this.cantidad-=cantidad;
        return true;

    }
    return false;

    }

    public String toString(){
        return String.format("el recurso seleccionado es: nombre: %s | cantidad: %d",this.nombre,this.cantidad);
    }


}
