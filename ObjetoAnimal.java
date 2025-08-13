package aula03;

public class ObjetoAnimal {
	public static void main(String[] args) {
		
		Animal animal1 = new Animal ();
		Animal animal2 = new Animal ();
		Animal animal3 = new Animal ();
		Animal animal4 = new Animal ();
		Animal animal5 = new Animal ();
		Animal animal6 = new Animal ();
		Animal animal7 = new Animal ();
		
		animal1.setNome("Josefa");
		animal1.setIdade("4 anos");
		animal1.setEspecie("Vaca");
		animal1.setSom("Mugir");
		
		animal2.setNome("Osvaldo");
		animal2.setIdade("2 meses");
		animal2.setEspecie("Bezerro");
		animal2.setSom("Mugir");
		
		animal3.setNome("Claudio");
		animal3.setIdade("11 meses");
		animal3.setEspecie("Cabrito");
		animal3.setSom("Berregar");
		
		animal4.setNome("Flok");
		animal4.setIdade("2 anos");
		animal4.setEspecie("Cachorro");
		animal4.setSom("Latir");
		
		animal5.setNome("Edivana");
		animal5.setIdade("5 anos");
		animal5.setEspecie("Coelha");
		animal5.setSom("Rosnar");
		
		animal6.setNome("Cleber");
		animal6.setIdade("6 meses");
		animal6.setEspecie("Coelho");
		animal6.setSom("Rosnar");
		
		animal7.setNome("Pintadinha");
		animal7.setIdade("1 ano");
		animal7.setEspecie("Galinha");
		animal7.setSom("Cacarejar");
		
		System.out.println("\n -- ANIMAL 1 --");
		System.out.println(animal1.getNome());
		System.out.println(animal1.getIdade());
		System.out.println(animal1.getEspecie());
		System.out.println(animal1.getSom());
		
		System.out.println("\n -- ANIMAL 2 --");
		System.out.println(animal2.getNome());
		System.out.println(animal2.getIdade());
		System.out.println(animal2.getEspecie());
		System.out.println(animal2.getSom());
		
		System.out.println("\n -- ANIMAL 3 --");
		System.out.println(animal3.getNome());
		System.out.println(animal3.getIdade());
		System.out.println(animal3.getEspecie());
		System.out.println(animal3.getSom());
		
		System.out.println("\n -- ANIMAL 4 --");
		System.out.println(animal4.getNome());
		System.out.println(animal4.getIdade());
		System.out.println(animal4.getEspecie());
		System.out.println(animal4.getSom());
		
		System.out.println("\n -- ANIMAL 5 --");
		System.out.println(animal5.getNome());
		System.out.println(animal5.getIdade());
		System.out.println(animal5.getEspecie());
		System.out.println(animal5.getSom());
		
		System.out.println("\n -- ANIMAL 6 --");
		System.out.println(animal6.getNome());
		System.out.println(animal6.getIdade());
		System.out.println(animal6.getEspecie());
		System.out.println(animal6.getSom());
		
		System.out.println("\n -- ANIMAL 7 --");
		System.out.println(animal7.getNome());
		System.out.println(animal7.getIdade());
		System.out.println(animal7.getEspecie());
		System.out.println(animal7.getSom());
	}
}