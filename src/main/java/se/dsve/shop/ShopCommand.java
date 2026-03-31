package se.dsve.shop;

import se.dsve.character.Player;

public interface ShopCommand {
    void execute(Player p);
    boolean canExecute(Player p);
    int getCost();
    String getDescription();
}
