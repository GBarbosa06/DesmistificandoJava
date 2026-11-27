package aula031;

public enum Prioridade {
    BAIXA(1),
    MEDIA(2),
    ALTA(3),
    CRITICA(4);

    private final int nivel;

    Prioridade(int nivel) {
        this.nivel = nivel;
    }

    public int getNivel(){
        return nivel;
    }
}
