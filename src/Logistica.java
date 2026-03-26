import java.util.ArrayList;

import javax.swing.SwingUtilities;

public class Logistica {
    private ArrayList<Envio> listaEnvios;

    public Logistica() {
        this.listaEnvios = new ArrayList<>();
    }

    public void agregar(Envio e) {
        listaEnvios.add(e);
    }

    public void eliminar(int indice) {
        if (indice >= 0 && indice < listaEnvios.size()) {
            listaEnvios.remove(indice);
        }
    }

    public ArrayList<Envio> getLista() {
        return listaEnvios;
    }

    public static void main(String[] args) {
        
        SwingUtilities.invokeLater(() -> {
            new FrmLogistica().setVisible(true);
        });
    }
}
