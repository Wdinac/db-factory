package br.fatec.cliente;

import br.fatec.factory.DBFactory;
import br.fatec.factory.OracleDBFactory;
import br.fatec.factory.PostgresDBFactory;
import br.fatec.model.DB;

public class Cliente {

    public static void main(String[] args) {

        DBFactory factory;

        String tipo = "postgres";

        if (tipo.equalsIgnoreCase("oracle")) {
            factory = new OracleDBFactory();
        } else {
            factory = new PostgresDBFactory();
        }

        DB banco = factory.criarBD();
        banco.exibirDados();
    }
}