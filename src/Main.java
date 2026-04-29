//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    System.out.println("Automotora");
    int año=0;
    String patente="";
    String marca,modelo;
    // comentario
    try {
        Auto papu= new  Auto();
        Scanner teclado = new Scanner(System.in);
        System.out.println("Ingrese Año: ");
        año = teclado.nextInt();
        System.out.println("Ingrese Patente: ");
        patente = teclado.next();
        System.out.println("Ingrese Modelo");
        modelo = teclado.next();
        System.out.println("Ingrese Marca");
        marca = teclado.next();
        papu.setAño(año);
        papu.setPatente(patente);
        papu.setModelo(modelo);
        papu.setMarca(marca);


    } catch (Exception e) {
        System.out.println("error simio");
    }finally {
        System.out.println("Fin proceso");
    }

}
