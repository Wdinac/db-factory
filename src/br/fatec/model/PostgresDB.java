package br.fatec.model;

public class PostgresDB extends DB {
    @Override
    public void exibirDados() {
        System.out.println("Conectado ao banco PostgreSQL");
    }
}