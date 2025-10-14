import java.util.List;
import java.util.Objects;

public class PokemonGymOwner extends PokemonTrainer {

    private String town;

    public PokemonGymOwner(String name, String town, List<Pokemon> pokemons) {
        super(name, pokemons);         // super-aanroep zoals gevraagd
        this.town = Objects.requireNonNull(town);
    }

    public String getTown() { return town; }
    public void setTown(String town) { this.town = Objects.requireNonNull(town); }
}
