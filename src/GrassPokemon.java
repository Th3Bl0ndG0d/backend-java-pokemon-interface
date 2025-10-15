import java.util.Arrays;
import java.util.List;

public class GrassPokemon extends Pokemon {

    private final List<String> attacks = Arrays.asList("leafstorm", "leechseed", "leaveblade", "solarbeam");
    private final String element = "🌿";

    public GrassPokemon(String name, int level, int hp, String food, String sound) {
        super(name, "grass", level, hp, food, sound);
    }

    public List<String> getAttacks() {
        return attacks;
    }

    public void leafStorm(Pokemon self, Pokemon enemy) {
        announceAttack(self, enemy, "leafStorm");
        int dmg = (int)Math.round(damageByType(getType(), enemy.getType()) * 1.05);
        changeHp(enemy, -dmg);
        reportDamage(enemy, -dmg);
    }

    public void leechSeed(Pokemon self, Pokemon enemy) {
        announceAttack(self, enemy, "leechSeed");
        int steal = 14; // vaste, duidelijke drain
        // trek af bij vijand
        changeHp(enemy, -steal);
        System.out.println(enemy.getName() + " loses " + steal + " hp");
        // geef terug aan aanvaller
        changeHp(self, +steal);
        System.out.println(self.getName() + " gains " + steal + " hp");
        System.out.println(enemy.getName() + " has " + enemy.getHp() + " hp left");
    }

    // Let op: in de engine heet deze methode "leaveBlade" (met 'e')
    public void leaveBlade(Pokemon self, Pokemon enemy) {
        announceAttack(self, enemy, "leaveBlade");
        int dmg = damageByType(getType(), enemy.getType()) + 1;
        changeHp(enemy, -dmg);
        reportDamage(enemy, -dmg);
    }

    public void solarBeam(Pokemon self, Pokemon enemy) {
        announceAttack(self, enemy, "solarBeam");
        int dmg = damageByType(getType(), enemy.getType());
        changeHp(enemy, -dmg);
        reportDamage(enemy, -dmg);
    }
}
