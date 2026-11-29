package pokemontcg.Modelo.cartas;

import pokemontcg.Modelo.combate.Jugador;

public interface Activable {

    void activarEfecto(Jugador jugador, Pokemon objetivo);
}
