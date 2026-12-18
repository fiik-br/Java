package introducaoclasses.test;

import introducaoclasses.dominio.Carro;

public class CarroTest01 {
    public static void main(String[] args) {
        Carro carro1 = new Carro();
        Carro carro2 = new Carro();

        carro1.nome = "Opala";
        carro1.modelo = "Chevrolet Opala";
        carro1.ano = 1971;

        carro2.nome = "Volkswagen Fusca";
        carro2.modelo = "1300";
        carro2.ano = 1968;

        System.out.println("O primeiro modelo apresentado é: " + carro1.nome + " | modelo: " + carro1.modelo + " | ano: " + carro1.ano);
        System.out.println("O segundo modelo apresentado é: " + carro2.nome + " | modelo: " + carro2.modelo + " | ano: " + carro2.ano);
    }
}
