import java.util.Arrays;
import java.util.List;
public class WaterPokemon extends Pokemon {

    private final List<String> attacks = Arrays.asList("surf", "hydropump", "hydrocanon", "raindance");
    private final String element = "🌊";

    public WaterPokemon(String name, int level, int hp, String food, String sound) {
        super(name, "water", level, hp, food, sound);
    }

    public List<String> getAttacks() {
        return attacks;
    }

    public void surf(Pokemon self, Pokemon enemy) {
        announceAttack(self, enemy, "surf");
        int dmg = damageByType(getType(), enemy.getType());
        changeHp(enemy, -dmg);
        reportDamage(enemy, -dmg);
    }

    public void hydroPump(Pokemon self, Pokemon enemy) {
        announceAttack(self, enemy, "hydroPump");
        int dmg = (int)Math.round(damageByType(getType(), enemy.getType()) * 1.10);
        changeHp(enemy, -dmg);
        reportDamage(enemy, -dmg);
    }

    public void hydroCanon(Pokemon self, Pokemon enemy) {
        announceAttack(self, enemy, "hydroCanon");
        int dmg = damageByType(getType(), enemy.getType()) + 2;
        changeHp(enemy, -dmg);
        reportDamage(enemy, -dmg);
    }

    public void rainDance(Pokemon self, Pokemon enemy) {
        announceAttack(self, enemy, "rainDance");
        String et = enemy.getType();
        if ("electric".equals(et)) {
            System.out.println("rainDance has no effect on " + enemy.getName());
            System.out.println(enemy.getName() + " has " + enemy.getHp() + " hp left");
            return;
        }
        if ("grass".equals(et)) {
            // hp boost aan grass-vijand
            changeHp(enemy, +12);
            System.out.println(enemy.getName() + " receives a soothing rain boost");
            reportDamage(enemy, +12);
            return;
        }
        // Standaard: kleine schade (lichte regen)
        int dmg = 8;
        changeHp(enemy, -dmg);
        reportDamage(enemy, -dmg);
    }
}
