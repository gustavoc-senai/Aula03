package aula03;

public class ObjetoCarro {
	public static void main(String[] args) {
		Carro carro1 = new Carro ();
		Carro carro2 = new Carro ();
		Carro carro3 = new Carro ();
		Carro carro4 = new Carro ();
		
		carro1.setMarca("Ford");
		carro1.setModelo("Mustang");
		carro1.setCor("Azul");
		carro1.setAno(2025);
		
		carro2.setMarca("Chevrolet");
		carro2.setModelo("Camaro");
		carro2.setCor("Amarelo");
		carro2.setAno(2020);
		
		carro3.setMarca("BWM");
		carro3.setModelo("320i");
		carro3.setCor("Preto");
		carro3.setAno(2019);
		
		carro4.setMarca("Lamborghini");
		carro4.setModelo("Huracan");
		carro4.setCor("Verde");
		carro4.setAno(2026);
		
		System.out.println("\n --- CARRO 1 ---");
		System.out.println(carro1.getMarca());
		System.out.println(carro1.getModelo());
		System.out.println(carro1.getCor());
		System.out.println(carro1.getAno());
		
		System.out.println("\n --- CARRO 2 ---");
		System.out.println(carro2.getMarca());
		System.out.println(carro2.getModelo());
		System.out.println(carro2.getCor());
		System.out.println(carro2.getAno());
		
		System.out.println("\n --- CARRO 3 ---");
		System.out.println(carro3.getMarca());
		System.out.println(carro3.getModelo());
		System.out.println(carro3.getCor());
		System.out.println(carro3.getAno());
		
		System.out.println("\n --- CARRO 4 ---");
		System.out.println(carro4.getMarca());
		System.out.println(carro4.getModelo());
		System.out.println(carro4.getCor());
		System.out.println(carro4.getAno());
	}
}
