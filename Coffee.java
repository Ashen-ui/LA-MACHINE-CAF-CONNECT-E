public class Coffee {
    public String coffee_name;
    public int coffee_price;
    public int coffee_water;
    public int coffee_grains;
    public int coffee_cups;
    public int coffee_usage;

    Stocks stocks = new Stocks();
    Credit credit = new Credit();
    
    /*  a determiner l'utilite
    public void espresso(String name, double espresso_price, double espresso_water, double espresso_grains, double espresso_cups)
    {
        name = "espresso";
        espresso_price = 1.50;
        espresso_water = 10;
        espresso_grains = 10;
        espresso_cups = 1;
    }*/

    /*  a determiner l'utilite
    public void Big_Black(String name, double BB_price, double BB_water, double BB_grains, double BB_cups)
    {
        name = "Big Black";
        BB_price = 2.00;
        BB_water = 20;
        BB_grains = 10;
        BB_cups = 1;
    }*/ 

    public void make_coffee(int water, int grains, int cups, int usage)
    {
        stocks.water -= water;
        stocks.grains -= grains;
        stocks.cups -= cups;
        stocks.usage += usage;
    }



    public int GetPrice()
    {
        return this.coffee_price;
    }

    public int GetWater()
    {
        return this.coffee_water;
    }

    public void SetPrice(int price)
    {
        this.coffee_price = price;
    }

    public void SetWater(int water)
    {
        this.coffee_water = water;
    }

    public int Getgrains()
    {
        return this.coffee_grains;
    }

    public void SetGrains(int grains)
    {
        this.coffee_grains = grains;
    }

    public int GetCups()
    {
        return this.coffee_cups;
    }

    public void SetCups(int cups)
    {
        this.coffee_cups = cups;
    }

    public int GetUsage()
    {
        return this.coffee_usage;
    }

    public void SetUsage(int usage)
    {
        this.coffee_usage = usage;
    }
}
