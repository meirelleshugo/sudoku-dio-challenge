package br.com.dio.sudoku.model;

public enum GameStatusEnum {
    NON_STARTED("Não iniciado"),
    INCOMPLETE("Incompleto"),
    COMPLETE("Completo");

    private final String status;

    GameStatusEnum(final String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }
}
