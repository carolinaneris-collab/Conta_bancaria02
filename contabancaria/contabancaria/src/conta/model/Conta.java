package conta.model;

public class Conta {

    // Atributos Privados (Encapsulamento conforme pr03.md)
    private int numero;
    private int agencia;
    private int tipo;
    private String titular;
    private float saldo;

    // Método Construtor
    public Conta(int numero, int agencia, int tipo, String titular, float saldo) {
        this.numero = numero;
        this.agencia = agencia;
        this.tipo = tipo;
        this.titular = titular;
        this.saldo = saldo;
    }

    // Métodos Getters e Setters (Para acessar os dados com segurança)
    public int getNumero() { return numero; }
    public void setNumero(int numero) { this.numero = numero; }

    public int getAgencia() { return agencia; }
    public void setAgencia(int agencia) { this.agencia = agencia; }

    public int getTipo() { return tipo; }
    public void setTipo(int tipo) { this.tipo = tipo; }

    public String getTitular() { return titular; }
    public void setTitular(String titular) { this.titular = titular; }

    public float getSaldo() { return saldo; }
    public void setSaldo(float saldo) { this.saldo = saldo; }

    // Método para Visualizar os dados
    public void visualizar() {
        String tipoStr = (this.tipo == 1) ? "Conta Corrente" : "Conta Poupança";
        
        System.out.println("\n***************************************************");
        System.out.println("DADOS DA CONTA:");
        System.out.println("***************************************************");
        System.out.println("Número da Conta: " + this.numero);
        System.out.println("Agência: " + this.agencia);
        System.out.println("Tipo da Conta: " + tipoStr);
        System.out.println("Titular: " + this.titular);
        System.out.println("Saldo: " + this.saldo);
    }
}