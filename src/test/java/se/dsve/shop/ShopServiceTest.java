package se.dsve.shop;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import se.dsve.character.BaseWeapon;
import se.dsve.character.Player;
import se.dsve.decorator.FireEnchantment;

import static org.junit.jupiter.api.Assertions.*;

public class ShopServiceTest {
    @Test
    void testWeaponUpgrade() {
        Player p = new Player("Per", 100, new BaseWeapon("Sopkvast", 10));
        p.setGoldAmount(75);

        ShopService shopService = new ShopService();
        ShopCommand cmd = new UpgradeWeaponCommand();

        shopService.executeCommand(p, cmd);

        assertEquals(0, p.getGoldAmount());
        assertTrue(p.getWeapon() instanceof ShopUpgradeEnchantment);
    }

    @Test
    void testRestoreHealth() {
        Player p = new Player("Per", 100, new BaseWeapon("Sopkvast", 10));
        p.setGoldAmount(100);

        ShopService shopService = new ShopService();
        ShopCommand cmd = new RestoreHealthCommand();

        shopService.executeCommand(p, cmd);

        assertEquals(0, p.getGoldAmount());
    }

    @Test
    @DisplayName("Testar köpa mer FireEnchantment")
    void testBuyFireEnchantmentCommand() {
        Player p = new Player("Per", 100, new BaseWeapon("Sopkvast", 10));

        p.setGoldAmount(100);   // Per får 100 guld

        ShopService shopService = new ShopService();
        ShopCommand cmd = new BuyFireEnchantmentCommand();

        shopService.executeCommand(p, cmd);

        assertEquals(80, p.getGoldAmount()); // Per har köpt FireEnchantment som kostar 20 guld
        assertTrue(p.getWeapon() instanceof FireEnchantment);
    }

    @Test
    @DisplayName("Testar uppgradera vapnet")
    void testUpgradeWeaponCommand() {
        Player p = new Player("Per", 100, new BaseWeapon("Sopkvast", 10));
        p.addGold(100);

        ShopService shopService = new ShopService();
        ShopCommand cmd = new UpgradeWeaponCommand();

        shopService.executeCommand(p, cmd);

        assertEquals(25, p.getGoldAmount()); // Det kostar 75 guld att uppgradera ett vapen
        assertTrue(p.getWeapon() instanceof ShopUpgradeEnchantment);

        assertEquals(11, p.getWeapon().getDamage()); // en vapenuppgradering innebär 10% ökning
    }

    @Test
    @DisplayName("När spelaren inte har råd att uppgradera vapnet")
    void testUpgradeWeaponFailsWhenNotEnoughGold() {
        Player p = new Player("Per", 100, new BaseWeapon("Sopkvast", 10));
        p.setGoldAmount(10);

        ShopService shopService = new ShopService();
        ShopCommand cmd = new UpgradeWeaponCommand();  // uppgradera vapen kräver mer än 10 guld

        shopService.executeCommand(p, cmd);

        assertEquals(10, p.getGoldAmount()); // inget draget, eftersom det saknas guld
        assertFalse(p.getWeapon() instanceof ShopUpgradeEnchantment);
    }
}
