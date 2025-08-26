package br.com.alura.fipe.service;

import java.util.List;

public interface IConverteDados {
    <T> List<T> obterDados(String json, Class<T> classe);
    <T> T obterDados2(String json, Class<T> classe);
}
