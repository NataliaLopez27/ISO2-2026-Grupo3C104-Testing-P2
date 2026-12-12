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
