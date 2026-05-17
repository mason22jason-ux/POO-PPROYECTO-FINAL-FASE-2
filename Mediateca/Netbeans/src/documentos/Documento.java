package documentos;

public class Documento {

    // Título documento
    String titulo;

    // Autor documento
    String autor;

    // Tipo documento
    String tipoDocumento;

    // ISBN
    String isbn;

    // Cantidad disponible
    int cantidad;

    // Editorial
    String editorial;

    // Estado documento
    String estado;

    // Constructor
    public Documento(
            String titulo,
            String autor,
            String tipoDocumento,
            String isbn,
            int cantidad,
            String editorial,
            String estado) {

        this.titulo = titulo;
        this.autor = autor;
        this.tipoDocumento = tipoDocumento;
        this.isbn = isbn;
        this.cantidad = cantidad;
        this.editorial = editorial;
        this.estado = estado;
    }

    // Mostrar información
    public void mostrarInformacion() {

        System.out.println(
                "Título: " + titulo);

        System.out.println(
                "Autor: " + autor);

        System.out.println(
                "Tipo: "
                + tipoDocumento);

        System.out.println(
                "ISBN: " + isbn);

        System.out.println(
                "Cantidad: "
                + cantidad);

        System.out.println(
                "Editorial: "
                + editorial);

        System.out.println(
                "Estado: "
                + estado);
    }

    // Getter título
    public String getTitulo() {
        return titulo;
    }

    // Getter autor
    public String getAutor() {
        return autor;
    }

    // Getter tipo documento
    public String getTipoDocumento() {
        return tipoDocumento;
    }

    // Getter ISBN
    public String getIsbn() {
        return isbn;
    }

    // Getter cantidad
    public int getCantidad() {
        return cantidad;
    }

    // Getter editorial
    public String getEditorial() {
        return editorial;
    }

    // Getter estado
    public String getEstado() {
        return estado;
    }
}