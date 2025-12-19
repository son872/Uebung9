package p1;
import java.util.Random;

public class P1_main {
	


public static int[] randomArray(int x) {
	Random random = new Random();
	int [] arr = new int[x];
	for (int i = 0; i < x; i++) {
		arr[i] = random.nextInt();
	}
	return arr;
	
	
}
}