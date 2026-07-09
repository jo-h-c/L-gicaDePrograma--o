//testando os métodos criados na classe EquacaoDeSegundoGrau
//obs: os dois metodos estão funcionando e dando a resposta correta

package aula1;

public class Teste {
    public static void main(String[] args) throws Exception {
        EquacaoDeSegundoGrau equacao1 = new EquacaoDeSegundoGrau();

        System.out.println("a resposta da equação x² - 6x + 8 = 0 é");
        System.out.println("x1 = " + equacao1.x1(1, -6, 8));
        System.out.println("x2 = " + equacao1.x2(1, -6, 8));
    }
}
