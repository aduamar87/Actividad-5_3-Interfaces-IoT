interface Mantenible {
    double calcularCosteMantenimiento();
    void realizarMantenimiento();
}

interface ControlableRemotamente {
    boolean conectarWifi();
    void reiniciarDispositivo();
}