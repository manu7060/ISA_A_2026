
public class ExempleFor1 {

	public static void main(String[] args) {
		float resistance = 1000;
		float puissance;
		for (int tension = 6; tension < 20; ++tension) {
			puissance = ((float) tension * (float) tension / resistance);
			System.out.println("La puissance est = " + puissance);
			System.out.format("%4.4f\n", puissance);
		} // fin pour

	}// fin main
}// fin programme