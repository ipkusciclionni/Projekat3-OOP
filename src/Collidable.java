
public interface Collidable {
	    int getWidth();
	    int getHeight();
	    boolean overlaps(int x1, int y1, int x2, int y2, Collidable other);
		boolean intersects(int x, int y, Collidable collider, int x2, int y2);
	
	
}
