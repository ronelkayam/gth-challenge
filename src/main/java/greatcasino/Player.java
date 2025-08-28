package greatcasino;

public class Player {
    private final String username;
    private int balance;

    public Player(String username, int balance) {
        if (balance < 0) throw new IllegalArgumentException("Initial balance cannot be negative");
        this.username = username;
        this.balance = balance;
    }

    public String getUsername() {
        return username;
    }

    public int getBalance() {
        return balance;
    }

    public void deposit(int amount) {
        if (amount < 0) throw new IllegalArgumentException("Deposit cannot be negative");
        this.balance += amount;
    }

    public void withdraw(int amount) {
        if (amount > balance) throw new IllegalArgumentException("Not enough balance to withdraw");
        this.balance -= amount;
    }

    public boolean canBet(int amount) {
        return balance >= amount;
    }

    public void bet(int amount) {
        if (!canBet(amount)) throw new IllegalArgumentException("Not enough balance for bet");
        this.balance -= amount;
    }

    public void win(int amount) {
        this.balance += amount;
    }
}
