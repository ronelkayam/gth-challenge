package greatcasino;

public abstract class Game {
    protected String name;

    public Game(String name) {
        this.name = name;
    }

    public void validate(Player player, int bet) {
        if (player.canBet(bet)) {
            System.out.println(name + " validation passed");
        } else {
            System.out.println(name + " validation failed");
        }
    }

    public void play(Player player, int bet) {
        if (!player.canBet(bet)) {
            System.out.println(name + " validation failed");
            return;
        }

        System.out.println(name + " validation passed");
        player.bet(bet);
        doGame(player, bet);
        System.out.println("Finished round " + name + " for player " + player.getUsername()
                + ", current balance: " + player.getBalance());
    }

    protected abstract void doGame(Player player, int bet);
}
