public class SnakeGame{
    private static final int width;
    private static final int height;
    private final Set<int[]> food;
    private int currentScore = 0;

    public SnakeGame(int width, int height, List<String> food){
        this.width = width;
        this.height = height;
        this.food = food;
    }

    private static final Map<Character, List<Integer>> = {
        "U": {-1, 0},
        "D": {1, 0},
        "L": {0, -1},
        "R": {0, 1}
    };

    public int move(String direction){

    }

    public static void main(String[] args){
        SnakeGame snakeGame = new SnakeGame();

        System.out.println();
    }
}