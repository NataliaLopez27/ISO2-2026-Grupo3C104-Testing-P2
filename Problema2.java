public class Problema2 {

    public String calcularBeca(Estudiante e) {
        String beca = "Sin beca";

        if (e.getNotaMedia() >= 8.5 && e.getRentaFamiliar() < 30000) {
            beca = "Beca de Excelencia";
        }
        else if (e.getNotaMedia() >= 6.5 && e.getNotaMedia() < 8.5
                && e.getRentaFamiliar() < 20000 && e.getDistancia() > 50) {
            beca = "Beca de Residencia";
        }
        else if (e.getNotaMedia() >= 5.0 && e.getRentaFamiliar() < 15000
                && e.getNumHermanos() >= 3) {
            beca = "Beca de Familia Numerosa";
        }
        else if (e.getGradoDiscapacidad() >= 33 && e.getNotaMedia() >= 5.0) {
            beca = "Beca de Inclusión";
        }

        return beca;
    }
}

class Estudiante {
    private double notaMedia;
    private double rentaFamiliar;
    private double distancia;
    private double gradoDiscapacidad;
    private int numHermanos;

    public Estudiante(double notaMedia, double rentaFamiliar, double distancia,
                      double gradoDiscapacidad, int numHermanos) {
        this.notaMedia = notaMedia;
        this.rentaFamiliar = rentaFamiliar;
        this.distancia = distancia;
        this.gradoDiscapacidad = gradoDiscapacidad;
        this.numHermanos = numHermanos;
    }

    public double getNotaMedia() { return notaMedia; }
    public double getRentaFamiliar() { return rentaFamiliar; }
    public double getDistancia() { return distancia; }
    public double getGradoDiscapacidad() { return gradoDiscapacidad; }
    public int getNumHermanos() { return numHermanos; }
}
