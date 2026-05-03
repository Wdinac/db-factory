package br.fatec.factory;

import br.fatec.model.DB;
import br.fatec.model.OracleDB;

public class OracleDBFactory extends DBFactory {

    @Override
    public DB criarBD() {
        return new OracleDB();
    }
}