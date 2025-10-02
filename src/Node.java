public class Node {
    private int valor;
    private Node dir, esq;
    private int altura;

    public Node(int valor) {
        this.valor = valor;
        altura = 1;
    }

    public Node(int valor, Node dir, Node esq, int altura) {
        this.valor = valor;
        this.dir = dir;
        this.esq = esq;
        this.altura = altura;
    }

    @Override
    public String toString() {
        return String.valueOf(valor);
    }

    public void print() {
        System.out.println("raiz: " + valor + " altura: " + altura);
        if (dir != null) dir.print("dir de " + valor + ": ");
        if (esq != null) esq.print("esq de " + valor + ": ");
    }

    public void print(String msg) {
        System.out.println(msg + valor + " altura: " + altura);
        if (dir != null) dir.print("dir de " + valor + ": ");
        if (esq != null) esq.print("esq de " + valor + ": ");
    }

    public Node copy() {
        return new Node(valor, dir, esq, altura);
    }

    public int updateAltura() {
        altura = 1;
        if (dir != null) {
            altura = dir.updateAltura() + 1;
        }
        if (esq != null) {
            altura = Math.max(altura, esq.updateAltura() + 1);
        }

        return altura;
    }

    private boolean addNull(int valor, boolean addDir) {
        if (addDir) {
            dir = new Node(valor);
            return esq == null;
        }
        else {
            esq = new Node(valor);
            return dir == null;
        }
    }

    public boolean add(int valor) {
        final boolean alturaMudou;
        final boolean addDir = valor > this.valor;

        // checar se vai pra direita ou esquerda
        Node toAdd;
        if (addDir) toAdd = dir;
        else toAdd = esq;

        // adicionar na direita ou esquerda
        if (toAdd == null) alturaMudou = addNull(valor, addDir);
        else alturaMudou = toAdd.add(valor);
        if (alturaMudou) altura++;

        balancear();

        return alturaMudou;
    }

    public void replaceWith(Node node) {
        this.valor = node.valor;
        this.dir = node.dir;
        this.esq = node.esq;
        this.altura = node.altura;
    }

    public int getFatorBalanceamento() {
        int alturaEsq, alturaDir;
        if (dir != null) alturaDir = dir.altura;
        else alturaDir = 0;
        if (esq != null) alturaEsq = esq.altura;
        else alturaEsq = 0;

        return alturaDir - alturaEsq;
    }

    public void balancear() {
        int fatorBalanceamento = getFatorBalanceamento();
        if (fatorBalanceamento > 1) {
            int fatorDir = dir.getFatorBalanceamento();
            if (fatorDir == 1) rotacaoEsquerda();
            else rotacaoDireitaEsquerda();
            updateAltura();
        }
        else if (fatorBalanceamento < -1) {
            int fatorEsq = esq.getFatorBalanceamento();
            if (fatorEsq == 1) rotacaoDireita();
            else rotacaoEsquerdaDireita();
            updateAltura();
        }
    }

    public void rotacaoEsquerda() {
        Node aux = dir.esq;
        dir.esq = this.copy();
        dir.esq.dir = aux;
        this.replaceWith(dir);
    }

    public void rotacaoDireitaEsquerda() {
        dir.rotacaoDireita();
        this.rotacaoEsquerda();
    }

    public void rotacaoDireita() {
        Node aux = esq.dir;
        esq.dir = this.copy();
        esq.dir.esq = aux;
        this.replaceWith(esq);
    }

    public void rotacaoEsquerdaDireita() {
        esq.rotacaoEsquerda();
        this.rotacaoDireita();
    }

}
