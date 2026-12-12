public class Estudiante {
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
