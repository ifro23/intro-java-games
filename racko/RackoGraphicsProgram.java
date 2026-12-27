import acm.program.*;
import acm.graphics.*;
import java.awt.Color;
import java.awt.event.*;
import javax.swing.*;

public class RackoGraphicsProgram extends GraphicsProgram
{

    private static final int WINDOWSIZE = 500;
    private static final int OFFSET = 20;
    private static final int CARDHEIGHT = 40;
    private static final int MINCARDWIDTH = 60;

    private static final int GAME_OVER = -1;
    private static final int PICK_DECK_OR_DISCARD = 0;
    private static final int PICK_CARD_FROM_HAND = 1;
    private static final int WAITING_FOR_COMPUTER_MOVE = 2;

    private RackoGame game;
    private ComputerPlayer computer;
    private int gameState;
    private JLabel status;
    private int replacementCardValue;

    public void run()
    {
        initWindow();
        initVariables();
        drawGraphics();
        while (gameState != GAME_OVER)
        {
            pause(15);
            if (game.computerWins())
            {
                status.setText("Computer Wins!");
                pause(1000);
                gameState = GAME_OVER;
            }
            if (game.playerWins())
            {
                status.setText("You win!");
                pause(1000);
                gameState = GAME_OVER;
            }
            if (gameState == WAITING_FOR_COMPUTER_MOVE)
            {
                makeComputerMove();
            }
        }
    }

    public void initVariables()
    {
        game = new RackoGame();
        gameState = PICK_DECK_OR_DISCARD;
        computer = new PrettyGoodComputerPlayer();
    }

    public void initWindow()
    {
        setSize(WINDOWSIZE, WINDOWSIZE);
        setTitle("Rack-o");
        status = new JLabel("Your move!  Click on deck or discard pile.");
        add(status, NORTH);
    }

    public void drawGraphics()
    {
        drawLabel();
        discardPile();
        playerHand();
    }

    public void drawLabel()
    {
        GLabel deck = new GLabel("Deck", OFFSET, WINDOWSIZE/3);
        deck.setColor(Color.red);
        add(deck);
    }

    public void discardPile()
    {
        GImage discardCard = getCardForValue(game.peekAtTopCardFromDiscardPile());
        discardCard.setColor(Color.blue);
        add(discardCard);
        discardCard.setLocation(OFFSET, WINDOWSIZE/3 + WINDOWSIZE/3);

    }

    public void playerHand()
    {
        for (int i = 0;  i < game.getPlayerHand().length; i++)
        {
            GImage card = getCardForValue(game.getPlayerHand()[i]);
            add(card);
            card.setLocation(WINDOWSIZE/2 + OFFSET, 40*i + OFFSET);
        }
    }

    public void mouseClicked(MouseEvent event)
    {
        if (gameState == GAME_OVER)
        {
            return;
        }
        if (gameState == WAITING_FOR_COMPUTER_MOVE)
        {
            return;
        }
        if (gameState == PICK_DECK_OR_DISCARD)
        {
            GObject clicked = getElementAt(event.getX(), event.getY());
            if (clicked == null)
            {
            }
            if (clicked.getColor() == Color.blue)
            {
                replacementCardValue = game.peekAtTopCardFromDiscardPile();
                status.setText("Where do you want to put " + replacementCardValue + "? Click on a card in your hand.");
                gameState = PICK_CARD_FROM_HAND;
            }
            if (clicked.getColor() == Color.red)
            {
                replacementCardValue = game.removeTopCardFromDeck();
                GImage topCard = getCardForValue(replacementCardValue);
                topCard.setColor(Color.pink);
                add(topCard);
                status.setText("Where do you want to put " + replacementCardValue + "? Click on a card in your hand.");
                gameState = PICK_CARD_FROM_HAND;
            }
        }
        else if (gameState == PICK_CARD_FROM_HAND)
        {
            replaceCard(event);
        }
    }

    public void replaceCard(MouseEvent event)
    {
        GObject selected = getElementAt(event.getX(), event.getY());
        if (selected.getColor() == Color.blue || selected.getColor() == Color.red
        ||selected.getColor() == Color.pink)
        {
        }
        else
        {
            int[] deck = game.getPlayerHand();
            for (int i = 0; i < 10; i++)
            {
                if (deck[i] == getValueForCard(selected))
                {
                    game.makeMove(replacementCardValue, i, game.getPlayerHand());
                    if (getElementAt(10, 10) != null)
                        remove(getElementAt(10, 10));
                }
            }
            removeAll();
            drawGraphics();
            gameState = WAITING_FOR_COMPUTER_MOVE;
        }

    }

    private void makeComputerMove()
    {
        status.setText("Computer's  turn...");
        pause(1000);
        boolean discard = computer.shouldDrawFromDiscardPile(game.peekAtTopCardFromDiscardPile(),
                game.getComputerHand());
        if (!discard)
        {
            replacementCardValue = game.removeTopCardFromDeck();
            status.setText("Computer has drawn from the deck!");
            pause(1000);
        }

        else
        {
            replacementCardValue = game.removeTopCardFromDiscardPile();
            status.setText("Computer has drawn from the discard pile!");
            pause(1000);
        }
        int index = computer.getIndexForReplacementCard(replacementCardValue, game.getComputerHand());
        game.makeMove(replacementCardValue, index, game.getComputerHand());
        removeAll();
        drawGraphics();
        if (!game.computerWins())
        {
            status.setText("Computer has placed card #" + index + " in the discard pile!");
            pause(1000);
            status.setText("The computer made a move.");
            pause(1000);
            status.setText("Your move! Draw from the deck or discard pile");
            gameState = PICK_DECK_OR_DISCARD;
        }
    }

    private GImage getCardForValue(int cardValue)
    {
        return new GImage("card_"+cardValue+".png");
    }

    private int getValueForCard(GObject card)
    {
        return (int)(card.getWidth()-MINCARDWIDTH);
    }

}
