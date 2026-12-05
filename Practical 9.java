
class ShareMarket {
    int shares = 100;

    synchronized void buyShares(String name, int quantity) {
        if (quantity <= shares) {
            System.out.println(name + " is buying " + quantity + " shares");

            shares = shares - quantity;

            System.out.println("Remaining shares: " + shares);
        } else {
            System.out.println(name + " cannot buy shares.");
            System.out.println("Insufficient shares available.");
        }
    }
}

class Buyer extends Thread {
    ShareMarket market;
    int quantity;

    Buyer(ShareMarket market, String name, int quantity) {
        super(name);
        this.market = market;
        this.quantity = quantity;
    }

    public void run() {
        market.buyShares(getName(), quantity);
    }
}

class ShareApplication {
    public static void main(String[] args) {

        ShareMarket market = new ShareMarket();

        Buyer b1 = new Buyer(market, "Buyer 1", 40);
        Buyer b2 = new Buyer(market, "Buyer 2", 30);
        Buyer b3 = new Buyer(market, "Buyer 3", 50);

        b1.start();
        b2.start();
        b3.start();
    }
}
