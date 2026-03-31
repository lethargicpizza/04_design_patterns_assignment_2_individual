package se.dsve.combat;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import se.dsve.character.Player;

public class CombatService {
    private static final Logger logger = LoggerFactory.getLogger(CombatService.class);
    private static final int ROUND_DELAY_MS = 1000;

    // PN - ny funktion, spelaren har alltid specialttack  (alltid 25% mer än vanlig attack)
    private final double SPECIAL_ATTACK = 1.25;


    public CombatResult fight(Combatant player, Combatant monster) {
        displayStatus(player, monster);

        int round = 1;

        while (anyoneIsAlive(player, monster)) {
            System.out.println("Round: " + round++);
            executeCombatRound(player, monster);
            displayStatus(player, monster);
            pause();
        }

        return player.getHp() > 0 ? CombatResult.PLAYER_WIN : CombatResult.PLAYER_LOSS;
    }

    private void executeCombatRound(Combatant player, Combatant monster) {
         monster.takeDamage(player.attack());
         if (monster.getHp() > 0) {
             int monsterDamage = calculateDamage(monster);
             player.takeDamage(monsterDamage);
         }
    }

    private void displayStatus(Combatant player, Combatant monster) {
         System.out.println("⚔\uFE0F Monster: " + monster.getName() + " HP: " + monster.getHp() +
                " vs " + player.getName() + " HP " + player.getHp());
    }

    private void pause() {
        try {
            Thread.sleep(ROUND_DELAY_MS);
        } catch (InterruptedException e) {
            logger.error("Combat round interrupted!", e);
            Thread.currentThread().interrupt();
        }
    }

    private boolean anyoneIsAlive(Combatant player, Combatant monster) {
        return player.getHp() > 0 && monster.getHp() > 0;
    }

    /**
     * Metod för att kalkylera skada
     * @param attacker Den som attackerar
     * @return skada
     */
    public int calculateDamage(Combatant attacker) {
        int baseDamage = attacker.attack();

        if (attacker instanceof Player player && player.hasAlwaysSpecialAttack()) {
            return (int) Math.round(baseDamage * SPECIAL_ATTACK);
        }

        return baseDamage;
    }
}
