import java.sql.SQLOutput;

public class Main2 {
    public static void main(String[] args) {
        Transformations trans = new Transformations();
        //ROTAÇÃO 2D
        System.out.println("ROTAÇÃO 2D");
        double[][] vector = {{1}, {2}};
        double angleInRadians = Math.toRadians(90);
        double[][] result = trans.Rotation2D(vector, angleInRadians);
        System.out.println(result[0][0]);
        System.out.println(result[1][0]);
        System.out.println();


        //ROTAÇÃO 3DX
        System.out.println("ROTAÇÃO 3DX");
        double[][] vector2 = {{1}, {2}, {3}};
        double angleInRadians2 = Math.toRadians(90);
        double[][] result2 = trans.Rotation3DX(vector2, angleInRadians2);
        System.out.println(result2[0][0]);
        System.out.println(result2[1][0]);
        System.out.println(result2[2][0]);

        //ROTAÇÃO 3DY

        System.out.println("ROTAÇÃO 3DY");
        double[][] vector3 = {{1}, {2}, {3}};
        double angleInRadians3 = Math.toRadians(90);
        double[][] result3 = trans.Rotation3DY(vector3, angleInRadians3);
        System.out.println(result3[0][0]);
        System.out.println(result3[1][0]);
        System.out.println(result3[2][0]);

        //ROTAÇÃO 3DZ
        System.out.println("ROTAÇÃO 3DZ");
        double[][] vector4 = {{1}, {2}, {3}};
        double angleInRadians4 = Math.toRadians(90);
        double[][] result4 = trans.Rotation3DZ(vector4, angleInRadians4);
        System.out.println(result4[0][0]);
        System.out.println(result4[1][0]);
        System.out.println(result4[2][0]);
//PROJEÇÃO 2DX
        System.out.println("PROJEÇÃO 2DX");
        Transformations vectorProj2x = new Transformations();
        double[][] vector5 = {{1}, {2}};
        double[][] result5 = trans.Projection2DX(vector5);
        System.out.println(result5[0][0]);
        System.out.println(result5[1][0]);

        //PROJEÇÃO 2DY
        System.out.println("PROJEÇÃO 2DY");
        Transformations vectorProj2y = new Transformations();
        double[][] vector6 = {{1}, {2}};
        double[][] result6 = trans.Projection2DY(vector6);
        System.out.println(result6[0][0]);
        System.out.println(result6[1][0]);


        //PROJEÇÃO 3DX
        System.out.println("PROJEÇÃO 3DX");
        Transformations vectorProj3x = new Transformations();
        double[][] vector7 = {{1}, {2}, {3}};
        double[][] result7 = trans.Projection3DX(vector7);
        System.out.println(result7[0][0]);
        System.out.println(result7[1][0]);
        System.out.println(result7[2][0]);



        //PROJEÇÃO 3DY
        System.out.println("PROJEÇÃO 3DY");
        Transformations vectorProj3y = new Transformations();
        double[][] vector8 = {{1}, {2}, {3}};
        double[][] result8 = trans.Projection3DY(vector8);
        System.out.println(result8[0][0]);
        System.out.println(result8[1][0]);
        System.out.println(result8[2][0]);

        //PROJEÇÃO 3DZ
        System.out.println("PROJEÇÃO 3DZ");
        Transformations vectorProj3z = new Transformations();
        double[][] vector9 = {{1}, {2}, {3}};
        double[][] result9 = trans.Projection3DZ(vector9);
        System.out.println(result9[0][0]);
        System.out.println(result9[1][0]);
        System.out.println(result9[2][0]);

        // CISALHAMENTO 2D
        System.out.println("CISALHAMENTO 2D");
        double[][] vector5 = {{1}, {2}};
        double kx = 0.3;
        double kz = 0.5;
        double[][] result5 = trans.Shearing(vector5,kx,kz);
        System.out.println(result5[0][0]);
        System.out.println(result5[1][0]);

    }
}