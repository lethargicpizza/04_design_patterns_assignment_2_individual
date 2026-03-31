package se.dsve.enchantments;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import se.dsve.character.BaseWeapon;
import se.dsve.character.WeaponComponent;
import se.dsve.decorator.FireEnchantment;
import se.dsve.decorator.PoisonEnchantment;
import se.dsve.shop.ShopUpgradeEnchantment;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class EnchantmentServiceTest {
    @Test
    @DisplayName("Vapnet ska få mer damage om man skaffar tillägg som Fire och Poision")
    void testStackingEnchantments() {
        WeaponComponent base = new BaseWeapon("Sword", 10);

        WeaponComponent fire = new FireEnchantment(base); // 5 extra damage
        WeaponComponent poison = new PoisonEnchantment(fire); // 10 extra damage

        // ursäkta att det kanske ser lite konstigt ut för att det är poision.getDamage() som testas

        assertEquals(25, poison.getDamage()); // 10 + 5 + 10  (Start + Fire + Poison)
        assertEquals("Sword + Fire + Poison", poison.getName());
    }

    @Test
    @DisplayName("Testar uppgradera sitt vapen")
    void testShopUpgrade() {
        WeaponComponent base = new BaseWeapon("Sword", 10);

        WeaponComponent upgraded = new ShopUpgradeEnchantment(base); // skadan ska öka med 10%

        assertEquals(11, upgraded.getDamage());
    }

    @Test
    @DisplayName("Här kan man både uppgradera vapnet och sen attackera")
    void testShopUpgradeThenFire() {
        WeaponComponent base = new BaseWeapon("Sword", 10);

        WeaponComponent upgraded = new ShopUpgradeEnchantment(base);  // skadan ska öka med 10%
        WeaponComponent fire = new FireEnchantment(upgraded); // .. sen ytterligare 5 damage

        assertEquals(16, fire.getDamage());
    }

}
