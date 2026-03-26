/**
 * Esta es la clase Visualizador que imprime la carta blanca, recibe el objeto
 * Carta y la posicion.
 */
public class Visualizador {
    public static void carta(Carta c, Posicion p) {
        Posicion p2 = new Posicion(p.getX(), p.getY());
        p2.setX(p2.getX() + 58);
        p2.setY(p2.getY() + 75);
        Square sq1 = new Square();
        Square sq2 = new Square();
        System.out.println(c.toString());
        sq1.moveTo(p.getX(), p.getY());
        sq2.moveTo(p.getX(), p.getY());
        sq2.moveDown();
        sq1.changeColor("white");
        sq2.changeColor("white");
        sq1.makeVisible();
        sq2.makeVisible();
        Palo palo = new Palo(c.getSuit(), p);
        UiValor valor = new UiValor(c.getValue(), p, c.getSuit());
        UiValor valor2 = new UiValor(c.getValue(), p2, c.getSuit());
    }
}
