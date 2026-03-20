
class PanelInformativo extends DispositivoIoT implements ControlableRemotamente {

    private String textoMostrado;

    public PanelInformativo(String id, String ubicacion, String textoMostrado) {
        super(id, ubicacion);
        this.textoMostrado = textoMostrado;
    }

    @Override
    public void procesarDatos() {
        System.out.println("Panel en " + getUbicacion() + " mostrando: " + textoMostrado);
    }

    @Override
    public boolean conectarWifi() {
        System.out.println("Panel conectado al WiFi");
        return true;
    }

    @Override
    public void reiniciarDispositivo() {
        System.out.println("Panel reiniciado remotamente");
    }
}