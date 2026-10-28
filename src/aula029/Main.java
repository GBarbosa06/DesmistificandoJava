package aula029;

//Exeptions
public class Main {
    public static void main(String[] args) {
        try {
            int resultado = 10/0;
            System.out.println(resultado);
        } catch (ArithmeticException arithmeticException){
            System.out.println("Não é possível dividir por 0");
        } finally {
            System.out.println("Programa finalizado");
        }

    }
}

// Checked - Exigem tratamento - Exeption
// Uncheked - Não exigem tratamento - RuntimeExeption
// Throws
// if(divisao por 0){
//  throws exeption;
// }