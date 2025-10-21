import java.util.Random;

public class EasyGame implements Game{
    private int[][] map_arr;

    public EasyGame(){
        this.map_arr = new int[5][5];
    }

    @Override
    public String display(){
        return "nothing yet";
    }

    @Override
    public void randomize_board() {
        Random random = new Random();

    }
}
