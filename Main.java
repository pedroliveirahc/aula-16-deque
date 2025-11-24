public class Main {
    public static void main(String[] args) {

        FilaImpressao fila = new FilaImpressao();

        fila.adicionarDocumentoNormal("Trabalho");
        fila.adicionarDocumentoUrgente("Contrato");
        fila.adicionarDocumentoNormal("Imagem");

        fila.visualizarFila();

        fila.processarProximo();
        fila.processarUltimo();

        System.out.println("Total de documentos: " + fila.totalDocumentos());
        System.out.println("Total de páginas: " + fila.totalPaginas());
    }
}
