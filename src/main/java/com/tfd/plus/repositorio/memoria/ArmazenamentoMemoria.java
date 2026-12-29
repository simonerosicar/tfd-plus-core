package com.tfd.plus.repositorio.memoria;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Function;

/** Base reutilizável dos repositórios em memória (evita repetir o mesmo código em cada um). */
class ArmazenamentoMemoria<T> {

    private final Map<Long, T> dados = new LinkedHashMap<>();
    private final Function<T, Long> lerId;
    private final BiConsumer<T, Long> gravarId;
    private long sequencia = 0;

    ArmazenamentoMemoria(Function<T, Long> lerId, BiConsumer<T, Long> gravarId) {
        this.lerId = lerId;
        this.gravarId = gravarId;
    }

    T salvar(T entidade) {
        if (lerId.apply(entidade) == null) {
            gravarId.accept(entidade, ++sequencia);
        }
        dados.put(lerId.apply(entidade), entidade);
        return entidade;
    }

    Optional<T> buscarPorId(Long id) {
        return Optional.ofNullable(dados.get(id));
    }

    List<T> listarTodos() {
        return new ArrayList<>(dados.values());
    }
}
