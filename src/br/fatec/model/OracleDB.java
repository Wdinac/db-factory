package br.fatec.model;

public class OracleDB extends DB {
    @Override
    public void exibirDados() {
        System.out.println("Conectado ao banco Oracle");
    }
}