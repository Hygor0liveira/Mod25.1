package Br.Com.Oliveira.dao;

import Br.Com.Oliveira.domain.Venda;
import Br.Com.Oliveira.exceptions.TipoChaveNaoEncontradaException;
import Br.Com.Oliveira.generic.IGenericDAO;

public interface IVendaDAO extends IGenericDAO<Venda, String> {

    public void finalizarVenda(Venda venda) throws TipoChaveNaoEncontradaException;
}