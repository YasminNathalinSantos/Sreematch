package br.com.itau.Scrematch.Service;

public interface IConverteDados {

    public <T> T obterDados(String json, Class<T> classe);
}
