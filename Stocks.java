public class Stocks {
    double water = 100;
    int    grains = 50;
    int    cups = 10;
    int    usage = 0;

    Coffee coffee = new Coffee();
    Credit credit = new Credit();

    public void inssuficient_stocks()
    {
        if (water < 10 && grains < 10 && cups < 1)
        {
            System.out.println("Insufficient Ressources");
        }
    }
}
