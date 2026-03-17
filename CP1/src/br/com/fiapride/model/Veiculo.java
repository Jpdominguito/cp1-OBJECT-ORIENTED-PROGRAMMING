package br.com.fiapride.model;

public class Veiculo {

    private String proprietario;
    private String placa;
    private double combustivel;

    public Veiculo(String proprietario, String placa, double combustivel) {
        this.proprietario = proprietario;
        this.placa = placa;
        setCombustivel(combustivel);
    }

    public String getProprietario() {
        return proprietario;
    }

    public String getPlaca() {
        return placa;
    }

    public double getCombustivel() {
        return combustivel;
    }

    public void setCombustivel(double combustivel) {
        if (combustivel >= 0) {
            this.combustivel = combustivel;
        } else {
            System.out.println("Erro: combustível não pode ser negativo.");
            this.combustivel = 0;
        }
    }

    public void adicionarCombustivel(double valor) {
        if (valor > 0) {
            combustivel += valor;
        }
    }

    public void consumirCombustivel(double valor) {
        if (valor > 0 && combustivel >= valor) {
            combustivel -= valor;
        } else {
            System.out.println("Erro: combustível insuficiente.");
        }
    }
}