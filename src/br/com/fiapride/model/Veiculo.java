package br.com.fiapride.model;

public class Veiculo {
    private String motorista;
    private String placa;
    private double combustivel;

    public void adicionarCombustivel(double valor) {
        if (valor > 0) this.combustivel += valor;
    }

    public void gastarCombustivel(double valor) {
        if (valor > 0 && this.combustivel >= valor) this.combustivel -= valor;
    }

    public String getMotorista() { return motorista; }
    public void setMotorista(String motorista) { this.motorista = motorista; }
    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }
    public double getCombustivel() { return combustivel; }
    public void setCombustivel(double combustivel) { if (combustivel >= 0) this.combustivel = combustivel; }
}