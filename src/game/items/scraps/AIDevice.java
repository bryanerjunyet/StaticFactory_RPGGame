package game.items.scraps;


import edu.monash.fit2099.engine.items.Item;


public class AIDevice extends Item implements Purchasable {

    private final int price;
    public AIDevice() {
        super("Astley, an AI device", 'z', true);
        this.price = 50;
    }

    @Override
    public int getPrice() {
        return price;
    }

    @Override
    public boolean paymentProcess() {
        return true;
    }

}
