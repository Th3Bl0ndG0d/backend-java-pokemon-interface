import java.util.Objects;

public abstract class Pokemon {

    // 5 private final variabelen
    private final String name;
    private final String type;   // "fire", "water", "grass", "electric"
    private final int level;
    private final String food;
    private final String sound;

    // 1 private variabele (mutable)
    private int hp;

    public Pokemon(String name, String type, int level, int hp, String food, String sound) {
        this.name = Objects.requireNonNull(name);
        this.type = Objects.requireNonNull(type).toLowerCase();
        this.level = level;
        this.hp = hp;
        this.food = Objects.requireNonNull(food);
        this.sound = Objects.requireNonNull(sound);
    }

    // 6 getters
    public String getName()  { return name; }
    public String getType()  { return type; }
    public int getLevel()    { return level; }
    public int getHp()       { return hp; }
    public String getFood()  { return food; }
    public String getSound() { return sound; }

    // 1 setter (hp)
    public void setHp(int hp) {
        this.hp = Math.max(0, hp);
    }

    /**
     * Helper voor veilige HP-wijzigingen met begrenzing op [0, +inf).
     */
    protected void changeHp(Pokemon target, int delta) {
        target.setHp(target.getHp() + delta);
    }

    /**
     * Elke subklasse levert zijn eigen lijst van aanvallen.
     */
    public abstract java.util.List<String> getAttacks();

    /* ----------------- Schade-logica (type-effectiviteit) -----------------
       De volgorde en relatieve sterkte is ontleend aan de opdrachttekst:
       Fire   > Grass > Water > Electric > Fire (meest -> minst)
       Grass  > Electric > Fire > Water > Grass
       Electric > Water > Grass > Fire > Electric
       Water  > Fire > Electric > Grass > Water

       We gebruiken de volgende basistabel met discrete waarden:
       meest = 30, daarna = 22, dan = 15, minst = 8
       Deze getallen zijn arbitrair maar consistent en duidelijk zichtbaar in het spel.
    ---------------------------------------------------------------------- */
    // Optioneel: maak deze constants class-wide (static final) als je ze vaker gebruikt.
    private static final int MOST = 30, NEXT = 22, THEN = 15, LEAST = 8;

    // Kleine helper die op basis van de rangorde de juiste waarde kiest
    private int byOrder(String enemyType, String most, String next, String then, String least) {
        enemyType = enemyType.toLowerCase();
        if (enemyType.equals(most))  return MOST;
        if (enemyType.equals(next))  return NEXT;
        if (enemyType.equals(then))  return THEN;
        return LEAST; // valt terug op 'least'
    }

    protected int damageByType(String attackerType, String enemyType) {
        attackerType = attackerType.toLowerCase();
        return switch (attackerType) {
            case "fire"     -> byOrder(enemyType, "grass",   "water",    "electric", "fire");
            case "grass"    -> byOrder(enemyType, "electric","fire",     "water",   "grass");
            case "electric" -> byOrder(enemyType, "water",   "grass",    "fire",    "electric");
            case "water"    -> byOrder(enemyType, "fire",    "electric", "grass",   "water");
            default         -> LEAST; // onbekend type? Veiligste fallback
        };
    }


    /**
     * Algemene printfase voor een aanval.
     */
    protected void announceAttack(Pokemon attacker, Pokemon enemy, String attackName) {
        System.out.println(attacker.getName() + " attacks " + enemy.getName() + " with " + attackName);
    }

    /**
     * Algemene printfase voor schade en resterende HP.
     */
    protected void reportDamage(Pokemon enemy, int delta) {
        if (delta < 0) {
            System.out.println(enemy.getName() + " loses " + (-delta) + " hp");
        } else if (delta > 0) {
            System.out.println(enemy.getName() + " gains " + delta + " hp");
        }
        System.out.println(enemy.getName() + " has " + enemy.getHp() + " hp left");
    }
}
