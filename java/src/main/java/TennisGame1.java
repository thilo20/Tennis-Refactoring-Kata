
public class TennisGame1 implements TennisGame {

    private int score1 = 0;
    private int score2 = 0;
    private final String player1Name;

    public TennisGame1(String player1Name, String player2Name) {
        this.player1Name = player1Name;
    }

    public void wonPoint(String playerName) {
        if (player1Name.equals(playerName))
            score1 += 1;
        else // implied: not player1, so must be player2
            score2 += 1;
    }

    public String getScore() {
        if (score1 == score2)
        {
            return getTiedScore();
        }
        else if (score1 >= 4 || score2 >= 4)
        {
            return getEndGameScore();
        }
        else
        {
            return getRegularScore();
        }
    }

    private String getTiedScore() {
        switch (score1)
        {
            case 0:
                return "Love-All";
            case 1:
                return "Fifteen-All";
            case 2:
                return "Thirty-All";
            default:
                return "Deuce";
        }
    }

    private String getEndGameScore() {
        int minusResult = score1 - score2;
        if (minusResult == 1)
            return "Advantage player1";
        else if (minusResult == -1)
            return "Advantage player2";
        else if (minusResult >= 2)
            return "Win for player1";
        else
            return "Win for player2";
    }

    private String getRegularScore() {
        StringBuilder score = new StringBuilder();
        int tempScore = 0;
        for (int i = 1; i < 3; i++)
        {
            if (i == 1)
                tempScore = score1;
            else
            {
                score.append("-");
                tempScore = score2;
            }
            switch (tempScore)
            {
                case 0:
                    score.append("Love");
                    break;
                case 1:
                    score.append("Fifteen");
                    break;
                case 2:
                    score.append("Thirty");
                    break;
                case 3:
                    score.append("Forty");
                    break;
                default:
                    break;
            }
        }
        return score.toString();
    }
}
