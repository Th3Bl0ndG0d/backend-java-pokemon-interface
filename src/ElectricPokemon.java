import java.util.Arrays;
import java.util.List;

public class ElectricPokemon extends Pokemon {

    private final List<String> attacks = Arrays.asList("thunder", "thunderpunch", "electroball", "volttackle");
    private final String element = "⚡";

    public ElectricPokemon(String name, int level, int hp, String food, String sound) {
        super(name, "electric", level, hp, food, sound);
    }

    public List<String> getAttacks() {
        return attacks;
    }

    public void thunder(Pokemon self, Pokemon enemy) {
        announceAttack(self, enemy, "thunder");
        // Speciale regel: boost voor electric vijanden
        if ("electric".equals(enemy.getType())) {
            changeHp(enemy, +10);
            System.out.println(enemy.getName() + " is invigorated by thunder");
            reportDamage(enemy, +10);
            return;
        }
        int dmg = damageByType(getType(), enemy.getType());
        changeHp(enemy, -dmg);
        reportDamage(enemy, -dmg);
    }

    public void thunderPunch(Pokemon self, Pokemon enemy) {
        announceAttack(self, enemy, "thunderPunch");
        int dmg = damageByType(getType(), enemy.getType()) - 1;
        changeHp(enemy, -Math.max(6, dmg));
        reportDamage(enemy, -Math.max(6, dmg));
    }

    public void electroBall(Pokemon self, Pokemon enemy) {
        announceAttack(self, enemy, "electroBall");
        int dmg = (int)Math.round(damageByType(getType(), enemy.getType()) * 1.08);
        changeHp(enemy, -dmg);
        reportDamage(enemy, -dmg);
    }

    public void voltTackle(Pokemon self, Pokemon enemy) {
        announceAttack(self, enemy, "voltTackle");
        int dmg = damageByType(getType(), enemy.getType()) + 3;
        changeHp(enemy, -dmg);
        reportDamage(enemy, -dmg);
    }
}
