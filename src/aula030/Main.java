package aula030;

// Generics
public class Main {
    public static void main(String[] args) {
        Caixa<String> caixaTexto = new Caixa<>();

        Caixa<Number> caixaNumerica = new Caixa<>();

        caixaTexto.guardar("java");
        caixaNumerica.guardar(2);

        String texto = caixaTexto.pegar();
        Number numero = caixaNumerica.pegar();

        System.out.println(texto);
        System.out.println(numero);

//        Par<String, Integer> pessoa = new Par<>("Guilherme", 20);
//        System.out.println(pessoa.getChave());
//        System.out.println(pessoa.getValor());

    }
}
