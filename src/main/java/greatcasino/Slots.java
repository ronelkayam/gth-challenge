package greatcasino;

public class Slots extends Game {

    public Slots() {
        super("Slots");
    }

    @Override
    protected void doGame(Player player, int bet) {
        System.out.println("Spinning the reels");
        if (bet % 2 == 0) {
            player.win(bet);
        }
    }
}
