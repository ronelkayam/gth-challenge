package greatcasino;

import java.util.HashMap;
import java.util.Map;

public class TheGreatCasino {
    private final Map<String, Player> players = new HashMap<>();

    public void runCasino(String[] actions) {
        for (String action : actions) {
            String[] parts = action.split(",");
            String command = parts[0];
            String username = parts[1];
            int amount = Integer.parseInt(parts[2]);

            switch (command) {
                case "register":
                    if (players.containsKey(username)) {
                        throw new IllegalArgumentException("User already exists");
                    }
                    players.put(username, new Player(username, amount));
                    break;
                case "deposit":
                    getPlayer(username).deposit(amount);
                    break;
                case "withdraw":
                    getPlayer(username).withdraw(amount);
                    break;
                case "playBlackJack":
                    new BlackJack().play(getPlayer(username), amount);
                    break;
                case "playSlots":
                    new Slots().play(getPlayer(username), amount);
                    break;
                case "playRoulette":
                    new Roulette().play(getPlayer(username), amount);
                    break;
                default:
                    throw new IllegalArgumentException("Unknown command: " + command);
            }
        }
    }

    private Player getPlayer(String username) {
        Player player = players.get(username);
        if (player == null) throw new IllegalArgumentException("Player not found: " + username);
        return player;
    }

    public static void main(String[] args) {
        TheGreatCasino casino = new TheGreatCasino();
        String[] actions = {
                "register,erezlevi,100",
                "deposit,erezlevi,10",
                "playSlots,erezlevi,5"
        };
        casino.runCasino(actions);
    }
}
