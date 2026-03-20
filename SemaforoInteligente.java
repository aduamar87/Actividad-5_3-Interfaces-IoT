class SemaforoInteligente extends DispositivoIoT implements Mantenible, ControlableRemotamente {

    private String estadoActual;

    public SemaforoInteligente(String id, String ubicacion, String estadoActual) {
        super(id, ubicacion);
        this.estadoActual = estadoActual;
    }

    @Override
    public void procesarDatos() {
        System.out.println("Semáforo en " + getUbicacion() + " estado: " + estadoActual);
    }

    @Override
    public double calcularCosteMantenimiento() {
        return 150;
    }

    @Override
    public void realizarMantenimiento() {
        System.out.println("Mantenimiento realizado al semáforo " + getId());
    }

    @Override
    public boolean conectarWifi() {
        System.out.println("Semáforo conectado al WiFi");
        return true;
    }

    @Override
    public void reiniciarDispositivo() {
        System.out.println("Semáforo reiniciado remotamente");
    }
}