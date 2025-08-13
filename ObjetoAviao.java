package aula03;

public class ObjetoAviao {
	public static void main(String[] args) {
		Aviao aviao1 = new Aviao ();
		Aviao aviao2 = new Aviao ();
		Aviao aviao3 = new Aviao ();
		Aviao aviao4 = new Aviao ();
		
		aviao1.setModelo("Boeing 777-200ER/LR");
		aviao1.setCompanhia("Decolar");
		aviao1.setTamanho(63);
		aviao1.setQntdPassageiros(425);
		
		aviao2.setModelo("AirBus A319-100");
		aviao2.setCompanhia("Latam Airlines");
		aviao2.setTamanho(111);
		aviao2.setQntdPassageiros(142);
		
		aviao3.setModelo("McDonnell Douglas MD-88");
		aviao3.setCompanhia("Avianca");
		aviao3.setTamanho(147);
		aviao3.setQntdPassageiros(149);
		
		aviao4.setModelo("Boeing 717");
		aviao4.setCompanhia("American Airlines");
		aviao4.setTamanho(138);
		aviao4.setQntdPassageiros(134);
		
		System.out.println("\n --- AVIÃO 1 ---");
		System.out.println(aviao1.getModelo());
		System.out.println(aviao1.getCompanhia());
		System.out.println(aviao1.getTamanho());
		System.out.println(aviao1.getQntdPassageiros());
		
		System.out.println("\n --- AVIÃO 2 ---");
		System.out.println(aviao2.getModelo());
		System.out.println(aviao2.getCompanhia());
		System.out.println(aviao2.getTamanho());
		System.out.println(aviao2.getQntdPassageiros());
		
		System.out.println("\n --- AVIÃO 3 ---");
		System.out.println(aviao3.getModelo());
		System.out.println(aviao3.getCompanhia());
		System.out.println(aviao3.getTamanho());
		System.out.println(aviao3.getQntdPassageiros());
		
		System.out.println("\n --- AVIÃO 4 ---");
		System.out.println(aviao4.getModelo());
		System.out.println(aviao4.getCompanhia());
		System.out.println(aviao4.getTamanho());
		System.out.println(aviao4.getQntdPassageiros());
	}
}
