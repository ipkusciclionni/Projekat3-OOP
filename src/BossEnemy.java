
public class BossEnemy extends Enemy2 {

    public BossEnemy(int x, int y, Collidable collider,
                     String type, int damage, int health) {

        super(x, y, collider, type, damage, health);
    }
    @Override
    public int attack() {
        return getDamage() * 2;
    }
    @Override
    public String getDisplayName() {
        return "BossEnemy(" + getType() + ")";
    }
}