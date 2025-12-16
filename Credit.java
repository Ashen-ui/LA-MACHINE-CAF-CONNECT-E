public class Credit {
    public double credit_amount;
    public int credit_cash_amount;

    public double GetAmount()
    {
        return this.credit_amount;
    }

    public int GetCashAmount()
    {
        return this.credit_cash_amount;
    }

    public void SetAmount(double amount)
    {
        this.credit_amount = amount;
    }

    public void SetCashAmount(int cash_amount)
    {
        this.credit_cash_amount = cash_amount;
    }
}
