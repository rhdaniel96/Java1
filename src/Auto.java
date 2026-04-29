public class Auto {
    //atributos
    private String patente;
    private int año;
    private String marca;
    private String modelo;

    //constructor de la clase
    //es el metodo que puede guardar
    // se ejecuta con alt+Insert

    public Auto() {
    }

    //accesadores y mutadores
        //metodo que nos permite guardar caracteristicas
        // El mutador es un filtro que recibe el dato del
        // user y decide si este va a entrar
        // alt + Insert -> Setter


    public void setPatente(String patente) {
        this.patente = patente;
    }

    public void setAño(int año) {
        if (año >=2018 && año <=2026){
            this.año = año;
        }else{
            System.out.println("Error en ingreso de año");
        }

    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    // alt + insert -> Getter -> nos devuelve informacion


    public String getPatente() {
        return patente;
    }

    public int getAño() {
        return año;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }
}

// Se hacen privados los atributos para que le informacion
// ingresada sea correcta, siempre hay que pensar que el
// usuario puede ingresar errores