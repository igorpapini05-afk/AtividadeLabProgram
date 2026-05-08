public class Tarefa {
    public static void main(String[] args) {

        int quantidadeDePalavras = args.length;
        int impares = 0;
        int pares = 0;
        int qtdA = 0;
        int qtdE = 0;
        int qtdI = 0;
        int qtdO = 0;
        int qtdU = 0;

        for (String palavra : args) {
            if (palavra.length() % 2 == 0)
                pares++;
            else
                impares++;

            for (char letra : palavra.toLowerCase().toCharArray()) {
                switch (letra) {
                    case 'a':
                        qtdA++;
                        break;
                    case 'e':
                        qtdE++;
                        break;
                    case 'i':
                        qtdI++;
                        break;
                    case 'o':
                        qtdO++;
                        break;
                    case 'u':
                        qtdU++;
                        break;
                }
            }
        }

        System.out.println("Relatório: ");
        System.out.printf("- Quantidade de palavras: %s\n", quantidadeDePalavras);
        System.out.printf("- Quantidade de pares: %s\n", pares);
        System.out.printf("- Quantidade de ímpares: %s\n", impares);
        System.out.printf("- Quantidade de a: %s\n", qtdA);
        System.out.printf("- Quantidade de e: %s\n", qtdE);
        System.out.printf("- Quantidade de i: %s\n", qtdI);
        System.out.printf("- Quantidade de o: %s\n", qtdO);
        System.out.printf("- Quantidade de u: %s\n", qtdU);
    }
    
}
