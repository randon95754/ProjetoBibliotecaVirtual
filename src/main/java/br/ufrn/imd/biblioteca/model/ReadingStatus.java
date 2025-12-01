package br.ufrn.imd.biblioteca.model;

public enum ReadingStatus {
    LIDO("Lido"),
    EM_LEITURA("Em Leitura"),
    NAO_LIDO("Não Lido");

    private final String displayValue;

    ReadingStatus(String displayValue) {
        this.displayValue = displayValue;
    }

    public String getDisplayValue() {
        return displayValue;
    }
}