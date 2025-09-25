package application;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

public class Program {

	public static void main(String[] args) {
		final Integer valores[] = { 2, 1, 3, 4, 7, 2, 1, 7, 7, 3, 8, 9, 1, 3, 7, 9, 2 };

		final var contadorValores = contarValores(valores);

		final var listaElementos = classificarElementos(contadorValores);

		listaElementos.forEach(System.out::println);
	}

	public static Map<Integer, Integer> contarValores(Integer valores[]) {
		Map<Integer, Integer> contadorValores = new HashMap<>();

		Stream.of(valores).forEach(numero -> {
			if (contadorValores.containsKey(numero)) {
				contadorValores.put(numero, contadorValores.get(numero) + 1);
			} else {
				contadorValores.put(numero, 1);
			}
		});

		return contadorValores;
	}

	public static List<Elemento> classificarElementos(Map<Integer, Integer> valores) {
		List<Elemento> elementos = new ArrayList<>();

		valores.forEach((chave, valor) -> elementos.add(new Elemento(chave, valor)));
		Collections.sort(elementos);

		return elementos;
	}
}

record Elemento(int chave, int valor) implements Comparable<Elemento> {

	@Override
	public int compareTo(Elemento outro) {
		return -Integer.compare(this.valor, outro.valor);
	}

	@Override
	public String toString() {
		return String.format("Valor %d: %d ocorrências", chave, valor);
	}
}
