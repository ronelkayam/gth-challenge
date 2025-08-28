package greatcasino;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TheGreatCasinoTests {

    @Test
    public void testSuccessfulGameFlow() {
        TheGreatCasino casino = new TheGreatCasino();
        String[] actions = {
                "register,erezlevi,100",
                "deposit,erezlevi,10",
                "playSlots,erezlevi,5"
        };
        assertDoesNotThrow(() -> casino.runCasino(actions));
    }

    @Test
    public void testDuplicateRegistrationThrowsException() {
        TheGreatCasino casino = new TheGreatCasino();
        String[] actions = {
                "register,erezlevi,50",
                "register,erezlevi,80"
        };

        Exception ex = assertThrows(IllegalArgumentException.class, () -> casino.runCasino(actions));
        assertEquals("User already exists", ex.getMessage());
    }

    @Test
    public void testPlayGameWithInsufficientBalance() {
        TheGreatCasino casino = new TheGreatCasino();
        String[] actions = {
                "register,erezlevi,100",
                "withdraw,erezlevi,80",
                "playBlackJack,erezlevi,90",
                "playBlackJack,erezlevi,20"
        };
        assertDoesNotThrow(() -> casino.runCasino(actions));
    }

    @Test
    public void testPlayerWinsWhenEvenBet() {
        Player player = new Player("Shani", 100);
        Game game = new Slots();
        game.play(player, 20);
        assertEquals(100, player.getBalance());
    }

    @Test
    public void testPlayerLosesWhenOddBet() {
        Player player = new Player("Mohamad", 100);
        Game game = new Roulette();
        game.play(player, 15);
        assertEquals(85, player.getBalance());
    }

    @Test
    public void testDepositAndWithdraw() {
        Player player = new Player("Moshe", 50);
        player.deposit(30);
        assertEquals(80, player.getBalance());
        player.withdraw(20);
        assertEquals(60, player.getBalance());
    }

    @Test
    public void testWithdrawMoreThanBalanceThrows() {
        Player player = new Player("Noa", 30);
        assertThrows(IllegalArgumentException.class, () -> player.withdraw(100));
    }

    @Test
    public void testRegisterWithNegativeAmountThrows() {
        assertThrows(IllegalArgumentException.class, () -> new Player("Itzik", -10));
    }
}
