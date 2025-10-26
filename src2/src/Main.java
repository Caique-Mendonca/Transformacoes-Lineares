import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        LinearAlgebra l = new LinearAlgebra();

        Scanner s = new Scanner(System.in);

        int linha = 3;
        int coluna = 3;

        int linha2=3;
        int coluna2=4;

        int dim=3;
        int dim2=3;

        double valorVector[] = {1,2,3};
        double valorVector2[] = {4,2,10};
        double valores[][] = {{1, 2,3}, {0,1,2}, {0,1,0}};
        double valores2[][] = {{1,-2,1,0}, {2,3,-1,5}, {3,1,2,11}};

        double[] v2d = {1, 2};
        double[] v2dTrans = l.translate2D(v2d, 3, 4);
        System.out.println("Vetor [1,2] transladado por (3,4) em coluna:");
        for(int i=0; i<v2dTrans.length; i++){
            System.out.println(v2dTrans[i]);
        }
        System.out.println();

        // Translação 3D
        double[] v3d = {1, 2, 3};
        double[] v3dTrans = l.translate3D(v3d, 5, -1, 2);
        System.out.println("Vetor [1,2,3] transladado por (5,-1,2) em coluna:");
        for(int i=0; i<v3dTrans.length; i++){
            System.out.println(v3dTrans[i]);
        }
        System.out.println();

        System.out.println("=== REFLEXÕES 2D ===");

        double[] v2D = {2, 3};

        System.out.println("Reflexão 2D em X:");
        double[] r2dX = l.reflection2DX(v2D);
        for (int i = 0; i < r2dX.length; i++) {
            System.out.println(r2dX[i]);
        }
        System.out.println();

        System.out.println("Reflexão 2D em Y:");
        double[] r2dY = l.reflection2DY(v2D);
        for (int i = 0; i < r2dY.length; i++) {
            System.out.println(r2dY[i]);
        }
        System.out.println();

        System.out.println("=== REFLEXÕES 3D ===");

        double[] v3D = {1, 2, 3};

        System.out.println("Reflexão 3D em X:");
        double[] r3dX = l.reflection3DX(v3D);
        for (int i = 0; i < r3dX.length; i++) {
            System.out.println(r3dX[i]);
        }
        System.out.println();

        System.out.println("Reflexão 3D em Y:");
        double[] r3dY = l.reflection3DY(v3D);
        for (int i = 0; i < r3dY.length; i++) {
            System.out.println(r3dY[i]);
        }
        System.out.println();

        System.out.println("Reflexão 3D em Z:");
        double[] r3dZ = l.reflection3DZ(v3D);
        for (int i = 0; i < r3dZ.length; i++) {
            System.out.println(r3dZ[i]);
        }
        System.out.println();

    }

        /*Matrix m = new Matrix (linha,coluna,valores );
        Matrix m2 = new Matrix (linha2,coluna2,valores2 );
        Vector v1 = new Vector (dim, valorVector);
        Vector v2 = new Vector (dim2, valorVector2);
        LinearAlgebra l = new LinearAlgebra();


                System.out.println("MATRIZES");
        System.out.println("  ");
        System.out.println("Matriz 01: ");
        m.mostrar();
        System.out.println("  ");
        System.out.println("Matriz 02: ");
        m2.mostrar();
        System.out.println("  ");
        System.out.println("Achar um elemento: ");
        System.out.println(m.get(1,1));

        System.out.println("  ");


        System.out.println("  ");
        System.out.println("Matriz 01 transposta:");
        l.mostrarMatriz(l.transpose(valores));
        System.out.println("  ");
        System.out.println("Matriz 02 transposta:");
        l.mostrarMatriz(l.transpose(valores2));

        System.out.println("Soma de matrizes: ");
        l.mostrarMatriz(l.sum(valores, valores2));
        System.out.println("  ");
        System.out.println("Método times de matrizes: ");
        l.mostrarMatriz(l.times(valores, valores2));
        System.out.println("  ");
        System.out.println("Método dot de matrizes: ");
        l.mostrarMatriz(l.dot(valores, valores2));
        System.out.println("  ");
        System.out.println("Método gauss da matriz 01: ");
        l.mostrarMatriz(l.gauss(valores));
        System.out.println("  ");
        System.out.println("Método gauss da matriz 02: ");
        l.mostrarMatriz(l.gauss(valores2));
        System.out.println("  ");
        System.out.println("Método solve da matriz 01: ");
        l.mostrarMatriz(l.solve(valores));

        System.out.println("  ");
        System.out.println("Método solve da matriz 02: ");
        l.mostrarMatriz(l.solve(valores2));

        System.out.println("Alterar um elemento ");
        m2.set(1,1, 5);
        System.out.println("  ");
        m2.mostrar();

        System.out.println("  ");
        System.out.println("VETORES ");
        System.out.println("  ");
        System.out.println("Vetor 01  ");
        v1.mostrarVector();
        System.out.println("  ");
        System.out.println("Vetor 02  ");
        v2.mostrarVector();
        System.out.println("  ");
        System.out.println("Transpose vector 01  ");
        l.mostrarVector(l.transposeVector(valorVector));
        System.out.println("  ");
        System.out.println("Transpose vector 02 ");
        l.mostrarVector(l.transposeVector(valorVector2));
        System.out.println("  ");
        System.out.println("Soma de vetores");
        l.mostrarVector(l.sumVector(valorVector2, valorVector));
        System.out.println("  ");
        System.out.println("Times de vetores");
        l.mostrarVector(l.timesVector(valorVector2, valorVector));


*/
}
