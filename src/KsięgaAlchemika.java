
import javax.swing.*;
import java.awt.*;

public class KsięgaAlchemika extends JFrame {

    private final Color TLO = new Color(40, 30, 35);
    private final Color ZLOTO = new Color(226, 185, 105);
    private final Color BORDO = new Color(75, 51, 58);
    private final Color RAMKA = new Color(174, 132, 70);

    public KsięgaAlchemika() {

        // Ustawienia okna
        setTitle("Księga Alchemika");
        setSize(1500, 1150);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Główne tło
        JPanel tlo = new JPanel();
        tlo.setLayout(new BoxLayout(tlo, BoxLayout.Y_AXIS));
        tlo.setBackground(TLO);
        tlo.setBorder(
                BorderFactory.createEmptyBorder(20, 25, 20, 25)
        );

        // Tytuł
        JLabel tytul = new JLabel("KSIĘGA ALCHEMIKA");

        tytul.setFont(MojeCzcionki.CzcionkaUnifraktur(50));
        tytul.setForeground(ZLOTO);
        tytul.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Opis
        JLabel opis = new JLabel(
                "<html><div style='text-align:center;'>" +
                        "Do tego, który odważył się sięgnąć po wiedzę zawartą w owej księdze.<br>" +
                        "Nie każda reakcja prowadzi do stworzenia czegoś pożytecznego." +
                        "</div></html>"
        );

        opis.setFont(new Font("Serif", Font.ITALIC, 22));
        opis.setForeground(new Color(200, 180, 160));
        opis.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Podtytuł
        JLabel subopis = new JLabel("✧ TABLICA MENDELEJEWA ✧");

        subopis.setFont(MojeCzcionki.CzcionkaUnifraktur(32));
        subopis.setForeground(ZLOTO);
        subopis.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Panel całej tablicy
        JPanel tablicaPanel = new JPanel(
                new GridBagLayout()
        );

        tablicaPanel.setBackground(TLO);

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(3, 3, 3, 3);
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1;
        gbc.weighty = 1;

        // Dane wszystkich 118 pierwiastków
        String[] symbole = {
                "H","He","Li","Be","B","C","N","O","F","Ne",
                "Na","Mg","Al","Si","P","S","Cl","Ar",
                "K","Ca","Sc","Ti","V","Cr","Mn","Fe","Co","Ni",
                "Cu","Zn","Ga","Ge","As","Se","Br","Kr",
                "Rb","Sr","Y","Zr","Nb","Mo","Tc","Ru","Rh","Pd",
                "Ag","Cd","In","Sn","Sb","Te","I","Xe",
                "Cs","Ba","La","Hf","Ta","W","Re","Os","Ir","Pt",
                "Au","Hg","Tl","Pb","Bi","Po","At","Rn",
                "Fr","Ra","Ac","Rf","Db","Sg","Bh","Hs","Mt","Ds",
                "Rg","Cn","Nh","Fl","Mc","Lv","Ts","Og",
                "Ce","Pr","Nd","Pm","Sm","Eu","Gd","Tb","Dy","Ho",
                "Er","Tm","Yb","Lu",
                "Th","Pa","U","Np","Pu","Am","Cm","Bk","Cf","Es",
                "Fm","Md","No","Lr"
        };

        String[] nazwy = {
                "Wodór","Hel","Lit","Beryl","Bor","Węgiel","Azot","Tlen","Fluor","Neon",
                "Sód","Magnez","Glin","Krzem","Fosfor","Siarka","Chlor","Argon",
                "Potas","Wapń","Skand","Tytan","Wanad","Chrom","Mangan","Żelazo","Kobalt","Nikiel",
                "Miedź","Cynk","Gal","German","Arsen","Selen","Brom","Krypton",
                "Rubid","Stront","Itr","Cyrkon","Niob","Molibden","Technet","Ruten","Rod","Pallad",
                "Srebro","Kadm","Ind","Cyna","Antymon","Tellur","Jod","Ksenon",
                "Cez","Bar","Lantan","Hafn","Tantal","Wolfram","Ren","Osm","Iryd","Platyna",
                "Złoto","Rtęć","Tal","Ołów","Bizmut","Polon","Astat","Radon",
                "Frans","Rad","Aktyn","Rutherford","Dubn","Seaborg","Bohr","Has","Meitner","Darmstadt",
                "Roentgen","Kopernik","Nihon","Flerow","Moskow","Liwer","Tenes","Oganeson",
                "Cer","Prazeodym","Neodym","Promet","Samar","Europ","Gadolin","Terb","Dysproz","Holm",
                "Erb","Tul","Iterb","Lutet",
                "Tor","Protaktyn","Uran","Neptun","Pluton","Ameryk","Kiur","Berkel","Kaliforn","Einstein",
                "Ferm","Mendelew","Nobel","Lorens"
        };

        // Pozycje pierwiastków: okres i grupa
        int[][] pozycje = {
                {1,1},{1,18},
                {2,1},{2,2},{2,13},{2,14},{2,15},{2,16},{2,17},{2,18},
                {3,1},{3,2},{3,13},{3,14},{3,15},{3,16},{3,17},{3,18},
                {4,1},{4,2},{4,3},{4,4},{4,5},{4,6},{4,7},{4,8},{4,9},{4,10},
                {4,11},{4,12},{4,13},{4,14},{4,15},{4,16},{4,17},{4,18},
                {5,1},{5,2},{5,3},{5,4},{5,5},{5,6},{5,7},{5,8},{5,9},{5,10},
                {5,11},{5,12},{5,13},{5,14},{5,15},{5,16},{5,17},{5,18},
                {6,1},{6,2},{6,3},{6,4},{6,5},{6,6},{6,7},{6,8},{6,9},{6,10},
                {6,11},{6,12},{6,13},{6,14},{6,15},{6,16},{6,17},{6,18},
                {7,1},{7,2},{7,3},{7,4},{7,5},{7,6},{7,7},{7,8},{7,9},{7,10},
                {7,11},{7,12},{7,13},{7,14},{7,15},{7,16},{7,17},{7,18}
        };

        // Pierwiastki głównej tablicy
        for (int i = 0; i < pozycje.length; i++) {

            int grupa = pozycje[i][1];
            int okres = pozycje[i][0];

            dodajPrzycisk(
                    tablicaPanel,
                    symbole[i],
                    nazwy[i],
                    i + 1,
                    grupa,
                    okres,
                    gbc
            );
        }

        // Lantanowce - osobny rząd
        JLabel lantanowce = new JLabel("LANTANOWCE");

        lantanowce.setForeground(ZLOTO);
        lantanowce.setFont(new Font("Serif", Font.BOLD, 13));

        gbc.gridx = 1;
        gbc.gridy = 7;
        tablicaPanel.add(lantanowce, gbc);

        for (int i = 0; i < 14; i++) {

            int indeks = 88 + i;

            dodajPrzycisk(
                    tablicaPanel,
                    symbole[indeks],
                    nazwy[indeks],
                    indeks + 1,
                    i + 4,
                    8,
                    gbc
            );
        }

        // Aktynowce - osobny rząd
        JLabel aktynowce = new JLabel("AKTYNOWCE");

        aktynowce.setForeground(ZLOTO);
        aktynowce.setFont(new Font("Serif", Font.BOLD, 13));

        gbc.gridx = 1;
        gbc.gridy = 8;
        tablicaPanel.add(aktynowce, gbc);

        for (int i = 0; i < 14; i++) {

            int indeks = 102 + i;

            dodajPrzycisk(
                    tablicaPanel,
                    symbole[indeks],
                    nazwy[indeks],
                    indeks + 1,
                    i + 4,
                    9,
                    gbc
            );
        }

        // Przycisk powrotu
        JButton powrot = new JButton("Powrót do menu");

        powrot.setFont(MojeCzcionki.CzcionkaUnifraktur(20));
        powrot.setForeground(new Color(239, 216, 166));
        powrot.setBackground(BORDO);
        powrot.setFocusPainted(false);
        powrot.setAlignmentX(Component.CENTER_ALIGNMENT);
        powrot.setPreferredSize(new Dimension(250, 45));
        powrot.setMaximumSize(new Dimension(250, 45));

        powrot.setBorder(
                BorderFactory.createLineBorder(RAMKA, 2)
        );

        powrot.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        powrot.addActionListener(e -> {
            Main menu = new Main();
            menu.setVisible(true);
            this.dispose();
        });

        // Rozmieszczenie
        tlo.add(tytul);
        tlo.add(Box.createVerticalStrut(8));
        tlo.add(opis);
        tlo.add(Box.createVerticalStrut(15));
        tlo.add(subopis);
        tlo.add(Box.createVerticalStrut(15));
        tlo.add(tablicaPanel);
        tlo.add(Box.createVerticalStrut(20));
        tlo.add(powrot);

        add(tlo);
    }


