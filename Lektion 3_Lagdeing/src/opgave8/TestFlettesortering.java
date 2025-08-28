package opgave8;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class TestFlettesortering {

	public static void main(String[] args) throws InterruptedException {
		List<Integer> list = new ArrayList<>();
		Random r = new Random();
		int antal = 1_000_000;

		for (int i = 0; i < antal; i++) {
			list.add(Math.abs(r.nextInt() % 10000));
		}


		int mid = list.size() / 2;

		Thread t1 = new Thread(new SorterTraad(list, 0, mid - 1));
		Thread t2 = new Thread(new SorterTraad(list, mid, list.size() - 1));

		long l1 = System.nanoTime();

		t1.start();
		t2.start();
		t1.join();
		t2.join();

		FletteSortering fletter = new FletteSortering();
		fletter.merge(list, 0, mid - 1, list.size() - 1);

		long l2 = System.nanoTime();

		System.out.println("Køretiden med to tråde: " + (l2 - l1) / 1_000_000 + " ms");
	}
}
