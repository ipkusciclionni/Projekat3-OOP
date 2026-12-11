
public abstract class Enemy2 extends GameObject implements Attacker {

    private String type;
    private int damage;
    private int health;

    public Enemy2(int x, int y, Collidable collider,
                  String type, int damage, int health) {

        super(x, y, collider);

        setType(type);
        setDamage(damage);
        setHealth(health);
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {

        if (type == null || type.trim().isEmpty()) {
            throw new IllegalArgumentException("Tip ne smije biti prazan!");
        }

        this.type = type.trim();
    }

    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {

        if (damage < 0 || damage > 100) {
            throw new IllegalArgumentException("Neispravan damage!");
        }

        this.damage = damage;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {

        if (health < 0 || health > 100) {
            throw new IllegalArgumentException("Neispravan health!");
        }

        this.health = health;
    }

    @Override
    public String getDisplayName() {
        return "Enemy(" + type + ")";
    }

    @Override
    public abstract int attack();

    @Override
    public String toString() {

        return super.toString()
                + " DMG=" + damage
                + " HP=" + health;
    }
}