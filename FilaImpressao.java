import java.util.*;

public class FilaImpressao {

    private Deque<Documento> fila;
    private Set<Integer> idsUsados; 
    private Random random;
    private String[] tipos = {"PDF", "TXT", "JPG", "PNG", "DOCX", "XLSX"};

    public FilaImpressao() {
        fila = new LinkedList<>();
        idsUsados = new HashSet<>();
        random = new Random();
    }

    private int gerarIdUnico() {
        int id;
        do {
            id = random.nextInt(1000) + 1;
        } while (idsUsados.contains(id));
        idsUsados.add(id);
        return id;
    }

    private Documento criarDocumento(String nome) {
        int id = gerarIdUnico();
        String tipo = tipos[random.nextInt(tipos.length)];
        int paginas = random.nextInt(100) + 1;
        return new Documento(id, tipo, paginas);
    }

    public void adicionarDocumentoNormal(String nome) {
        Documento doc = criarDocumento(nome);
        fila.addLast(doc);
        System.out.println("Documento normal adicionado: " + doc);
    }

    public void adicionarDocumentoUrgente(String nome) {
        Documento doc = criarDocumento(nome);
        fila.addFirst(doc);
        System.out.println("Documento URGENTE adicionado: " + doc);
    }

    public Documento processarProximo() {
        if (fila.isEmpty()) {
            System.out.println("Fila vazia, nada para processar.");
            return null;
        }
        Documento doc = fila.removeFirst();
        System.out.println("Processando (primeiro): " + doc);
        return doc;
    }

    public Documento processarUltimo() {
        if (fila.isEmpty()) {
            System.out.println("Fila vazia, nada para processar.");
            return null;
        }
        Documento doc = fila.removeLast();
        System.out.println("Processando (último): " + doc);
        return doc;
    }

    public void visualizarFila() {
        if (fila.isEmpty()) {
            System.out.println("Fila vazia.");
        } else {
            System.out.println("📄 Fila de Impressão:");
            for (Documento doc : fila) {
                System.out.println(doc);
            }
        }
    }

    public boolean filaVazia() {
        return fila.isEmpty();
    }

    public int totalDocumentos() {
        return fila.size();
    }

    public int totalPaginas() {
        int total = 0;
        for (Documento doc : fila) {
            total += doc.getPaginas();
        }
        return total;
    }
}
