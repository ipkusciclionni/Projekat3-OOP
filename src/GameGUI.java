import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JScrollPane;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class GameGUI extends JFrame {

    private static final long serialVersionUID = 1L;

    private Game game;
    private Player2 player;

    private JTextField poljeIme;
    private JTextField poljeHealth;
    private JTextField poljeX;
    private JTextField poljeY;
    private JTextField poljeSirina;
    private JTextField poljeVisina;

    private JComboBox<String> izborOblika;

    private JButton dugmePokreni;
    private JButton dugmeSacuvaj;

    private JTextArea izlaz;

    public GameGUI() {

        super("Projekat3 - Game Setup");

        this.setSize(850, 500);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setLayout(new BorderLayout(10, 10));

        // Forma za unos igraca

        JPanel panelForma = new JPanel(new GridLayout(7, 2, 5, 5));

        poljeIme = new JTextField("Petar Petrovic");
        poljeHealth = new JTextField("85");
        poljeX = new JTextField("10");
        poljeY = new JTextField("5");
        poljeSirina = new JTextField("32");
        poljeVisina = new JTextField("32");

        String[] oblici = {"Square", "Rectangle"};
        izborOblika = new JComboBox<>(oblici);

        panelForma.add(new JLabel("Ime igraca:"));
        panelForma.add(poljeIme);

        panelForma.add(new JLabel("Health (0-100):"));
        panelForma.add(poljeHealth);

        panelForma.add(new JLabel("X pozicija:"));
        panelForma.add(poljeX);

        panelForma.add(new JLabel("Y pozicija:"));
        panelForma.add(poljeY);

        panelForma.add(new JLabel("Oblik kolajdera:"));
        panelForma.add(izborOblika);

        panelForma.add(new JLabel("Sirina:"));
        panelForma.add(poljeSirina);

        panelForma.add(new JLabel("Visina:"));
        panelForma.add(poljeVisina);

        // Dugmad

        dugmePokreni = new JButton("Pokreni igru");
        dugmeSacuvaj = new JButton("Sacuvaj");

        dugmeSacuvaj.setEnabled(false);

        ObradaDugmadi obrada = new ObradaDugmadi();

        dugmePokreni.addActionListener(obrada);
        dugmeSacuvaj.addActionListener(obrada);

        JPanel panelDugmad = new JPanel(new GridLayout(2, 1, 5, 5));

        panelDugmad.add(dugmePokreni);
        panelDugmad.add(dugmeSacuvaj);

        JPanel lijeviPanel = new JPanel(new BorderLayout(5, 5));

        lijeviPanel.add(panelForma, BorderLayout.NORTH);
        lijeviPanel.add(panelDugmad, BorderLayout.SOUTH);

        this.add(lijeviPanel, BorderLayout.WEST);

        // Prikaz rezultata

        izlaz = new JTextArea();
        izlaz.setEditable(false);
        izlaz.setFont(new Font("Monospaced", Font.PLAIN, 12));

        this.add(new JScrollPane(izlaz), BorderLayout.CENTER);
    }

    // Prikaz rezultata igre

    private void osvjezi() {

        StringBuilder sb = new StringBuilder();

        sb.append("IGRAC:\n");
        sb.append(player).append("\n");

        sb.append("\nSVI NEPRIJATELJI:\n");

        for (Enemy2 e : game.getEnemies()) {
            sb.append(e).append("\n");
        }

        sb.append("\nNEPRIJATELJI U KOLIZIJI:\n");

        for (Enemy2 e : game.collidingWithPlayer()) {
            sb.append(e).append("\n");
        }

        sb.append("\nEVENT LOG:\n");

        for (String dogadjaj : game.getEventLog()) {
            sb.append(dogadjaj).append("\n");
        }

        izlaz.setText(sb.toString());
        izlaz.setCaretPosition(0);
    }

    // Unutrasnja klasa za obradu dugmadi

    public class ObradaDugmadi implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {

            if (e.getSource() == dugmePokreni) {

                dugmeSacuvaj.setEnabled(false);

                try {

                    String ime = poljeIme.getText();

                    int health = Integer.parseInt(poljeHealth.getText());
                    int x = Integer.parseInt(poljeX.getText());
                    int y = Integer.parseInt(poljeY.getText());
                    int sirina = Integer.parseInt(poljeSirina.getText());
                    int visina = Integer.parseInt(poljeVisina.getText());

                    Collidable collider;

                    if (izborOblika.getSelectedItem().equals("Square")) {

                        if (sirina != visina) {
                            throw new IllegalArgumentException(
                                    "Stranice kvadrata moraju biti jednake!");
                        }

                        collider = new SquareCollider(sirina);

                    } else {

                        collider = new RectangleCollider(sirina, visina);
                    }

                    player = new Player2(x, y, collider, ime, health);

                    game = new Game(player);

                    for (Enemy2 neprijatelj : Game.loadEnemiesFromFile("enemies.txt")) {
                        game.addEnemy(neprijatelj);
                    }

                    game.resolveCollisions();

                    osvjezi();

                    dugmeSacuvaj.setEnabled(true);

                    if (player.getHealth() == 0) {

                        JOptionPane.showMessageDialog(
                                GameGUI.this,
                                "Igrac je porazen!");

                    } else {

                        JOptionPane.showMessageDialog(
                                GameGUI.this,
                                "Igrac je prezivio! HP: " + player.getHealth());
                    }

                } catch (NumberFormatException ex) {

                    JOptionPane.showMessageDialog(
                            GameGUI.this,
                            "Unesite ispravne brojeve!");

                } catch (IllegalArgumentException ex) {

                    JOptionPane.showMessageDialog(
                            GameGUI.this,
                            ex.getMessage());

                } catch (IOException ex) {

                    JOptionPane.showMessageDialog(
                            GameGUI.this,
                            "Greska pri citanju fajla: " + ex.getMessage());
                }
            }

            if (e.getSource() == dugmeSacuvaj) {

                try {

                    game.saveToFile("rezultat.txt");

                    JOptionPane.showMessageDialog(
                            GameGUI.this,
                            "Rezultat je uspjesno sacuvan!");

                } catch (IOException ex) {

                    JOptionPane.showMessageDialog(
                            GameGUI.this,
                            "Greska pri cuvanju fajla!");
                }
            }
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            GameGUI forma = new GameGUI();
            forma.setVisible(true);

        });
    }
}