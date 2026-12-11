
public class RectangleCollider implements Collidable {
    private int sirina;
    private int visina;
    public RectangleCollider(int sirina, int visina) {
        if (sirina <= 0 || visina <= 0)
            throw new IllegalArgumentException("Dimenzije su vece od 0");
        this.sirina = sirina;
        this.visina = visina;
    }
    public int getWidth() { return sirina; }
    public int getHeight() { return visina; }
    public boolean overlaps(int x1, int y1, int x2, int y2, Collidable other) {
        return x1 < x2 + other.getWidth()
            && x1 + this.getWidth() > x2
            && y1 < y2 + other.getHeight()
            && y1 + this.getHeight() > y2;
    }
	@Override
	public boolean intersects(int x, int y, Collidable collider, int x2, int y2) {
		return overlaps(x, y, x2, y2, collider);
	}
}