package mora;

// Clase encargada de calcular la mora
public class CalculadoraMora {

    // Método para calcular mora total
    public double calcularMora(int diasRetraso,
                               double moraDiaria) {

        // Si los días son menores o iguales a cero
        // no existe mora
        if (diasRetraso <= 0) {
            return 0;
        }

        // Retorna el cálculo de la mora
        return diasRetraso * moraDiaria;
    }
}
