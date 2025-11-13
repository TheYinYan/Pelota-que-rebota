public class App {
    public static final String CLEAN_SCREEN = "\033[H\033[2J";

    public static void main(String[] args) throws Exception {
        int ancho = 50;// Integer.parseInt(System.console().readLine("Dame la ancho del canva: "));
        int altura = 25;// Integer.parseInt(System.console().readLine("Dame la altura del canva: "));
        int x = ancho / 2;
        int y = altura / 2;
        int vx = 0;
        int vy = 0;
        boolean auto = false;
        do {
            for (int i = 1; i <= altura; i++) {
                for (int j = 1; j <= ancho; j++) {
                    System.out.print(
                            (i == 1 || j == 1 || i == altura || j == ancho) ? "*" : (j == x && i == y) ? "M" : " ");
                }
                System.out.println();
            }
            if (!auto) {

                System.out.println("""
                        W. Arriba
                        S. Abajo
                        A. Izquierda
                        D. Derecha
                        X. Automatico
                        """);
                char accion = System.console().readLine().charAt(0);
                switch (accion) {
                    case 'w':
                        y = Math.max(2, y - 1);
                        break;
                    case 's':
                        y = Math.min(altura - 1, y + 1);
                        break;
                    case 'a':
                        x = Math.max(2, x - 1);
                        break;
                    case 'd':
                        x = Math.min(ancho - 1, x + 1);
                        break;
                    case 'x':
                        while (vx == 0 || vy == 0) {
                            vx = (int) (Math.random() * 2 + 1) * (int) (Math.random() * 3 - 1);
                            vy = (int) (Math.random() * 2 + 1) * (int) (Math.random() * 3 - 1);
                            auto = true;
                        }
                        break;

                }
            } else {
                x += vx;
                y += vy;
                if (x <= 1 && vx < 0 || x >= ancho && vx > 0) {
                    x = vx < 0 ? 2 : ancho - 1;
                    vx *= -1;
                }
                if (y <= 1 && vy < 0 || y >= altura && vy > 0) {
                    y = vy < 0 ? 2 : altura - 1;
                    vy *= -1;
                }
            }
            Thread.sleep(1500);
            System.out.println(CLEAN_SCREEN);
        } while (true);

    }
}
