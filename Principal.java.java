import


class Emenda {
    private String id;
    private String tipo;
    private String autor; 
    private double valorTotal;
    private List<Documento> documentos;
    private List<Convenio> convenios;

    public Emenda(String id, String tipo, String autor, double valorTotal) {
        this.id = id;
        this.tipo = tipo;
        this.autor = autor;
        this.valorTotal = valorTotal;
        this.documentos = new ArrayList<>();
        this.convenios = new ArrayList<>();
    }

    public double calcularValorPorSetor(String setor) {
        
        return valorTotal / 2;
    }

    public void adicionarDocumento(Documento d) {
        documentos.add(d);
    }

    public void adicionarConvenio(Convenio c) {
        convenios.add(c);
    }

    public String getId() { return id; }
    public String getTipo() { return tipo; }
    public String getAutor() { return autor; }
    public double getValorTotal() { return valorTotal; }
}


class EmendaIndividual extends Emenda {
    private String tipoTransferencia;

    public EmendaIndividual(String id, String autor, double valor, String tipoTransferencia) {
        super(id, "Individual", autor, valor);
        this.tipoTransferencia = tipoTransferencia;
    }
}


class EmendaBancada extends Emenda {
    private String nomeSugestao;
    private String estado;
    private List<Parlamentar> parlamentares;

    public EmendaBancada(String id, String autor, double valor, String nomeSugestao, String estado) {
        super(id, "Bancada", autor, valor);
        this.nomeSugestao = nomeSugestao;
        this.estado = estado;
        this.parlamentares = new ArrayList<>();
    }

    public void adicionarParlamentar(Parlamentar p) {
        parlamentares.add(p);
    }
}


class EmendaComissao extends Emenda {
    private String nomeComissao;

    public EmendaComissao(String id, String autor, double valor, String nomeComissao) {
        super(id, "Comissao", autor, valor);
        this.nomeComissao = nomeComissao;
    }
}


class EmendaDoRelator extends Emenda {
    private String nomeRelator;
    private String nomeSugestao;

    public EmendaDoRelator(String id, String autor, double valor, String nomeRelator, String nomeSugestao) {
        super(id, "Relator", autor, valor);
        this.nomeRelator = nomeRelator;
        this.nomeSugestao = nomeSugestao;
    }
}


class Parlamentar {
    private String nome;
    private String partido;
    private String bloco;

    public Parlamentar(String nome, String partido, String bloco) {
        this.nome = nome;
        this.partido = partido;
        this.bloco = bloco;
    }

    public String getNome() { return nome; }
}


class Documento {
    private String data;
    private String base;
    private boolean validade;

    public Documento(String data, String base, boolean validade) {
        this.data = data;
        this.base = base;
        this.validade = validade;
    }
}


class Convenio {
    private String numero;
    private String descricao;
    private boolean validade;

    public Convenio(String numero, String descricao, boolean validade) {
        this.numero = numero;
        this.descricao = descricao;
        this.validade = validade;
    }
}


public class Principal {
    public static void main(String[] args) {
        
        Parlamentar p1 = new Parlamentar("João Silva", "ABC", "Bloco A");
        Parlamentar p2 = new Parlamentar("Maria Souza", "XYZ", "Bloco B");

        
        Documento d1 = new Documento("01/01/2025", "Base Nacional", true);
        Documento d2 = new Documento("05/02/2025", "Base Estadual", false);

        
        Convenio c1 = new Convenio("001", "Saúde", true);
        Convenio c2 = new Convenio("002", "Educação", true);

        
        EmendaIndividual e1 = new EmendaIndividual("E001", "João Silva", 50000, "Especial");
        EmendaIndividual e2 = new EmendaIndividual("E002", "Maria Souza", 80000, "Ordinária");

        
        EmendaBancada b1 = new EmendaBancada("B001", "João Silva", 100000, "Hospitais", "SP");
        b1.adicionarParlamentar(p1);
        EmendaBancada b2 = new EmendaBancada("B002", "Maria Souza", 150000, "Escolas", "RJ");
        b2.adicionarParlamentar(p2);


        e1.adicionarDocumento(d1);
        e1.adicionarConvenio(c1);

        
        e2.adicionarDocumento(d2);
        e2.adicionarConvenio(c2);

        
        System.out.println("Emenda " + e1.getId() + " (" + e1.getTipo() + ") autor: " + e1.getAutor());
        System.out.println("Emenda " + e2.getId() + " (" + e2.getTipo() + ") autor: " + e2.getAutor());
        System.out.println("Bancada " + b1.getId() + " valor: " + b1.getValorTotal());
        System.out.println("Bancada " + b2.getId() + " valor: " + b2.getValorTotal());
    }
}