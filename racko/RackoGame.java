import java.util.ArrayList;

public class RackoGame
{

    private ArrayList<Integer> deck;
    private ArrayList<Integer> discardPile;
    private int[] playerHand;
    private int[] computerHand;

    public RackoGame()
    {
        deck = new ArrayList<Integer>();
        discardPile = new ArrayList<Integer>();
        playerHand = new int[10];
        computerHand = new int[10];
        for (int i = 1; i < 61; i++)
        {
            deck.add(i);
        }
        shuffleMethod();
        for (int i=0; i<10; i++)
        {
            playerHand[i] = deck.get(i);
            computerHand[i] = deck.get(i+1);
            deck.remove(i + 1);
            deck.remove(i);

        }
        int index = (int)(Math.random() * deck.size());
        discardPile.add(index);
        deck.remove(index);
    }
    public void shuffleMethod()
    {
        for (int i =0; i < deck.size(); i++)
        {
            int otherCard = deck.remove(i);
            int index = (int)(Math.random() * deck.size());
            int card = deck.remove(index);
            deck.add(index, otherCard);
            deck.add(i, card);
        }
    }

    public void makeMove(int newCardValue, int handIndex, int[] hand)
    {
        discardPile.add(0, hand[handIndex]);
        hand[handIndex] = newCardValue;
        if (deck.size() <= 1)
        {
            for (int i=1; i<discardPile.size(); i++)
            {
                deck.add(discardPile.get(i));
                discardPile.remove(i);
            }
            shuffleMethod();
        }
    }

    public boolean playerWins()
    {
        for (int i=0; i < playerHand.length - 1; i++)
        {
            if (playerHand[i] > playerHand[i+1])
            {
                return false;
            }
        }
        return true;
    }

    public boolean computerWins()
    {
        for (int i=0; i<computerHand.length - 1; i++)
        {
            if (computerHand[i] > computerHand[i+1])
            {
                return false;
            }
        }
        return true;
    }

    public int removeTopCardFromDeck()
    {
        return deck.remove(0);

    }

    public int removeTopCardFromDiscardPile()
    {
        return discardPile.remove(0);
    }

    public int peekAtTopCardFromDiscardPile()
    {
        return discardPile.get(0);
    }

    public int[] getPlayerHand()
    {
        return playerHand;
    }

    public int[] getComputerHand()
    {
        return computerHand;
    }

}
