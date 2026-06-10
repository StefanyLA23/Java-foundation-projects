public class vehiculo {

    private String placa;
    private int tipo;
    private int horaEntrada;
    private int minEntrada;

    public vehiculo(String placa, int tipo, int horaEntrada, int minEntrada) {
        setPlaca(placa);
        setTipo(tipo);
        setHoraEntrada(horaEntrada);
        setMinEntrada(minEntrada);
    }

    public String getPlaca() { return placa; }
    public int getTipo()     { return tipo; }
    public int getHoraEntrada() { return horaEntrada; }
    public int getMinEntrada()  { return minEntrada; }

    
    public double getCeldasOcupadas() {
        return (tipo == 1) ? 1.0 : (1.0 / 3.0);
    }

    public void setPlaca(String placa) {
        
        if (placa == null) {
            throw new IllegalArgumentException(
                "La placa no puede ser nula."
            );
        }

        placa = placa.trim().toUpperCase();

        
        if (placa.length() < 5 || placa.length() > 6) {
            throw new IllegalArgumentException(
                "La placa debe tener entre 5 y 6 caracteres."
            );
        }

       
        if (!placa.matches("[A-Z0-9]+")) {
            throw new IllegalArgumentException(
                "La placa solo puede contener letras y números."
            );
        }

        this.placa = placa;
    }

    public void setTipo(int tipo) {
        if (tipo != 1 && tipo != 2) {
            throw new IllegalArgumentException("El tipo debe ser 1 (Carro) o 2 (Moto).");
        }
        this.tipo = tipo;
    }

    public void setHoraEntrada(int horaEntrada) {
        if (horaEntrada < 0 || horaEntrada > 23) {
            throw new IllegalArgumentException("La hora de entrada debe estar entre 0 y 23.");
        }
        this.horaEntrada = horaEntrada;
    }

    public void setMinEntrada(int minEntrada) {
        if (minEntrada < 0 || minEntrada > 59) {
            throw new IllegalArgumentException("El minuto de entrada debe estar entre 0 y 59.");
        }
        this.minEntrada = minEntrada;
    }

    
    public int calcularPago(int horaSalida, int minSalida) {
        int totalMinEntrada = horaEntrada * 60 + minEntrada;
        int totalMinSalida  = horaSalida  * 60 + minSalida;
        int minutosTotales  = totalMinSalida - totalMinEntrada;

        if (minutosTotales <= 0) {
            return 0;
        }

        if (minutosTotales <= 30) {
            return 0;
        }

        if (minutosTotales >= 480) {
            return (tipo == 1) ? 20000 : 10000;
        }

        int horasCobradas = minutosTotales / 60;
        if (minutosTotales % 60 > 0) {
            horasCobradas++;
        }
        return (tipo == 1) ? horasCobradas * 3000 : horasCobradas * 1500;
    }

    public String getTipoNombre() {
        return (tipo == 1) ? "Carro" : "Moto";
    }

    public String getEntradaFormateada() {
        return String.format("%02d:%02d", horaEntrada, minEntrada);
    }
}