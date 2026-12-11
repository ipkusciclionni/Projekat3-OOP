
public abstract class GameObject {
    private int x;
    private int y;
    private Collidable collider;

    public GameObject(int x, int y, Collidable collider) {

        if (collider == null) {
            throw new IllegalArgumentException("Kolajder must have!");
        }

        this.x = x;
        this.y = y;
        this.collider = collider;
    }
    public int getX() {
        return x;
    }
    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public Collidable getCollider() {
        return collider;
    }
    public int getWidth() {
        return collider.getWidth();
    }
    public int getHeight() {
        return collider.getHeight();
    }
    public abstract String getDisplayName();

    public boolean intersects(GameObject other) {

        return collider.intersects(x, y,
                other.getCollider(),
                other.getX(), other.getY());
    }
    @Override
    public String toString() {
        return getDisplayName() + " @ (" + x + "," + y + ") "+ getWidth() + "x" + getHeight();
    }
}