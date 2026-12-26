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

    import java.util.ArrayList;

public class RubixCube {
    static int size = 3;

    static ArrayList<Cube> buildRubixCube() {
        ArrayList<Cube> cubes = new ArrayList<>();
        for (int r = 1; r <= size; r++) {
            for (int c = 1; c <= size; c++) {
                for (int d = 1; d <= size; d++) {
                    cubes.add(new Cube(r, c, d));
                }
            }
        }
        return cubes;
    }

    static ArrayList<Cube> rotateCube(char dir, int layer, ArrayList<Cube> cubes) {
        for (Cube cube : cubes) {
            int r = cube.r, c = cube.c, d = cube.d; 

            if (dir == 'u' && d == layer) {       
                cube.r = size + 1 - c;
                cube.c = r;
            } else if (dir == 'r' && c == layer) { 
                cube.d = r;
                cube.r = size + 1 - d;
            } else if (dir == 'l' && c == layer) { 
                cube.d = size + 1 - r;
                cube.r = d;
            } else if (dir == 'i' && d == layer) { 
                cube.r = c;
                cube.c = size + 1 - r;
            }
        }
        return cubes;
    }
}

