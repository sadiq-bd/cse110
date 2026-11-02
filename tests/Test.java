public class Test {

	public static void main(String[] args) {

		int x = 5;

		float y = 60_345.93493F;

		double z = 10_567.09090909;

		System.out.println((double)x);
		System.out.println((int)y);
		System.out.println(z);

		for (int i = 0; i < args.length; i++) {
			System.out.println(args[i]);
		}	

	}

}
