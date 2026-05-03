package br.fatec.factory;

import br.fatec.model.DB;
import br.fatec.model.PostgresDB;

public class PostgresDBFactory extends DBFactory {

    @Override
    public DB criarBD() {
        return new PostgresDB();
    }
}