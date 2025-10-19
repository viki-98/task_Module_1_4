//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        H2O h2o = new H2O();

        testWater(h2o, "HOH");
        testWater(h2o, "OOHHHH");
        testWater(h2o, "HOHOHO");

    }

    private static void testWater(H2O h2o, String water) {
        System.out.println("Вход: " + water);
        System.out.print("Выход: ");

        Thread[] threads = new Thread[water.length()];

        for (int i = 0; i < water.length(); i++) {
            final char atom = water.charAt(i);
            threads[i] = new Thread(() -> {
                try {
                    if (atom == 'H') {
                        h2o.hydrogen(() -> System.out.print("H"));
                    } else {
                        h2o.oxygen(() -> System.out.print("O"));
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            });
        }

        for (Thread thread : threads) {
            thread.start();
        }

        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println();
        System.out.println();

    }

}