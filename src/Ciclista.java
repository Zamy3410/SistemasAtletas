public class Ciclista extends Atleta implements AccionesDeportivas{

    private double kilometrosRecorridos;
    private double tiemporHoras;

    public Ciclista() {
    }

    public Ciclista(String nombre, int edad, double horasEntrenamiento, double kilometrosRecorridos, double tiemporHoras) {
        super(nombre, edad, horasEntrenamiento);
        this.kilometrosRecorridos = kilometrosRecorridos;
        this.tiemporHoras = tiemporHoras;
    }

    public double getKilometrosRecorridos() {
        return kilometrosRecorridos;
    }

    public void setKilometrosRecorridos(double kilometrosRecorridos) {
        this.kilometrosRecorridos = kilometrosRecorridos;
    }

    public double getTiemporHoras() {
        return tiemporHoras;
    }

    public void setTiemporHoras(double tiemporHoras) {
        this.tiemporHoras = tiemporHoras;
    }

    @Override
    public String toString() {
        return "Ciclista{" +
                "kilometrosRecorridos=" + kilometrosRecorridos +
                ", tiemporHoras=" + tiemporHoras +
                '}';
    }



    @Override
    public void clasificarNivel() {
        double rendimiento = calcularRendimiento();
        if (rendimiento < 30){
            System.out.println("Nivel Básico");
        } else if (rendimiento <= 70) {
            System.out.println("Nivel Competente");
        } else {
            System.out.println("Nivel Elite");
        }

    }

    @Override
    public void calcularBono() {
        double rendimiento = calcularRendimiento();
        if (rendimiento < 30){
            System.out.println("Bono: 50000");
        } else if (rendimiento <= 70) {
            System.out.println("Bono: 150000");
        } else {
            System.out.println("Bono: 300000");
        }

    }

    @Override
    public double calcularRendimiento() {
        return kilometrosRecorridos / tiemporHoras;
    }
}
