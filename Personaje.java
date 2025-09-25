public class Personaje extends Reino{
    private String nombre;
    private Integer edad;

public Personaje (Integer cantidahab, String aspectocomun, String formaactuar, String nombre, Integer edad ){
    super(cantidahab, aspectocomun, formaactuar);
    this.nombre = nombre;
    this.edad = edad;
}

public String getNombre() {
    return nombre;
}

public Integer getEdad() {
    return edad;
}
}