public class Cube {
    int r, c, d;
    char[] faces;

    Cube(int r, int c, int d) {
        this.r = r;
        this.c = c;
        this.d = d;
        faces = new char[] {
            c == 3 ? 'O' : '-',
            c == 1 ? 'R' : '-',
            d == 1 ? 'W' : '-',
            d == 3 ? 'Y' : '-',
            r == 1 ? 'B' : '-',
            r == 3 ? 'G' : '-'
        };
    }
    
    @Override
    public String toString() {
        return r + "," + c + "," + d + "," + new String(faces);
    }
}

