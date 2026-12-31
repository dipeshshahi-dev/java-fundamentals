package operators.comparison;

public class FootballMatch {
    public static void main (String[] args) {

            //Real Madrid statistic
            int realGoals = 2;
            int realPossession = 50;
            int realTotalShots = 10;
            int realFouls = 8;

            //Barcelona statistics
            int barcaGoals = 3;
            int barcaPossession = 50;
            int barcaTotalShots = 15;
            int barcaFouls = 11;

            //storing result in variables
            boolean realMadridWins = realGoals > barcaGoals;
            boolean barcelonaLoses = barcaGoals < realGoals;
            boolean equalTotalShots = realTotalShots == barcaTotalShots;
            boolean differentPossession = realPossession != barcaPossession;
            boolean hasAtLeast50PercentPossession = realPossession >= 50;
            boolean hasAtMost10Fouls = barcaFouls <= 10;


            System.out.println("Real Madrid scored more goals than Barcelona: " + realMadridWins);
            System.out.println("Barcelona scored fewer goals than Real Madrid: " + barcelonaLoses);
            System.out.println("Both teams had equal total shots: " + equalTotalShots);
            System.out.println("Both teams had different possession percentages: " + differentPossession);
            System.out.println("Real Madrid's possession was at least 50%: " + hasAtLeast50PercentPossession);
            System.out.println("Barcelona committed no more than 10 fouls: " + hasAtMost10Fouls);
        }
    }