    // Tworzenie pojedynczego przycisku
    private void dodajPrzycisk(
            JPanel panel,
            String symbol,
            String nazwa,
            int liczbaAtomowa,
            int grupa,
            int okres,
            GridBagConstraints gbc
    ) {

        JButton przycisk = new JButton(
                "<html><center>" +
                        "<small>" + liczbaAtomowa + "</small><br>" +
                        "<b>" + symbol + "</b>" +
                        "</center></html>"
        );

        przycisk.setFont(new Font("Serif", Font.BOLD, 15));
        przycisk.setForeground(ZLOTO);
        przycisk.setBackground(BORDO);
        przycisk.setFocusPainted(false);

        przycisk.setPreferredSize(new Dimension(65, 65));

        przycisk.setBorder(
                BorderFactory.createLineBorder(RAMKA, 1)
        );

        przycisk.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        // Kliknięcie pierwiastka
        przycisk.addActionListener(e -> {

            Pierwiastek p = new Pierwiastek(
                    symbol,
                    nazwa,
                    liczbaAtomowa,
                    0.0,
                    "Grupa: " + grupa +
                            "\nOkres: " + okres +
                            "\nDane szczegółowe pierwiastka można uzupełnić."
            );

            OknoPierwiastka okno =
                    new OknoPierwiastka(this, p);

            okno.setVisible(true);
        });

        gbc.gridx = grupa - 1;
        gbc.gridy = okres - 1;

        panel.add(przycisk, gbc);
    }
}
