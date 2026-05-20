 import java.util.Scanner;

 public class DhulliaL03Ex06{
    public final static Scanner TECLADO = new Scanner(System.in);

    public static void imprimir(String texto){
        System.out.println(texto);
    }

    public static int lerValorInteiro(){
        int valor;
        valor = TECLADO.nextInt();
        return valor;
    public static void main(String[]args){

    //Solicitar valor inteiro maior que zero 
        imprimir("Digite um valor inteiro maior que zero:")
        //Valor > 0 ?
        if(valor > 0){
            //calcular resto da divisão por 2 
            int resto = valor %2;
            //Resto = 0 ?
            if (resto ==0){
                //escrever "par"
                imprimir("par");
            }
            else {
                //escrever "ímpar"
                imprimir ("ímpar")
            }
            }
            else {
                //escrever "valor inválido"
                imprimir ("valor inválido");

                entrada close ()
            }
        }
    }
    }

 }


