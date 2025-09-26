import java.util.Scanner;

public class Atividade  {

    public static int inserirElemento(int[] v, int tam, int x) {
        
        if (buscaSequencial(v, tam, x) != -1) {
            System.out.println("Elemento já existe no conjunto.");
            return tam;
        }
        
        if (tam >= v.length) {
            System.out.println("Conjunto cheio!");
            return tam;
        }
        
        v[tam] = x;
        return tam + 1;
    }

    public static int buscaSequencial(int[] v, int tam, int x) {
        for (int i = 0; i < tam; i++) {
            if (v[i] == x) return i;
        }
        return -1;
    }

    public static void imprimir(int[] v, int tam) {
        System.out.print("{ ");
        for (int i = 0; i < tam; i++) {
            System.out.print(v[i]);
            if (i < tam - 1) System.out.print(", ");
        }
        System.out.println(" }");
    }

    public static int[] uniao(int[] A, int tamA, int[] B, int tamB) {
        int[] C = new int[60]; 
        int tamC = 0;

        
        for (int i = 0; i < tamA; i++) {
            C[tamC++] = A[i];
        }
        
        for (int i = 0; i < tamB; i++) {
            if (buscaSequencial(C, tamC, B[i]) == -1) {
                C[tamC++] = B[i];
            }
        }

        int[] resultado = new int[tamC];
        System.arraycopy(C, 0, resultado, 0, tamC);
        return resultado;
    }

    public static int[] intersecao(int[] A, int tamA, int[] B, int tamB) {
        int[] C = new int[30];
        int tamC = 0;

        for (int i = 0; i < tamA; i++) {
            if (buscaSequencial(B, tamB, A[i]) != -1) {
                C[tamC++] = A[i];
            }
        }

        int[] resultado = new int[tamC];
        System.arraycopy(C, 0, resultado, 0, tamC);
        return resultado;
    }

    public static int[] diferenca(int[] A, int tamA, int[] B, int tamB) {
        int[] C = new int[30];
        int tamC = 0;

        for (int i = 0; i < tamA; i++) {
            if (buscaSequencial(B, tamB, A[i]) == -1) {
                C[tamC++] = A[i];
            }
        }

        int[] resultado = new int[tamC];
        System.arraycopy(C, 0, resultado, 0, tamC);
        return resultado;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] A = new int[30];
        int[] B = new int[30];
        int tamA = 0, tamB = 0;

        int opcao;
        do {
            System.out.println("\nMENU");
            System.out.println("1) Inserir 1 elemento no Conjunto A");
            System.out.println("2) Inserir 1 elemento no Conjunto B");
            System.out.println("3) Imprimir os Conjuntos A e B");
            System.out.println("4) União de A e B");
            System.out.println("5) Interseção de A e B");
            System.out.println("6) Diferença A - B");
            System.out.println("7) Diferença B - A");
            System.out.println("0) Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o elemento: ");
                    tamA = inserirElemento(A, tamA, sc.nextInt());
                    break;
                case 2:
                    System.out.print("Digite o elemento: ");
                    tamB = inserirElemento(B, tamB, sc.nextInt());
                    break;
                case 3:
                    System.out.print("A = ");
                    imprimir(A, tamA);
                    System.out.print("B = ");
                    imprimir(B, tamB);
                    break;
                case 4:
                    int[] uniao = uniao(A, tamA, B, tamB);
                    System.out.print("A ∪ B = ");
                    imprimir(uniao, uniao.length);
                    break;
                case 5:
                    int[] inter = intersecao(A, tamA, B, tamB);
                    System.out.print("A ∩ B = ");
                    imprimir(inter, inter.length);
                    break;
                case 6:
                    int[] difAB = diferenca(A, tamA, B, tamB);
                    System.out.print("A - B = ");
                    imprimir(difAB, difAB.length);
                    break;
                case 7:
                    int[] difBA = diferenca(B, tamB, A, tamA);
                    System.out.print("B - A = ");
                    imprimir(difBA, difBA.length);
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}