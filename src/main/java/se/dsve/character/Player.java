package se.dsve.character;

import se.dsve.combat.Combatant;
import se.dsve.game.AchievementReachedEvent;
import se.dsve.game.EventManager;

import java.util.ArrayList;
import java.util.List;

public class Player implements Combatant {
    private String name;
    private int level = 1;
    private int xp = 0;
    private int currentHp;
    private int totalHp;
    private int goldAmount = 0;
    private WeaponComponent weapon;
    private final double SPECIAL_ATTACK_MULTIPLER = 1.25;

    private int monstersDefeated = 0;

    // PN - ny funktion, spelaren har alltid specialttack  (alltid 25% mer än vanlig attack)
    private boolean alwaysSpecialAttack = false;

    // PN - Achievements, ny funktion som loggar uppnådda mål
    private List<String> achievements = new ArrayList<>();

    public Player(String name, int startHP, WeaponComponent weapon) {
        this.name = name;
        this.currentHp = startHP;
        this.totalHp = startHP;
        this.weapon = weapon;
    }

    /**
     * Lägger till nya Achievements
     * @param achievement Achievements registreras som en sträng
     */
    public void unlockAchievement(String achievement) {
        if (!achievements.contains(achievement)) {
            achievements.add(achievement);
            EventManager.getInstance().notify(new AchievementReachedEvent(this, achievement));
        }
    }

    public List<String> getAchievements() {
        return achievements;
    }

    /**
     * För statistik på antalet dödade monster för att lägga till nya Achievements
     */
    public void addMonsterKill() {
        String achievement = "";
        monstersDefeated++;

        if (monstersDefeated == 1) {
            achievement = "First Blood!";
        } else if (monstersDefeated == 5) {
            achievement = "Butcher!";
        } else if (monstersDefeated == 25) {
            achievement = "Demon of Death!!";
        }

        if (!achievement.isEmpty()) {
            unlockAchievement(achievement);
        }
    }

    public int getMonstersDefeated() {
        return monstersDefeated;
    }

    /**
     * Ny attack-metod, räknar nu även fram attack baserat på ifall spelaren har Special Attack
     * @return damage skada
     */
    @Override
    public int attack() {
        int baseDamage = weapon.getDamage();

        if (alwaysSpecialAttack) {
            return (int) Math.round(baseDamage * SPECIAL_ATTACK_MULTIPLER);
        }

        return baseDamage;
    }

    @Override
    public void takeDamage(int damage) {
        this.currentHp -= damage;
        if (this.currentHp <= 0) {
            this.currentHp = 0;
        }
    }

    @Override
    public int getHp() {
        return currentHp;
    }

    public void unlockSpecialAttack() {
        alwaysSpecialAttack = true;
    }

    public void increaseXP(int xp) {
        this.xp += xp;
    }

    public void restoreHp() {
        this.currentHp = this.totalHp;
    }

/**
 *  Ny metod för att få guld. Nu registreras även en Achievement
    @param gold Nytt guld
 */
    public void addGold(int gold) {
        goldAmount += gold;

        String achievement = "";

        if (goldAmount >= 100) {
            achievement = "Wealthy Adventurer!";
        } else if (goldAmount >= 500) {
            achievement = "Gold Hoarder!";
        } else if (goldAmount >= 1000) {
            achievement = "Dragon's Treasury!";
        }

        if (!achievement.isEmpty()) {
            unlockAchievement(achievement);
        }
    }

    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public int getXp() {
        return xp;
    }

    public void setXp(int xp) {
        this.xp = xp;
    }

    public int getTotalHp() {
        return totalHp;
    }

    public int getCurrentHp() {
        return currentHp;
    }

    public void setCurrentHp(int currentHp) {
        this.currentHp = currentHp;
    }

    public WeaponComponent getWeapon() {
        return weapon;
    }

    public void setWeapon(WeaponComponent weapon) {
        this.weapon = weapon;
    }

    public int getGoldAmount() {
        return goldAmount;
    }

    public void setGoldAmount(int goldAmount) {
        this.goldAmount = goldAmount;
    }

    public void setTotalHp(int totalHp) {
        this.totalHp = totalHp;
    }

    public boolean canAfford(int cost) { return goldAmount >= cost;}

    public void withDrawGold(int amount) { this.goldAmount -= amount;}

    public boolean isDead() { return currentHp <= 0;  }

    /**
    * Tar reda på om Special Attack är aktiverat för spelaren
     * @return Om Special Attack är aktiverat eller ej
     */
    public boolean hasAlwaysSpecialAttack() {
        return alwaysSpecialAttack;
    }
}
