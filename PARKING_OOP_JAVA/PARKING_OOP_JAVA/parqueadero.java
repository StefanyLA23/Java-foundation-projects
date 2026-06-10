public class parqueadero {

    private String nombre;
    private int capacidad;

    private vehiculo[] carros;
    private vehiculo[] motos;
    private int numCarros;
    private int numMotos;

    public parqueadero(String nombre, int capacidad) {

       
        if (capacidad <= 0) {
            throw new IllegalArgumentException(
                "La capacidad debe ser mayor que cero."
            );
        }

        this.nombre = nombre;
        this.capacidad = capacidad;

        this.carros = new vehiculo[capacidad];
        this.motos = new vehiculo[capacidad * 3];
        this.numCarros = 0;
        this.numMotos = 0;
    }

    public double celdasOcupadas() {
        return numCarros + (numMotos / 3.0);
    }

   
    public boolean existeVehiculo(String placa) {
        return buscarVehiculo(placa) != null;
    }

    public boolean hayEspacio(int tipo) {

        double celdasFuturas;
        if (tipo == 1) {
            celdasFuturas = (numCarros + 1) + (numMotos / 3.0);
        } else {
            celdasFuturas = numCarros + ((numMotos + 1) / 3.0);
        }
        return celdasFuturas <= capacidad;
    }

    public void registrarEntrada(String placa, int tipo, int hora, int min) {
        if (!hayEspacio(tipo)) {
            System.out.println(" No hay espacio disponible para "
                    + (tipo == 1 ? "un carro" : "una moto") + ".");
            return;
        }

        if (buscarVehiculo(placa) != null) {
            System.out.println(" Ya existe un vehículo con placa " + placa + " en el parqueadero.");
            return;
        }

        vehiculo v = new vehiculo(placa, tipo, hora, min);

        if (tipo == 1) {
            carros[numCarros++] = v;
        } else {
            motos[numMotos++] = v;
        }

        System.out.printf("OK %s placa %s ingreso a las %s%n",
                v.getTipoNombre(), v.getPlaca(), v.getEntradaFormateada());
    }

    public void registrarSalida(String placa, int horaSalida, int minSalida) {
        placa = placa.trim().toUpperCase();

        for (int i = 0; i < numCarros; i++) {
            if (carros[i].getPlaca().equals(placa)) {
                vehiculo v = carros[i];
                imprimirComprobante(v, horaSalida, minSalida);

                for (int j = i; j < numCarros - 1; j++) {
                    carros[j] = carros[j + 1];
                }
                carros[--numCarros] = null;
                return;
            }
        }

        for (int i = 0; i < numMotos; i++) {
            if (motos[i].getPlaca().equals(placa)) {
                vehiculo v = motos[i];
                imprimirComprobante(v, horaSalida, minSalida);

                for (int j = i; j < numMotos - 1; j++) {
                    motos[j] = motos[j + 1];
                }
                motos[--numMotos] = null;
                return;
            }
        }

        System.out.println(" No se encontró ningún vehiculo con placa " + placa + ".");
    }

    public void mostrarVehiculos() {
        System.out.println("======================================");
        System.out.printf("  %s | Celdas: %.2f / %d %n", nombre, celdasOcupadas(), capacidad);
        System.out.printf("  Carros: %d | Motos: %d %n", numCarros, numMotos);
        System.out.println("======================================");
        for (int i = 0; i < numCarros; i++) {
            System.out.printf(
                "  Carro: %s | Entrada: %s | Ocupa: %.2f celda%n",
                carros[i].getPlaca(),
                carros[i].getEntradaFormateada(),
                carros[i].getCeldasOcupadas()
);
        }

        for (int i = 0; i < numMotos; i++) {
            System.out.printf(
                "  Moto : %s | Entrada: %s | Ocupa: %.2f celda%n",
                motos[i].getPlaca(),
                motos[i].getEntradaFormateada(),
                motos[i].getCeldasOcupadas() 
            );
        }
    }

    public void mostrarEstadoFinal() {
        System.out.printf("Estado final del parqueadero:%n");
        System.out.printf("Celdas: %.2f / %d | Carros: %d | Motos: %d%n",
                celdasOcupadas(), capacidad, numCarros, numMotos);
    }

    private vehiculo buscarVehiculo(String placa) {
        placa = placa.trim().toUpperCase();
        for (int i = 0; i < numCarros; i++) {
            if (carros[i].getPlaca().equals(placa)) return carros[i];
        }
        for (int i = 0; i < numMotos; i++) {
            if (motos[i].getPlaca().equals(placa)) return motos[i];
        }
        return null;
    }

    private void imprimirComprobante(vehiculo v, int horaSalida, int minSalida) {
        int totalMin = (horaSalida * 60 + minSalida) - (v.getHoraEntrada() * 60 + v.getMinEntrada());
        int horas    = totalMin / 60;
        int minutos  = totalMin % 60;
        int pago     = v.calcularPago(horaSalida, minSalida);

        int horasCobradas = 0;
        if (totalMin > 30 && totalMin < 480) {
            horasCobradas = totalMin / 60 + (totalMin % 60 > 0 ? 1 : 0);
        }

        String salidaFormateada = String.format("%02d:%02d", horaSalida, minSalida);

        System.out.println("==============================");
        System.out.println("      COMPROBANTE DE SALIDA   ");
        System.out.println("==============================");
        System.out.printf("Placa   : %s%n", v.getPlaca());
        System.out.printf("Tipo    : %s%n", v.getTipoNombre());
        System.out.printf("Entrada : %s   Salida: %s%n", v.getEntradaFormateada(), salidaFormateada);
        System.out.printf("Tiempo  : %dh %dmin%n", horas, minutos);
        if (totalMin > 30 && totalMin < 480) {
            System.out.printf("Horas cobradas: %d%n", horasCobradas);
        }
        System.out.printf("Total   : $%,d%n", pago);
        System.out.println("==============================");
    }
}