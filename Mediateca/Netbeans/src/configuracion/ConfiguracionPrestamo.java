package configuracion;

// Clase que representa la configuración de préstamos del sistema
public class ConfiguracionPrestamo {

    // Cantidad máxima de préstamos permitidos
    private int maxPrestamos;

    // Cantidad de días permitidos para prestar
    private int diasPrestamo;

    // Valor de la mora diaria
    private double moraDiaria;

    // Constructor que recibe los datos de configuración
    public ConfiguracionPrestamo(int maxPrestamos,
                                 int diasPrestamo,
                                 double moraDiaria) {

        // Guarda el máximo de préstamos
        this.maxPrestamos = maxPrestamos;

        // Guarda la cantidad de días permitidos
        this.diasPrestamo = diasPrestamo;

        // Guarda el valor de la mora diaria
        this.moraDiaria = moraDiaria;
    }

    // Método getter para obtener el máximo de préstamos
    public int getMaxPrestamos() {
        return maxPrestamos;
    }

    // Método getter para obtener los días de préstamo
    public int getDiasPrestamo() {
        return diasPrestamo;
    }

    // Método getter para obtener la mora diaria
    public double getMoraDiaria() {
        return moraDiaria;
    }
}