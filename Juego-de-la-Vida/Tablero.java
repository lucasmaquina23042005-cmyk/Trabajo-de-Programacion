import java.util.ArrayList;

public class Tablero {
    private int vertical;
    private int horizontal;
    private ArrayList <Celda> celdas;
    public Tablero(int vertical, int horizontal){
        this.vertical = vertical;
        this.horizontal = horizontal;
        this.celdas = new ArrayList<>();
    }
    public void add(){
        for (Celda c: celdas){
            if (c.getDirrecion().equals("horrizontal")){

            }
        }
    }
    public int getHorizontal() {
        return horizontal;
    }

    public void setVertical(int vertical) {
        this.vertical = vertical;
    }

    public int getVertical() {
        return vertical;
    }

    public void setHorizontal(int horizontal) {
        this.horizontal = horizontal;
    }
}
