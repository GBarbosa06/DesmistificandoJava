package aula030;

public class Caixa<T /*extends Number*/> {
// Bounded Types

    private T conteudo;

    public void guardar(T conteudo){
        this.conteudo = conteudo;
    }

    public T pegar(){
        return conteudo;
    }
}

// Nomenclaturas:
// T - Type - Tipo
// E - Element - Elemento
// K - Key - Chave
// V - Value - Valor
// N - Number - Número
