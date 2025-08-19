package com.example.droolsapp.model;

public class ValidationRequest {
    private int qtd;
    private double valor;
    private String status;
    private double valorComDesconto;

    public ValidationRequest() {
        this.status = "Pendente";
    }

    public ValidationRequest(int qtd, double valor) {
        this.qtd = qtd;
        this.valor = valor;
        this.status = "Pendente";
        this.valorComDesconto = valor;
    }

    public int getQtd() {
        return qtd;
    }

    public void setQtd(int qtd) {
        this.qtd = qtd;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getValorComDesconto() {
        return valorComDesconto;
    }

    public void setValorComDesconto(double valorComDesconto) {
        this.valorComDesconto = valorComDesconto;
    }

    @Override
    public String toString() {
        return "ValidationRequest{" +
                "qtd=" + qtd +
                ", valor=" + valor +
                ", status='" + status + '\'' +
                ", valorComDesconto=" + valorComDesconto +
                '}';
    }
}