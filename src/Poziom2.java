
import javax.swing.*;
import java.awt.*;

public class Poziom2 extends JFrame {

    // Konstruktor
    public Poziom2() {

        // Ustawienia okna
        setTitle("poziom 2");
        setSize(1500, 1150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel tła
        JPanel tlo = new JPanel();
        tlo.setLayout(new BoxLayout(tlo, BoxLayout.Y_AXIS));
        tlo.setBackground(new Color(40, 30, 35));

        // Tytuł gry
        JLabel tytul = new JLabel("Poziom 2");
        tytul.setFont(new Font("Serif", Font.BOLD, 54));
        tytul.setForeground(new Color(226, 185, 105));
        tytul.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Przyciski menu
        JButton powrot = utworzPrzycisk("Powrót do menu");
        JButton wyjscie = utworzPrzycisk("Wyjście");

        // Co się stanie po kliknięciu
        powrot.addActionListener(e -> {
            Main menu = new Main();
            menu.setVisible(true);

            this.dispose();
        });

        wyjscie.addActionListener(e -> System.exit(0));

        // Rozmieszczenie elementów
        tlo.add(Box.createVerticalStrut(100));
        tlo.add(tytul);
        tlo.add(Box.createVerticalStrut(18));
        tlo.add(powrot);
        tlo.add(Box.createVerticalStrut(18));
        tlo.add(wyjscie);

        add(tlo);
    }

    // Metoda tworząca przyciski
    private JButton utworzPrzycisk(String tekst) {

        JButton przycisk = new JButton(tekst);

        przycisk.setFont(new Font("Serif", Font.BOLD, 20));
        przycisk.setForeground(new Color(239, 216, 166));
        przycisk.setBackground(new Color(75, 51, 58));
        przycisk.setFocusPainted(false);
        przycisk.setAlignmentX(Component.CENTER_ALIGNMENT);
        przycisk.setPreferredSize(new Dimension(300, 50));
        przycisk.setMaximumSize(new Dimension(300, 50));

        przycisk.setBorder(BorderFactory.createLineBorder(
                new Color(174, 132, 70), 2
        ));

        przycisk.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        return przycisk;
    }

    // Uruchomienie programu
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            Poziom1 gra = new Poziom1();
            gra.setVisible(true);
        });
    }
}