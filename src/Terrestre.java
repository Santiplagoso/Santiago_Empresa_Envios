public class Terrestre extends Envio {
    public Terrestre(String codigo, String cliente, double peso, double distancia) {
        super(codigo, cliente, peso, distancia);
    }

    @Override
    public double calcularTarifa() {
        return (this.distancia * 1500) + (this.peso * 2000);
    }
}