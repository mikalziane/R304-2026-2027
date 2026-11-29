package rectangle;

public class Rectangle {
	private int hauteur, largeur;
	public Rectangle (int hauteur, int largeur) {
		this.hauteur = hauteur;
		this.largeur = largeur;
	}
	public int getSurface() { return largeur*hauteur;}
	public void afficher() {
		System.out.println("Rectangle");
		for (int y = 1; y <= hauteur; ++y) {
			for (int x = 1; x <= largeur; ++x)
				System.out.print('*');
			System.out.println();
		}
	}
	public static void main(String[] args) {
		Rectangle r = new Rectangle(3, 5);
		r.afficher();
	}
}
