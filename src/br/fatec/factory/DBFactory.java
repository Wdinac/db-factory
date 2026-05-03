package br.fatec.factory;

import br.fatec.model.DB;

public abstract class DBFactory {
    public abstract DB criarBD();
}