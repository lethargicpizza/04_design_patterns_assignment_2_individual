package se.dsve.game;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import se.dsve.character.BaseWeapon;
import se.dsve.character.Player;
import se.dsve.combat.CombatResult;
import se.dsve.combat.CombatService;
import se.dsve.factory.MonsterFactory;
import se.dsve.level.LevelService;
import se.dsve.menu.AdventureMenu;
import se.dsve.monster.Boss;
import se.dsve.monster.Monster;

import java.util.Random;

public class GameEngine {
    private static final Logger logger = LoggerFactory.getLogger(GameEngine.class);
    private int startHP = 100;
    private int levelXp = 50;
    private int weaponDamage = 10;
    private boolean isGameStarted = false;
    private final CombatService combatService = new CombatService();
    private final MonsterFactory monsterFactory = new MonsterFactory();
    private static final double MONSTER_ENCOUNTER_CHANCE = 0.9;
    private static final double BOSS_ENCOUNTER_CHANCE = 0.1;
    private static final int MIN_TREASURE_GOLD = 20;
    private static final int MAX_TREASURE_GOLD = 100;
    private final LevelService levelService = new LevelService();
    private final AdventureMenu adventureMenu = new AdventureMenu();
    private final Random random = new Random();

    public GameEngine() {
        EventManager.getInstance().addListener(new ConsoleEventListener());   // PN: Händelsehanterare för utskrifter
    }

    public void setDifficulty(Difficulty difficulty) {
        if (isGameStarted) {
            System.out.println("❌ Cannot change difficulty while game is running!");
        } else {
            this.startHP = difficulty.getStartHp();
            this.levelXp = difficulty.getLevelXp();
            this.weaponDamage = difficulty.getWeaponDamage();
        }
    }

    public void startGame() {
        isGameStarted = true;
        logger.info("Game started!");
    }

    public void endGame() {
        isGameStarted = false;
    }

    public void gameLoop(Player player) {
        startGame();
        while (isGameStarted) {
            int choice = adventureMenu.show();
            switch (choice) {
                case 1 -> visitLocation(player, Location.FORREST);
                case 2 -> visitLocation(player, Location.CAVE);
                case 3 -> visitLocation(player, Location.CASTLE);
                case 4 -> visitLocation(player, Location.HELL);
                case 0 -> {
                    endGame();
                    System.out.println("Exiting menu");
                }
                default -> System.out.println("❌ Wrong input!");
            }

            checkWinLoseConditions(player);
        }
    }

    /**
     * Har spelaren vunnit eller förlorat?
     * @param player Berörd spelare
     */
    private void checkWinLoseConditions(Player player) {
        if (player.getLevel() >= 10) {
            endGame();
            EventManager.getInstance().notify(new PlayerWonGameEvent(player));
        }
        if (player.getCurrentHp() <=0) {
            endGame();
            EventManager.getInstance().notify(new PlayerLostEvent(player));
        }
    }

    public void visitLocation(Player player, Location location) {
        System.out.println(location.getDescription());
        startAdventure(player);
    }

    public int getStartHP() {
        return startHP;
    }

    public int getLevelXp() {
        return levelXp;
    }

    public int getWeaponDamage() {
        return weaponDamage;
    }

    public void increaseLevelXp() {
        this.levelXp = this.levelXp + 10;
    }

    private void startAdventure(Player player) {
        if (meetMonster()) {
            fight(player);
        } else {
            findTreasureWithoutMonster(player);
        }
    }

    private boolean meetMonster() {
        /* 90% chance of meeting a monster */
        return random.nextDouble() < MONSTER_ENCOUNTER_CHANCE;
    }

    private boolean meetBoss() {
        /* 10% chance of meeting a Boss */
        return random.nextDouble() < BOSS_ENCOUNTER_CHANCE;
    }

    private void fight(Player player) {
        Monster enemy = meetBoss() ? createBoss() : createMonster();
        logger.info((enemy instanceof Boss ? "\uD83D\uDC7D A Boss" : "\uD83D\uDC79 A Monster") + " appears!");

        CombatResult result = combatService.fight(player, enemy);

        if (result == CombatResult.PLAYER_WIN) {
            victoryEarnings(player, enemy.getXpReward(), enemy.getGoldReward());
            player.addMonsterKill();
        } else {
            EventManager.getInstance().notify(new PlayerDiedEvent(player));
        }
    }

    private void victoryEarnings(Player player, int xpReward, int goldReward) {
        EventManager.getInstance().notify(new PlayerWonFightEvent(player));
        player.increaseXP(xpReward);
        levelService.levelUp(player, this);
        player.addGold(goldReward);
        EventManager.getInstance().notify(new VictoryEarningsEvent(player, goldReward));
    }

    private void findTreasureWithoutMonster(Player player) {
        int goldAmount = getRandomValurFromTwentyToOneHundred();
        EventManager.getInstance().notify(new TreasureFoundEvent(player, goldAmount));
        player.addGold(goldAmount);
    }

    private int getRandomValurFromTwentyToOneHundred() {
        return random.nextInt(MAX_TREASURE_GOLD - MIN_TREASURE_GOLD + 1) + MIN_TREASURE_GOLD;
    }

    private Monster createMonster() {
        return monsterFactory.createMonster();
    }

    private Boss createBoss() {
        return monsterFactory.createBoss();
    }

    /**
     * Nollställer spelarens data (Låg tidigare i menu)
     * @param player Berörd spelare
     */
    public void resetPlayerStats(Player player) {
        player.setLevel(1);
        player.setXp(0);
        player.setTotalHp(getStartHP());
        player.setCurrentHp(getStartHP());
        player.setGoldAmount(0);
        String weaponName = player.getWeapon().getName();
        player.setWeapon(new BaseWeapon(weaponName, getWeaponDamage()));
    }

    /**
     * Uppdaterar spelaren när difficulty ändras i spelet
     * @param player Berörd spelare
     */
    public void applyDifficultyToPlayer(Player player) {
        player.setTotalHp(startHP);
        player.setCurrentHp(startHP);

        String weaponName = player.getWeapon().getName();
        player.setWeapon(new BaseWeapon(weaponName, weaponDamage));
    }
}
