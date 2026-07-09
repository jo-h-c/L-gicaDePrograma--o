//criei dois metodos para encontrar o resultado de uma equação de segundo grau
//os metodos estão funcionando perfeitamente bem, de acordo com os teste realizados
//na classe Teste.

package aula1;

public class EquacaoDeSegundoGrau {
    public double x1(double a, double b, double c){
        double result, delta;
        delta = Math.sqrt((b*b) - 4*a*c);
        result = (-b+delta)/2*a;
        return result;
    }

    public double x2(double a, double b, double c){
        double result, delta;
        delta = Math.sqrt((b*b) - 4*a*c);
        result = (-b-delta)/2*a;
        return result;
    }
}