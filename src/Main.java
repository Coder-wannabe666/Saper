import java.util.*;

public class Main {
    public static void main(String[] args){
        System.out.println("Witaj w Saperze!");
        modeLvl();

        Scanner input = new Scanner(System.in);
        int mode = input.nextInt();
        Game game;
        while(mode < 1 || mode > 4){
            System.out.println("Musisz podać numer od 1 do 4");
            modeLvl();
            mode = input.nextInt();
        }
        switch (mode){
            case 1:
                game = new EasyGame();
                break;
            case 2:
                game = new MediumGame();
                break;
            case 3:
                game = new HardGame();
                break;
            case 4:
                game = new VeryHardGame();
                break;
        }

    }


    public static void modeLvl() {
        System.out.println("Wybierz poziom trudności:");
        System.out.println("1 - Łatwy");
        System.out.println("2 - Średni");
        System.out.println("3 - Trudny");
        System.out.println("4 - Saper");
    }
}
