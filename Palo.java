
/**
 * Esta es la clase donde imprime que palo es la carta.
 */
public class Palo {

    public Palo(String palo, Posicion p) {
        int x = p.getX();
        int y = p.getY();
        Circle c1;
        Circle c2;
        Circle c3;
        Triangle tri1;
        Triangle tri2;
        switch (palo) {
            case ("hearts"):
                tri1 = new Triangle();
                c1 = new Circle();
                c2 = new Circle();
                c1.changeColor("red");
                c2.changeColor("red");
                tri1.changeColor("red");
                tri1.rotate180();
                tri1.changeSize(17, 29);
                tri1.moveTo(x + 42, y + 49);
                tri1.makeVisible();
                c1.changeSize(16);
                c2.changeSize(16);
                c1.moveTo(x + 28, y + 39);
                c2.moveTo(x + 40, y + 39);
                c1.makeVisible();
                c2.makeVisible();
                break;
            case ("clubs"):
                c1 = new Circle();
                c2 = new Circle();
                c3 = new Circle();
                tri1 = new Triangle();
                c1.changeColor("black");
                c2.changeColor("black");
                c3.changeColor("black");
                tri1.changeColor("black");
                c1.changeSize(17);
                c2.changeSize(17);
                c3.changeSize(17);
                tri1.changeSize(10, 7);
                c1.moveTo(x + 33, y + 36);
                c2.moveTo(x + 25, y + 46);
                c3.moveTo(x + 40, y + 46);
                tri1.moveTo(x + 41, y + 56);
                c1.makeVisible();
                c2.makeVisible();
                c3.makeVisible();
                tri1.makeVisible();
                break;
            case ("spades"):
                c1 = new Circle();
                c2 = new Circle();
                tri1 = new Triangle();
                tri2 = new Triangle();
                c1.changeColor("black");
                c2.changeColor("black");
                tri1.changeColor("black");
                tri2.changeColor("black");
                c1.changeSize(16);
                c2.changeSize(16);
                tri1.changeSize(17, 28);
                tri2.changeSize(10, 7);
                c1.moveTo(x + 27, y + 49);
                c2.moveTo(x + 39, y + 49);
                tri1.moveTo(x + 41, y + 37);
                tri2.moveTo(x + 41, y + 59);
                c1.makeVisible();
                c2.makeVisible();
                tri1.makeVisible();
                tri2.makeVisible();
                break;

            case ("diamonds"):
                tri1 = new Triangle();
                tri2 = new Triangle();
                tri1.changeColor("red");
                tri2.changeColor("red");
                tri2.rotate180();
                tri1.changeSize(17, 27);
                tri2.changeSize(17, 27);
                tri1.moveTo(x + 41, y + 36);
                tri2.moveTo(x + 41, y + 53);
                tri1.makeVisible();
                tri2.makeVisible();
                break;
            default:
        }
    }

}
