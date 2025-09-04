public class Main {
    public static void main(String[] args) {
        Figura circulo = new Circulo(5);
        Figura triangulo = new Triangulo(6, 4, 5, 5, 5);
        Figura cuadrado = new Cuadrado(4);

        System.out.println(circulo);
        System.out.printf("Área: %.2f%n", circulo.calcularArea());
        System.out.printf("Perímetro: %.2f%n%n", circulo.calcularPerimetro());

        System.out.println(triangulo);
        System.out.printf("Área: %.2f%n", triangulo.calcularArea());
        System.out.printf("Perímetro: %.2f%n%n", triangulo.calcularPerimetro());

        System.out.println(cuadrado);
        System.out.printf("Área: %.2f%n", cuadrado.calcularArea());
        System.out.printf("Perímetro: %.2f%n", cuadrado.calcularPerimetro());
    }
}