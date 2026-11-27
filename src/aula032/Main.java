package aula032;

import java.util.ArrayList;
import java.util.List;

// Lambda Expressions
// (parametros) -> expressao
public class Main {
    public static void main(String[] args) {
//        Operacao soma = new Operacao() {
//            @Override
//            public int executar(int a, int b) {
//                return a + b;
//            }
//        };

//        Operacao soma = (a, b) -> a + b;

//        Operacao soma = (a, b) ->
//        {
//            int resultado = a + b;
//            return resultado;
//        };

//        System.out.println(soma.executar(1, 2));

        List<String> nomes = new ArrayList<>();
        nomes.add("Guilherme");
        nomes.add("João");
        nomes.add("Maria");
        nomes.add("Ana");
//        for(String nome : nomes){
//            System.out.println(nome);
//        }

        nomes.forEach(nome -> System.out.println(nome));

//        nomes.forEach(System.out::println);
//        method reference
    }
}
