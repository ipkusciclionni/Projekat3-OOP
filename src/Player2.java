
public class Player2 extends GameObject {

    private String name;
    private int health;

    public Player2(int x, int y, Collidable collider,
                   String name, int health) {

        super(x, y, collider);

        setName(name);
        setHealth(health);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Ime ne smije biti prazno!");
        }

        name = name.trim().toLowerCase();

        String[] rijeci = name.split("\\s+");
        String novoIme = "";

        for (String rijec : rijeci) {

            String prvoSlovo = rijec.substring(0, 1).toUpperCase();
            String ostatak = rijec.substring(1);

            novoIme += prvoSlovo + ostatak + " ";
        }

        this.name = novoIme.trim();
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {

        if (health < 0 || health > 100) {
            throw new IllegalArgumentException("Health mora biti od 0 do 100!");
        }

        this.health = health;
    }

    @Override
    public String getDisplayName() {
        return "Player(" + name + ")";
    }

    @Override
    public String toString() {
        return super.toString() + " HP=" + health;
    }
}