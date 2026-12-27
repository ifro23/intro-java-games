public class PrettyGoodComputerPlayer implements ComputerPlayer
{
    private int[] bestAscendingHand;

    public PrettyGoodComputerPlayer()
    {
        bestAscendingHand = new int[10];
    }

    public boolean shouldDrawFromDiscardPile(int topCardInDiscardPile, int[] hand)
    {
        bestAscendingHand = new int[10];

        for (int i = 0; i < hand.length; i++) {
            if ((i >= 0 && i < (9 - (60 - hand[i]))) ||
            (i <= 9 && hand[i] < i + 1)) {
                bestAscendingHand[i] = -1;
            }
            else {
                bestAscendingHand[i] = hand[i];
            }
        }

        bestAscendingHand = findAscendingHand(bestAscendingHand);

        return determineUse(topCardInDiscardPile, bestAscendingHand);
    }

    public int getIndexForReplacementCard(int newCardValue, int[] hand)
    {
        if (determineUse(newCardValue, bestAscendingHand))
            return choosePosition(newCardValue, bestAscendingHand);
        else
        {
            return chooseBestPossibleIndex(newCardValue, hand);
        }
    }

    private int[] findAscendingHand(int[] hand) {
        int[] ascendingHand = new int[hand.length];
        int loIndex = 0;
        int lower = 0;
        int lowerVal = 0;

        for (int a = 0; a < hand.length; a++)
        {
            ascendingHand[a] = hand[a];
        }

        for (int i = 0; i < hand.length-1; i++)
        {

            if (ascendingHand[i] == -1)
            {
                continue;
            }
            else
            {

                if (!checkIfPossible(i, lower, hand[i], lowerVal))
                {
                    ascendingHand[i] = -1;
                    continue;
                }
                for (int j = i + 1; j < hand.length; j++) {

                    if (hand[j] < hand[i] && ascendingHand[j] != -1)
                    {

                        if (j - lower >= 9 - j)
                        {

                            if (i - lower >= 9 - i)
                            {

                                if (hand[j] - hand[loIndex] > hand[i] - hand[loIndex])
                                {

                                    if (checkIfPossible(j, lower, hand[j], lowerVal))
                                    {
                                        ascendingHand[i] = -1;
                                        break;
                                    }
                                    else {
                                        ascendingHand[i] = hand[i];
                                        ascendingHand[j] = -1;
                                    }
                                }
                                else {
                                    ascendingHand[i] = hand[i];
                                    ascendingHand[j] = -1;
                                }
                            }
                            else if (i - lower < 9 - i)
                            {

                                if (hand[j] - hand[loIndex] > 60 - hand[i])
                                {

                                    if (checkIfPossible(j, lower, hand[j], lowerVal))
                                    {
                                        ascendingHand[i] = -1;
                                        break;
                                    }
                                    else {
                                        ascendingHand[i] = hand[i];
                                        ascendingHand[j] = -1;
                                    }
                                }
                                else {
                                    ascendingHand[i] = hand[i];
                                    ascendingHand[j] = -1;
                                }
                            }
                        }
                        else if (j - lower < 9 - j)
                        {

                            if (i - lower >= 9 - i)
                            {
                                if (60 - hand[j] > hand[i] - hand[loIndex])
                                {

                                    if (checkIfPossible(j, lower, hand[j], lowerVal))
                                    {
                                        ascendingHand[i] = -1;
                                        break;
                                    }
                                    else
                                    {
                                        ascendingHand[i] = hand[i];
                                        ascendingHand[j] = -1;
                                    }
                                }
                                else
                                {
                                    ascendingHand[i] = hand[i];
                                    ascendingHand[j] = -1;
                                }
                            }
                            else if (i - lower < 9 - i)
                            {

                                if (60 - hand[j] > 60 - hand[i])
                                {

                                    if (checkIfPossible(j, lower, hand[j], lowerVal))
                                    {
                                        ascendingHand[i] = -1;
                                        break;
                                    }
                                    else
                                    {
                                        ascendingHand[i] = hand[i];
                                        ascendingHand[j] = -1;
                                    }
                                }
                                else
                                {
                                    ascendingHand[i] = hand[i];
                                    ascendingHand[j] = -1;
                                }
                            }
                        }
                    }
                }

                if (ascendingHand[i] != -1) {
                    loIndex = i;
                    lower = i + 1;
                    lowerVal = ascendingHand[i] + 1;
                }
            }
        }

        if (!checkIfPossible(9, lower, hand[9], lowerVal)) {
            ascendingHand[9] = -1;
        }
        return ascendingHand;
    }

    private  boolean checkIfPossible(int hi, int lo, int higherVal, int lowerVal)
    {

        if (hi - lo > higherVal - lowerVal) {
            return false;
        }

        return true;
    }

    private boolean determineUse(int value, int[] ascHand) {
            int i = 0;
            int lo = 0;
            int lowerIndex = 0;
            int hi = 0;
            while (i < 10)
            {

                int numOfCards = 0;
                if (ascHand[i] != -1)
                {
                    hi = i;
                    numOfCards = hi - lowerIndex;
                    lowerIndex = i + 1;
                }
                else
                {
                    if (i == 9) {
                        hi = 9;
                        numOfCards = hi + 1 - lowerIndex;
                    }
                }

                if (numOfCards != 0)
                {
                    if (ascHand[lo] != -1 && ascHand[hi] != -1) {
                        if (withinRange(value, ascHand[hi], ascHand[lo])) {
                            return true;
                        }
                    }

                    else if ((ascHand[lo] == -1 && withinRange(value, ascHand[hi], 0)) ||
                            (ascHand[hi] == -1 && withinRange(value, 61, ascHand[lo]))) {
                        return true;
                    }
                }

                if (ascHand[i] != -1) lo = i;
                i++;
            }
            return false;
        }

         private  boolean withinRange(int drawCard, int hi, int lo) {
            if (drawCard < hi && drawCard > lo) {
                return true;
            }
            return false;
        }

        private int choosePosition(int card, int[] bestAscendingHand) {
            int i = 0;
            int lo = 0;
            int hi = 0;
            while (i < 10)
            {
                if (bestAscendingHand[i] != -1) {
                    hi = i;
                    if (lo == 0 && bestAscendingHand[lo] == -1)
                    {
                        if (withinRange(card, bestAscendingHand[hi], 0))
                        {

                            if (bestAscendingHand[hi] - card < card)
                            {
                                bestAscendingHand[hi - 1] = card;
                                return hi - 1;
                            }
                            else {
                                bestAscendingHand[0] = card;
                                return 0;
                            }
                        }
                    }
                    else
                    {
                        if (withinRange(card, bestAscendingHand[hi], bestAscendingHand[lo])) {

                            if (bestAscendingHand[hi] - card <
                                    card - bestAscendingHand[lo]) {
                                bestAscendingHand[hi - 1] = card;
                                return hi - 1;
                            }
                            else
                            {
                                bestAscendingHand[lo + 1] = card;
                                return lo + 1;
                            }
                        }
                    }
                }

                else if (i == 9 && bestAscendingHand[9] == -1)
                {
                    if (withinRange(card, 61, bestAscendingHand[lo]))
                    {

                        if (60 - card < card - bestAscendingHand[lo])
                        {
                            bestAscendingHand[9] = card;
                            return 9;
                        }
                        else {
                            bestAscendingHand[lo + 1] = card;
                            return lo + 1;
                        }
                    }
                }

                if (bestAscendingHand[i] != -1) lo = i;

                i++;
            }
            return -1;
        }

        private int chooseBestPossibleIndex(int card, int[] hand)
        {
            int champIndex = 0;
            int champDiff = hand[1] - card;
            if (champDiff < 0)
               champDiff = 61;
            int diff = card-hand[8];
            if (diff > 0 && diff < champDiff)
            {
                champIndex = 9;
                champDiff = diff;
            }
            for (int i=1; i<hand.length-1; i++)
            {
                if (hand[i-1]<card && card<hand[i+1])
                {
                    diff = Math.min(card-hand[i-1], hand[i+1]-card);
                    if (diff < champDiff)
                    {
                        champIndex = i;
                        champDiff = diff;
                    }
                }
            }
            return champIndex;
        }

}
