import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class PokemonTrainer {
    private String name;
    private List<Pokemon> pokemons;

    public PokemonTrainer(String name, List<Pokemon> pokemons) {
        this.name = Objects.requireNonNull(name);
        this.pokemons = new ArrayList<>(Objects.requireNonNull(pokemons));
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = Objects.requireNonNull(name); }

    public List<Pokemon> getPokemons() { return pokemons; }
    public void setPokemons(List<Pokemon> pokemons) {
        this.pokemons = new ArrayList<>(Objects.requireNonNull(pokemons));
    }
}
