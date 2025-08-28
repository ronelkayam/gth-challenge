package greatcasino;

public class Roulette extends Game {

    public Roulette() {
        super("Roulette");
    }

    @Override
    protected void doGame(Player player, int bet) {
        System.out.println("Spinning wheel");
        if (bet % 2 == 0) {
            player.win(bet);
        }
    }
}
