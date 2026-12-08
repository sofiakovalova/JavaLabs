public class Bank {

    public boolean transfer(Account from, Account to, int amount) {
        if (from == to || amount <= 0) {
            return false;
        }

        Account first = from.getId() < to.getId() ? from : to;
        Account second = from.getId() < to.getId() ? to : from;

        synchronized (first) {
            synchronized (second) {
                if (from.getBalance() < amount) {
                    return false;
                }
                from.withdraw(amount);
                to.deposit(amount);
                return true;
            }
        }
    }

    public long getTotalBalance(Account[] accounts) {
        long total = 0;
        for (Account account : accounts) {
            synchronized (account) {
                total += account.getBalance();
            }
        }
        return total;
    }
}
