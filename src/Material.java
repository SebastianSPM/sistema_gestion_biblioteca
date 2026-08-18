public abstract class Material implements Catalogable {
    protected String codigo;
    protected String titulo;
    protected int anio;
    protected boolean disponible;

    public Material(String codigo, String titulo, int anio, boolean disponible){
        this.codigo = codigo;
        this.titulo = titulo;
        this.anio = anio;
        this.disponible = disponible;
    }

    public String getCodigo(){
        return this.codigo;
    }

    public String getTitulo(){
        return this.titulo;
    }

    public int getAnio(){
        return this.anio;
    }

    public boolean getDisponible(){
        return this.disponible;
    }

    abstract String getTipo();

    public void mostrarInfo(){
        System.out.println("Tipo: " + getTipo());
        System.out.println("Titulo: " + this.getTitulo());
        System.out.println("Año: " + this.getAnio());
        System.out.println("Disponible: " + this.getDisponible());
    }
}
