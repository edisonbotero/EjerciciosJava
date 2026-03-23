public class video {

    // atributos
    private String titulo;
    private String descripcion;
    private boolean audiencia;
    private String visibilidad;
    private String usuario;
    private int likes;
    private int unlikes;
    private int visualizaciones;
    private int dias;

    // constructores

    public video() {

    }

    public video(String titulo, String descripcion, boolean audiencia, String visibilidad) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.audiencia = audiencia;
        this.visibilidad = visibilidad;
        inicializarAtributos();
    }

    public video(String titulo, boolean audiencia, String visibilidad) {
        this.titulo = titulo;
        this.audiencia = audiencia;
        this.visibilidad = visibilidad;
        this.descripcion = "";
        inicializarAtributos();

    }

    private void inicializarAtributos() {
        this.likes = 0;
        this.unlikes = 0;
        this.dias = 0;
    }

    // getters permiten consultar valores

    public String getTitulo() {
        return this.titulo;
    }

    public String getDescripcion() {
        return this.descripcion;
    }

    public boolean getAudiencia() {
        return this.audiencia;

    }

    public int getLikes() {
        return this.likes;
    }

    public int getUnlikes() {
        return this.unlikes;
    }

    // setters permite editar los valores de los atributos

    public void setTitulo(String nuevoTitulo) {
        this.titulo = nuevoTitulo;
    }

    public void setDescripcion(String nuevaDescripcion) {
        this.descripcion = nuevaDescripcion;
    }

    public void darLike() {
        this.likes++;
    }

    public void darDislike() {
        this.unlikes--;
    }

}