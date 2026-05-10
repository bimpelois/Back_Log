package Bank;

import Bank.Exception.InvalidAmountException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AccountTest {
    Account account;

        @BeforeEach
        @Test
        void setUp(){
            account = new Account("Bimpe", 0, "1234", "1234567890");
        }
        @Test
        void testThatAccountCanDeposit(){
            account.deposit(1000);
            assertEquals(1000, account.getBalance("1234"));
        }
        @Test
        void testThatAccountCanWithdraw(){
            account.deposit(1000);
            account.withdraw(500, "1234");
            assertEquals(500, account.getBalance("1234"));
        }
        @Test
        void testThatAccountCanCheckBalance(){
            assertEquals(0, account.getBalance("1234"));
        }
        @Test
        void testThatIfDepositAmountIsLesserAndEqualsToZeroItThrowsAnException(){
            assertThrows(InvalidAmountException.class, ()-> account.deposit(-200));
        }

        }
