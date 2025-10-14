import java.util.Arrays;
import java.util.List;

public class FirePokemon extends Pokemon {

    // Minimaal 2 extra private final variabelen
    private final List<String> attacks = Arrays.asList("inferno", "pyroball", "firelash", "flamethrower");
    private final String element = "🔥";

    public FirePokemon(String name, int level, int hp, String food, String sound) {
        super(name, "fire", level, hp, food, sound);
    }

    public List<String> getAttacks() {
        return attacks;
    }

    // Aanvalsmethodes
    public void inferno(Pokemon self, Pokemon enemy) {
        announceAttack(self, enemy, "inferno");
        int dmg = damageByType(getType(), enemy.getType());
        changeHp(enemy, -dmg);
        reportDamage(enemy, -dmg);
    }

    public void pyroBall(Pokemon self, Pokemon enemy) {
        announceAttack(self, enemy, "pyroBall");
        int dmg = (int)Math.round(damageByType(getType(), enemy.getType()) * 1.05);
        changeHp(enemy, -dmg);
        reportDamage(enemy, -dmg);
    }

    public void fireLash(Pokemon self, Pokemon enemy) {
        announceAttack(self, enemy, "fireLash");
        int dmg = damageByType(getType(), enemy.getType()) - 2;
        changeHp(enemy, -Math.max(5, dmg));
        reportDamage(enemy, -Math.max(5, dmg));
    }

    public void flameThrower(Pokemon self, Pokemon enemy) {
        announceAttack(self, enemy, "flameThrower");
        int dmg = damageByType(getType(), enemy.getType()) - 1;
        changeHp(enemy, -dmg);
        reportDamage(enemy, -dmg);
    }
}
