package greatcasino;

public class BlackJack extends Game {

    public BlackJack() {
        super("BlackJack");
    }

    @Override
    protected void doGame(Player player, int bet) {
        System.out.println("Shuffling deck");
        System.out.println("Drawing cards");
        if (bet % 2 == 0) {
            player.win(bet);
        }
    }
}
