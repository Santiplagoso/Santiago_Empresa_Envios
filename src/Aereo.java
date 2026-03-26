public class Aereo extends Envio {
    public Aereo(String codigo, String cliente, double peso, double distancia) {
        super(codigo, cliente, peso, distancia);
    }

    @Override
    public double calcularTarifa() {
        return (this.distancia * 5000) + (this.peso * 4000);
    }
}