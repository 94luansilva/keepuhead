import java.util.Scanner;
public class MediaExemplo {
    public static void main (String [] args){
        Scanner entrada = new Scanner (System.in);
        System.out.println("Digite seu nome");
        String nome = entrada.nextLine();

        System.out.println ("Digite a primeira nota");
        double Nota1 = entrada.nextDouble();

        System.out.println("Digite a segunda nota");
        double Nota2 = entrada.nextDouble();

        System.out.println("Digite a terceira nota");
        double Nota3 = entrada.nextDouble();

        double media = (Nota1+ Nota2+ Nota3)/3;
        System.out.println("Media das notas:" + media);
        entrada.close();
        
}
    
}
