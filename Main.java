import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        int position = 100;
        int cartaPos = 0;
        int cartaY = 10;
        ArrayList<Carta> deck = new ArrayList<>();
        Carta testClub = new Carta(10, "clubs", 'A');
        Carta testSpade = new Carta(9, "hearts", 'N');
        Carta testDiamond = new Carta(10, "diamonds", 'N');
        Mazo mazo = new Mazo();
        deck = mazo.getDeck();
        Visualizador visualizador = new Visualizador();
        for (int j = 0; j < 4; j++) {
            for (int i = 0; i < 13; i++) {
                visualizador.carta(deck.get(cartaPos), new Posicion(position, cartaY));
                position += 100;
                cartaPos += 1;
            }
            position = 100;
            cartaY += 150;
        }
    }

}
