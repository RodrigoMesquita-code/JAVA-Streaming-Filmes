import java.util.Scanner; 

public class Leitura {
public static void main(String[] args) {
    Scanner leitura = new Scanner(System.in);

    System.out.println("Digite o seu filme favorito: ");
    String filme = leitura.nextLine();


    System.out.println("Qual o ano de Lançamento?");
int anoDeLançamento = leitura.nextInt();
System.out.println("Qual é a sua avaliação apra esse filme?");
double avaliacao = leitura.nextDouble();




System.out.println(anoDeLançamento);
System.out.println(filme);
    System.out.println(avaliacao);
}
}
