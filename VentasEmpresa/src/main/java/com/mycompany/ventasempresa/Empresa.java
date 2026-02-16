package com.mycompany.ventasempresa;

public class Empresa {

    private Sede[] sedes;
    private String[] dias = {
        "Lunes", "Martes", "Miércoles", "Jueves",
        "Viernes", "Sábado", "Domingo"
    };

    public Empresa() {
        sedes = new Sede[6];
        for (int i = 0; i < sedes.length; i++) {
            sedes[i] = new Sede(); // Crea una nueva sede y genera ventas
        }
    }

     //PROMEDIO SEMANAL DE TODA LA EMPRESA (por día) 
    public double getPromedioEmpresa() {
        double totalSemana = 0;
        int totalDias = 0;

        for (int d = 0; d < 7; d++) {
            double totalDia = 0;
            for (Sede s : sedes) {
                totalDia += s.getVentas()[d];
            }
            totalSemana += totalDia;
            totalDias++;
        }

        return totalDias > 0 ? totalSemana / totalDias : 0; // Evita división por cero
    }

     //Promedio por sede    
    public String promediosPorSede() {
        StringBuilder texto = new StringBuilder();

        for (int i = 0; i < sedes.length; i++) {
            texto.append("Sede ").append(i + 1)
                 .append(" -> Promedio: ")
                 .append(String.format("%.2f", sedes[i].calcularPromedio()))
                 .append("\n");
        }
        return texto.toString();
    }

     //Dias donde el total de la empresa supera la media semanal  
    public String diasSobreMedia() {
        StringBuilder texto = new StringBuilder();
        double promedioEmpresa = getPromedioEmpresa();

        texto.append("Promedio semanal empresa: ")
             .append(String.format("%.2f", promedioEmpresa))
             .append("\n\n");

        for (int d = 0; d < 7; d++) {
            double totalDia = 0;
            for (Sede s : sedes) {
                totalDia += s.getVentas()[d];
            }

            if (totalDia > promedioEmpresa) {
                texto.append(dias[d])
                     .append(" -> Total: ")
                     .append(String.format("%.2f", totalDia))
                     .append("\n");
            }
        }

        return texto.toString();
    }

    // Aumenta ventas bajo la media por sede
    public void aumentarVentas() {
        for (Sede s : sedes) {
            s.aumentarVentasBajoMedia();
        }
    }

     // Muestra matriz completa de ventas
    public String mostrarMatriz() {
        StringBuilder texto = new StringBuilder();

        for (int i = 0; i < sedes.length; i++) {
            texto.append("Sede ").append(i + 1).append(":\n");

            double[] ventas = sedes[i].getVentas();

            for (int d = 0; d < ventas.length; d++) {
                texto.append("  ")
                     .append(dias[d])
                     .append(": ")
                     .append(String.format("%.2f", ventas[d]))
                     .append("\n");
            }

            texto.append("\n");
        }

        return texto.toString();
    }
}
