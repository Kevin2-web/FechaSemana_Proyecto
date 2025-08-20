import java.util.Scanner;

public class FechaSemana {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese la fecha (d/m/aaaa): ");
        String fecha = sc.nextLine();

        // Separar día, mes y año
        String[] partes = fecha.split("/");
        int D = Integer.parseInt(partes[0]);
        int M = Integer.parseInt(partes[1]);
        int A = Integer.parseInt(partes[2]);

        // Array de días acumulados antes de cada mes (no bisiesto)
        int[] diasMes = {0, 31, 59, 90, 120, 151, 181, 212, 243, 273, 304, 334};

        int DM = diasMes[M - 1];

        // Ajuste por año bisiesto si el mes es después de febrero
        if (M > 2 && esBisiesto(A)) {
            DM += 1;
        }

        // Aplicar fórmula
        int d = (int)((A - 1) * 365 + (A - 1)/4 - (3 * ((A-1)/100 + 1)/4) + DM + D) % 7;

        String diaSemana;
        switch(d) {
            case 0: diaSemana = "Domingo"; break;
            case 1: diaSemana = "Lunes"; break;
            case 2: diaSemana = "Martes"; break;
            case 3: diaSemana = "Miércoles"; break;
            case 4: diaSemana = "Jueves"; break;
            case 5: diaSemana = "Viernes"; break;
            case 6: diaSemana = "Sábado"; break;
            default: diaSemana = "Error"; break;
        }

        System.out.println("Día de la semana: " + diaSemana);
        System.out.println("Día numérico del mes: " + D);
    }

    // Función para determinar si un año es bisiesto
    public static boolean esBisiesto(int año) {
        return (año % 4 == 0 && año % 100 != 0) || (año % 400 == 0);
    }
}
