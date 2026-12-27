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

    static void cycle(char[] f, int a, int b, int c, int d) {
        char last = f[d];
        f[d] = f[c];
        f[c] = f[b];
        f[b] = f[a];
        f[a] = last;
    }
    
    static ArrayList<Cube> rotateCube(char dir, int layer, ArrayList<Cube> cubes) {
        for (Cube cube : cubes) {
            int r = cube.r, c = cube.c, d = cube.d; // old values

            if (dir == 'u' && d == layer) {
                cube.r = size + 1 - c;
                cube.c = r;
                cycle(cube.faces, 4, 1, 5, 0); // front, left, back, right
            } else if (dir == 'i' && d == layer) {
                cube.r = c;
                cube.c = size + 1 - r;
                cycle(cube.faces, 4, 0, 5, 1); // front, right, back, left
            } else if (dir == 'r' && c == layer) {
                cube.d = r;
                cube.r = size + 1 - d;
                cycle(cube.faces, 4, 2, 5, 3); // front, top, back, bottom
            } else if (dir == 'l' && c == layer) {
                cube.d = size + 1 - r;
                cube.r = d;
                cycle(cube.faces, 4, 3, 5, 2); // front, bottom, back, top
            }
        }
        return cubes;
    }

    static ArrayList<Cube> scramble(ArrayList<Cube> cubes) {
        char[] dirs = {'u', 'i', 'r', 'l'};
        var random = new java.util.Random();

        for (int n = 0; n < 100; n++) {
            char dir = dirs[random.nextInt(dirs.length)];
            int layer = random.nextInt(size) + 1;
            rotateCube(dir, layer, cubes);
        }
        return cubes;
    }
}

