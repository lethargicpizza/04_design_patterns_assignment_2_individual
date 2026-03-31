package se.dsve.monster;

import java.util.Random;

public class Boss extends Monster {
    private final Random random = new Random();
    private static final double SPECIAL_ATTACK_CHANCE = 0.3;
    private static final double SPECIAL_ATTACK_MULTIPLIER = 1.5;
    private static final double MULTIPLY_REWARDS = 1.5;

    public Boss(String name, int hp, int damage, int goldReward, int xpReward) {
        super(name, hp, damage, goldReward, xpReward);
        if (getRandomValueFromZeroToOneHundred() > 50) {
            multiplyRewards();
        }
    }

    @Override
    public int attack() {
        int baseDamage = super.attack();

        if (random.nextDouble() < SPECIAL_ATTACK_CHANCE) {
            System.out.println("\uD83D\uDDE1\uFE0F\uD83D\uDCA5 " + getName() + " used a special attack move!");
            return (int) (baseDamage * SPECIAL_ATTACK_MULTIPLIER);
        }

        System.out.println("\uD83D\uDDE1\uFE0F " + getName() + " attacks normally!");
        return baseDamage;
    }

    private void multiplyRewards() {
        int xpReward = (int) (this.getXpReward() * MULTIPLY_REWARDS);
        int goldReward = (int) (this.getGoldReward() * MULTIPLY_REWARDS);
        this.setXpReward(xpReward);
        this.setGoldReward(goldReward);
    }

    private int getRandomValueFromZeroToOneHundred() {
        Random random = new Random();
        return random.nextInt(101);
    }
}
