package br.com.taskmanager.taskmanager.enuns;

import lombok.Getter;

@Getter
public enum Status {
    PENDENTE(1, "Pendente"),
    ANDAMENTO(2, "Andamento"),
    CONCLUIDA(3, "Concluído"),
    CANCELADA(4, "Cancelada");

    private final Integer id;
    private final String descricao;

    private Status(Integer id, String descricao) {
        this.id = id;
        this.descricao = descricao;
    }
    
    public static Status fromId(Integer id) {
        for (Status status : Status.values()) {
            if (status.getId().equals(id)) {
                return status;
            }
        }
        throw new IllegalArgumentException("ID de status não foi encontrado: " + id);
    }

    public Integer getId() {
        return id;
    }

    public String getDescricao() {
        return descricao;
    }

    
}
