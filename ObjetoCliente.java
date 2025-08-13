package aula03;

public class ObjetoCliente {
	public static void main(String[] args) {
		
		Cliente cliente1 = new Cliente ();
		Cliente cliente2 = new Cliente ();
		
		cliente1.setId(1);
		cliente1.setNome("Gustavo");
		cliente1.setTelefone("1599164-1051");
		cliente1.setCpf("237.606.748-01");
		cliente1.setRg("59.453.841-5");
		cliente1.setEndereco("Rua do Java");
		cliente1.setDataNascimento("15/09/2008");
		cliente1.setAltura("1,78m");
		cliente1.setRaca("Branca");
		
		
		cliente2.setId(2);
		cliente2.setNome("Bruna");
		cliente2.setTelefone("1599632-8807");
		cliente2.setCpf("33940368865");
		cliente2.setRg("00.000.000-0");
		cliente2.setEndereco("Rua do Java");
		cliente2.setDataNascimento("11/11/1984");
		cliente2.setAltura("1,64m");
		cliente2.setRaca("Branca");
		

		System.out.println("\n -- CLIENTE 1 --");
		System.out.println(cliente1.getId());
		System.out.println(cliente1.getNome());
		System.out.println(cliente1.getTelefone());
		System.out.println(cliente1.getCpf());
		System.out.println(cliente1.getRg());
		System.out.println(cliente1.getEndereco());
		System.out.println(cliente1.getDataNascimento());
		System.out.println(cliente1.getAltura());
		System.out.println(cliente1.getRaca());
		
		System.out.println("\n -- CLIENTE 2 --");
		System.out.println(cliente2.getId());
		System.out.println(cliente2.getNome());
		System.out.println(cliente2.getTelefone());
		System.out.println(cliente2.getCpf());
		System.out.println(cliente2.getRg());
		System.out.println(cliente2.getEndereco());
		System.out.println(cliente2.getDataNascimento());
		System.out.println(cliente2.getAltura());
		System.out.println(cliente2.getRaca());
	}
}
