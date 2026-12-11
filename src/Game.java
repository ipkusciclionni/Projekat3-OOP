import java.io.PrintWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.FileReader;

public class Game {

    private Player2 player;
    private ArrayList<Enemy2> enemies;
    private ArrayList<String> eventLog;

    public Game(Player2 player) {
        this.player = player;
        enemies = new ArrayList<>();
        eventLog = new ArrayList<>();
    }

    public Player2 getPlayer() {
        return player;
    }

    public ArrayList<Enemy2> getEnemies() {
        return enemies;
    }

    public ArrayList<String> getEventLog() {
        return eventLog;
    }

    public boolean checkCollision(Player2 p, Enemy2 e) {
        return p.intersects(e);
    }

    public void decreaseHealth(Player2 p, Enemy2 e) {

        int steta = e.attack();

        int staroZdravlje = p.getHealth();
        int novoZdravlje = staroZdravlje - steta;

        if (novoZdravlje < 0) {
            novoZdravlje = 0;
        }

        p.setHealth(novoZdravlje);

        eventLog.add("Hit: " + p.getName()
                + " by " + e.getType()
                + " for " + steta
                + " -> HP " + staroZdravlje
                + " -> " + novoZdravlje);
    }

    public void addEnemy(Enemy2 e) {

        enemies.add(e);

        eventLog.add("Dodat neprijatelj: " + e.getType());
    }

    public ArrayList<Enemy2> findByType(String query) {

        ArrayList<Enemy2> rezultat = new ArrayList<>();

        for (Enemy2 e : enemies) {
            if (e.getType().toLowerCase().contains(query.toLowerCase())) {
                rezultat.add(e);
            }
        }

        return rezultat;
    }

    public ArrayList<Enemy2> collidingWithPlayer() {

        ArrayList<Enemy2> sudari = new ArrayList<>();

        for (Enemy2 e : enemies) {
            if (checkCollision(player, e)) {
                sudari.add(e);
            }
        }

        return sudari;
    }

    public void resolveCollisions() {

        for (Enemy2 e : enemies) {
            if (checkCollision(player, e)) {
                decreaseHealth(player, e);
            }
        }
    }
    public static ArrayList<Enemy2> loadEnemiesFromFile(String path) throws IOException {

        ArrayList<Enemy2> lista = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {

            br.readLine();

            String linija;

            while ((linija = br.readLine()) != null) {

                if (linija.trim().isEmpty()) {
                    continue;
                }

                String[] djelovi = linija.split(",", -1);

                if (djelovi.length != 9) {
                    throw new IllegalArgumentException("Neispravna linija: " + linija);
                }

                String tip = djelovi[0].trim();
                String klasa = djelovi[1].trim();
                int damage = Integer.parseInt(djelovi[2].trim());
                int health = Integer.parseInt(djelovi[3].trim());
                int x = Integer.parseInt(djelovi[4].trim());
                int y = Integer.parseInt(djelovi[5].trim());
                String oblik = djelovi[6].trim();
                int sirina = Integer.parseInt(djelovi[7].trim());
                int visina = Integer.parseInt(djelovi[8].trim());

                Collidable collider;

                if (oblik.equalsIgnoreCase("square")) {

                    if (sirina != visina) {
                        throw new IllegalArgumentException("Neispravne dimenzije kvadrata!");
                    }

                    collider = new SquareCollider(sirina);

                } else if (oblik.equalsIgnoreCase("rectangle")) {

                    collider = new RectangleCollider(sirina, visina);

                } else {
                    throw new IllegalArgumentException("Nepoznat oblik: " + oblik);
                }

                Enemy2 neprijatelj;

                if (klasa.equalsIgnoreCase("melee")) {

                    neprijatelj = new MeleeEnemy(x, y, collider, tip, damage, health);

                } else if (klasa.equalsIgnoreCase("boss")) {

                    neprijatelj = new BossEnemy(x, y, collider, tip, damage, health);

                } else {
                    throw new IllegalArgumentException("Nepoznata klasa: " + klasa);
                }

                lista.add(neprijatelj);
            }
        }

        return lista;
    }
    
    public void saveToFile(String filename) throws IOException {

        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {

            pw.println("IGRAC:");
            pw.println(player);

            pw.println("\nNEPRIJATELJI:");

            for (Enemy2 e : enemies) {
                pw.println(e);
            }
            pw.println("\nNEPRIJATELJI U KOLIZIJI:");

            for (Enemy2 e : collidingWithPlayer()) {
                pw.println(e);
            }
            pw.println("\nEVENT LOG:");

            for (String dogadjaj : eventLog) {
                pw.println(dogadjaj);
            }
        }
    }
    
    public static void main(String[] args) throws IOException {
        Player2 p = new Player2(
                10, 5, new SquareCollider(32),
                "peTAr petrović", 85);

        Game game = new Game(p);

        for (Enemy2 e : loadEnemiesFromFile("enemies.txt")) {
            game.addEnemy(e);
        }

        System.out.println("SVI NEPRIJATELJI:");

        for (Enemy2 e : game.enemies) {
            System.out.println(e);
        }

        System.out.println("\nPRETRAGA - gob:");

        ArrayList<Enemy2> pronadjeni = game.findByType("gob");

        for (Enemy2 e : pronadjeni) {
            System.out.println(e);
        }

        System.out.println("\nNEPRIJATELJI U KOLIZIJI:");

        ArrayList<Enemy2> sudari = game.collidingWithPlayer();

        for (Enemy2 e : sudari) {
            System.out.println(e);
        }

        System.out.println("\nIGRAC PRIJE SUDARA:");
        System.out.println(p);

        game.resolveCollisions();

        System.out.println("\nIGRAC POSLIJE SUDARA:");
        System.out.println(p);

        System.out.println("\nEVENT LOG:");

        for (String dogadjaj : game.eventLog) {
            System.out.println(dogadjaj);
        }

        game.saveToFile("rezultat.txt");

    } 
    }
