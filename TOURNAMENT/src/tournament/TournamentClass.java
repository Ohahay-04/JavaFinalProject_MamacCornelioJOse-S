/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tournament;

import java.awt.Font;
import java.awt.GridLayout;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

/**
 *
 * @author Student
 */

    class Player {
    String name;
    int losses;

    public Player(String cj) {
        this.name = cj;
        this.losses = 0;
    }

    @Override
    public String toString() {
        return name + " (Losses: " + losses + ")";
    }
}

public class TournamentClass extends JFrame {
    private java.util.List<Player> winnersBracket = new ArrayList<>();
    private java.util.List<Player> losersBracket = new ArrayList<>();
    private java.util.List<Player> eliminated = new ArrayList<>();

    private JPanel matchPanel;
    private JLabel matchLabel;
    private JButton player1Button, player2Button;
    private int matchIndex = 0;
    private boolean isWinnersRound = true;

    private java.util.List<Player> currentBracket;
    private java.util.List<Player> nextBracket;

    public TournamentClass() {
        
        
        
        setTitle("Double Elimination Tournament");
        setSize(500, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Initialize players
        for (int i = 1; i <= 8; i++) {
            winnersBracket.add(new Player("Player " + i));
        }

        matchPanel = new JPanel();
        matchPanel.setLayout(new GridLayout(3, 1));

        matchLabel = new JLabel("Match: ", SwingConstants.CENTER);
        matchLabel.setFont(new Font("Arial", Font.BOLD, 16));

        player1Button = new JButton();
        player2Button = new JButton();

        matchPanel.add(matchLabel);
        matchPanel.add(player1Button);
        matchPanel.add(player2Button);

        add(matchPanel);

        player1Button.addActionListener(e -> selectWinner(currentBracket.get(matchIndex), currentBracket.get(matchIndex + 1)));
        player2Button.addActionListener(e -> selectWinner(currentBracket.get(matchIndex + 1), currentBracket.get(matchIndex)));

        startRound(true); // start with winners bracket
    }

    private void startRound(boolean winnersRound) {
        isWinnersRound = winnersRound;
        currentBracket = winnersRound ? winnersBracket : losersBracket;
        nextBracket = winnersRound ? losersBracket : eliminated;
        matchIndex = 0;

        if (currentBracket.size() == 0) {
            // Switch bracket if empty
            if (winnersBracket.size() > 0) startRound(false);
            else showWinner();
            return;
        }

        if (currentBracket.size() == 1 && !winnersRound) {
            showWinner();
            return;
        }

        showNextMatch();
    }

    private void showNextMatch() {
        if (matchIndex >= currentBracket.size()) {
            // Round over
            if (isWinnersRound) winnersBracket = new ArrayList<>(currentBracket);
            else losersBracket = new ArrayList<>(currentBracket);

            // Switch round
            startRound(!isWinnersRound);
            return;
        }

        if (matchIndex + 1 >= currentBracket.size()) {
            // Odd player automatically advances
            matchIndex += 2;
            showNextMatch();
            return;
        }

        Player p1 = currentBracket.get(matchIndex);
        Player p2 = currentBracket.get(matchIndex + 1);

        matchLabel.setText("Match: " + p1.name + " vs " + p2.name);
        player1Button.setText(p1.name);
        player2Button.setText(p2.name);
    }

    private void selectWinner(Player winner, Player loser) {
        // Update losses
        loser.losses++;
        if (loser.losses < 2) nextBracket.add(loser);
        else eliminated.add(loser);

        // Winner stays
        currentBracket.set(matchIndex / 2, winner);

        matchIndex += 2;
        showNextMatch();
    }

    private void showWinner() {
        Player champion = !winnersBracket.isEmpty() ? winnersBracket.get(0) : losersBracket.get(0);
        JOptionPane.showMessageDialog(this, "Tournament Winner: " + champion.name);
        System.exit(0);
    }

    
}
 
    
    

