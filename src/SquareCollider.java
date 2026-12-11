public class SquareCollider implements Collidable {

    private int strana;

    public SquareCollider(int strana) {
        if (strana <= 0)
            throw new IllegalArgumentException("Strana mora biti veca od 0");
        this.strana = strana;
    }
    @Override
    public int getWidth() {
        return strana;
    }

    @Override
    public int getHeight() {
        return strana;
    }

    @Override
    public boolean overlaps(int x1, int y1, int x2, int y2, Collidable other) {
        return x1 < x2 + other.getWidth()
            && x1 + getWidth() > x2
            && y1 < y2 + other.getHeight()
            && y1 + getHeight() > y2;
    }

    @Override
    public boolean intersects(int x, int y, Collidable collider, int x2, int y2) {
        return overlaps(x, y, x2, y2, collider);
    }
}