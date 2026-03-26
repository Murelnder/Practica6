
/**
 * Esta clase es que muestra la representacion grafica del valor de la carta:
 * A,2,3,4,5,6....etc
 */
public class UiValor {

    public UiValor(int valor, Posicion p, String palo) {
        int x = p.getX();
        int y = p.getY();
        Circle c1 = new Circle();
        Circle c2 = new Circle();
        Circle c3 = new Circle();
        Circle c4 = new Circle();
        Circle c5 = new Circle();
        Triangle t1 = new Triangle();
        Triangle t2 = new Triangle();
        Square sq1 = new Square();
        Square sq2 = new Square();
        Square sq3 = new Square();

        switch (valor) {

            case (1):
                if (palo == "hearts" || palo == "diamonds") {
                    t1.changeColor("red");
                } else {
                    t1.changeColor("black");
                }
                t2.changeColor("white");
                sq1.changeColor("white");
                t1.changeSize(15, 16);
                t2.changeSize(5, 3);
                sq1.changeSize(4);
                t1.moveTo(x + 9, y + 1);
                t2.moveTo(x + 9, y + 5);
                sq1.moveTo(x + 7, y + 13);
                t1.makeVisible();
                t2.makeVisible();
                sq1.makeVisible();
                break;

            case (2):
                if (palo == "hearts" || palo == "diamonds") {
                    c1.changeColor("red");
                    t1.changeColor("red");
                } else {
                    c1.changeColor("black");
                    t1.changeColor("black");
                }
                t2.changeColor("white");
                c2.changeColor("white");
                c1.changeSize(9);
                c2.changeSize(6);
                t1.changeSize(10, 10);
                t2.changeSize(10, 10);
                c1.moveTo(x + 4, y + 7);
                c2.moveTo(x + 3, y + 10);
                t1.moveTo(x + 10, y + 11);
                t2.moveTo(x + 15, y + 8);
                t1.makeVisible();
                t2.makeVisible();
                c1.makeVisible();
                c2.makeVisible();
                break;
            case (3):
                if (palo == "hearts" || palo == "diamonds") {
                    c1.changeColor("red");
                    c2.changeColor("red");
                } else {
                    c1.changeColor("black");
                    c2.changeColor("black");
                }
                c3.changeColor("white");
                c4.changeColor("white");
                c1.changeSize(11);
                c2.changeSize(11);
                c3.changeSize(7);
                c4.changeSize(8);
                c1.moveTo(x + 4, y + 6);
                c2.moveTo(x + 4, y + 13);
                c3.moveTo(x + 5, y + 8);
                c4.moveTo(x + 4, y + 14);
                c1.makeVisible();
                c2.makeVisible();
                c3.makeVisible();
                c4.makeVisible();
                break;

            case 4:
                if (palo == "hearts" || palo == "diamonds") {
                    t1.changeColor("red");
                    sq1.changeColor("red");
                    sq3.changeColor("red");
                } else {
                    t1.changeColor("black");
                    sq1.changeColor("black");
                    sq3.changeColor("black");
                }
                t2.changeColor("white");
                sq2.changeColor("white");
                t1.changeSize(13, 13);
                t2.changeSize(5, 4);
                sq1.changeSize(12);
                sq2.changeSize(17);
                sq3.changeSize(4);
                t1.moveTo(x + 9, y + 6);
                t2.moveTo(x + 8, y + 11);
                sq1.moveTo(x + 9, y + 7);
                sq2.moveTo(x + 10, y + 7);
                sq3.moveTo(x + 8, y + 18);
                t1.makeVisible();
                t2.makeVisible();
                sq1.makeVisible();
                sq3.makeVisible();
                sq2.makeVisible();
                break;

            case 5:
                if (palo == "hearts" || palo == "diamonds") {
                    sq1.changeColor("red");
                    c1.changeColor("red");
                } else {
                    sq1.changeColor("black");
                    c1.changeColor("black");
                }
                sq1.changeSize(10);
                sq2.changeSize(15);
                sq3.changeSize(8);
                c1.changeSize(15);
                c2.changeSize(12);
                sq2.changeColor("white");
                sq3.changeColor("white");
                c2.changeColor("white");
                sq1.moveTo(x + 4, y + 4);
                sq2.moveTo(x + 7, y + 7);
                sq3.moveTo(x + 3, y + 11);
                c1.moveTo(x + 2, y + 9);
                c2.moveTo(x + 1, y + 11);
                sq1.makeVisible();
                sq2.makeVisible();
                c1.makeVisible();
                sq3.makeVisible();
                c2.makeVisible();
                break;
            case 6:
                if (palo == "hearts" || palo == "diamonds") {
                    c1.changeColor("red");
                    c3.changeColor("red");
                } else {
                    c1.changeColor("black");
                    c3.changeColor("black");
                }
                c2.changeColor("white");
                c4.changeColor("white");
                c5.changeColor("white");
                c2.changeSize(14);
                c1.changeSize(18);
                c3.changeSize(15);
                c4.changeSize(10);
                c5.changeSize(10);
                c1.moveTo(x + 5, y + 5);
                c2.moveTo(x + 10, y + 8);
                c3.moveTo(x + 5, y + 10);
                c4.moveTo(x + 7, y + 11);
                c5.moveTo(x + 7, y + 12);
                c1.makeVisible();
                c2.makeVisible();
                c3.makeVisible();
                c4.makeVisible();
                c5.makeVisible();
                break;
            case 7:
                if (palo == "hearts" || palo == "diamonds") {
                    sq1.changeColor("red");
                    t1.changeColor("red");
                } else {
                    sq1.changeColor("black");
                    t1.changeColor("black");
                }
                sq2.changeColor("white");
                t2.changeColor("white");
                sq1.changeSize(14);
                sq2.changeSize(14);
                t1.changeSize(14, 14);
                t2.changeSize(17, 17);
                sq1.moveTo(x + 5, y + 4);
                sq2.moveTo(x + 5, y + 8);
                t1.moveTo(x + 15, y + 5);
                t2.moveTo(x + 19, y + 5);
                sq1.makeVisible();
                sq2.makeVisible();
                t1.makeVisible();
                t2.makeVisible();
                break;
            case 8:
                if (palo == "hearts" || palo == "diamonds") {
                    c1.changeColor("red");
                    c2.changeColor("red");
                } else {
                    c1.changeColor("black");
                    c2.changeColor("black");
                }
                c3.changeColor("white");
                c4.changeColor("white");
                c1.changeSize(15);
                c2.changeSize(15);
                c3.changeSize(7);
                c4.changeSize(7);
                c1.moveTo(x + 4, y + 2);
                c2.moveTo(x + 4, y + 9);
                c3.moveTo(x + 8, y + 5);
                c4.moveTo(x + 8, y + 14);
                c1.makeVisible();
                c2.makeVisible();
                c3.makeVisible();
                c4.makeVisible();
                break;
            case 9:
                if (palo == "hearts" || palo == "diamonds") {
                    c1.changeColor("red");
                    t1.changeColor("red");
                } else {
                    c1.changeColor("black");
                    t1.changeColor("black");
                }
                c2.changeColor("white");
                t2.changeColor("white");
                c2.changeSize(9);
                c1.changeSize(17);
                t1.changeSize(14, 14);
                t2.changeSize(16, 16);
                c1.moveTo(x + 4, y + 2);
                c2.moveTo(x + 8, y + 6);
                t1.moveTo(x + 16, y + 13);
                t2.moveTo(x + 20, y + 14);
                c1.makeVisible();
                c2.makeVisible();
                t1.makeVisible();
                t2.makeVisible();
                break;
            case 10:
                if (palo == "hearts" || palo == "diamonds") {
                    c1.changeColor("red");
                    sq1.changeColor("red");
                } else {
                    c1.changeColor("black");
                    sq1.changeColor("black");
                }
                sq2.changeColor("white");
                c2.changeColor("white");
                sq1.changeSize(17);
                sq2.changeSize(17);
                c1.changeSize(19);
                c2.changeSize(9);
                sq1.moveTo(x + 2, y + 5);
                sq2.moveTo(x + 6, y + 5);
                c1.moveTo(x + 7, y + 5);
                c2.moveTo(x + 12, y + 10);
                sq1.makeVisible();
                sq2.makeVisible();
                c1.makeVisible();
                c2.makeVisible();
                break;

            default:
        }

    }

}
