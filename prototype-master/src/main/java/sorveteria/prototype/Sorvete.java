package sorveteria.prototype;

public class Sorvete implements Cloneable {
    private String sabor;
    private String tipo; // Ex: Massa, Picolé
    private FichaTecnica fichaTecnica;

    public Sorvete(String sabor, String tipo, FichaTecnica fichaTecnica) {
        this.sabor = sabor;
        this.tipo = tipo;
        this.fichaTecnica = fichaTecnica;
    }

    public String getSabor() {
        return sabor;
    }

    public void setSabor(String sabor) {
        this.sabor = sabor;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public FichaTecnica getFichaTecnica() {
        return fichaTecnica;
    }

    public void setFichaTecnica(FichaTecnica fichaTecnica) {
        this.fichaTecnica = fichaTecnica;
    }

    @Override
    public Sorvete clone() throws CloneNotSupportedException {
        Sorvete sorveteClone = (Sorvete) super.clone();
        sorveteClone.fichaTecnica = (FichaTecnica) sorveteClone.fichaTecnica.clone();
        return sorveteClone;
    }

    @Override
    public String toString() {
        return "Sorvete{" +
                "sabor='" + sabor + '\'' +
                ", tipo='" + tipo + '\'' +
                ", fichaTecnica=" + fichaTecnica +
                '}';
    }
}