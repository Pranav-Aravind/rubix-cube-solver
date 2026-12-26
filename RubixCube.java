import java.util.ArrayList;

public class RubixCube {
    static int size = 3;

    static ArrayList<Cube> buildRubixCube() {
        ArrayList<Cube> cubes = new ArrayList<>();
        for(int r = 1; r <= size; r++) {
            for(int c = 1; c <= size; c++) {
                for(int d = 1; d <= size; d++){
                    Cube cube = new Cube(r, c, d);
                    cubes.add(cube);
                }
            }
        }
        return cubes;
    }
}