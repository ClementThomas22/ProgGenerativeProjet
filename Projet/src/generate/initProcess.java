package generate;

public class initProcess {
    static int resFact;

    static int resPower;


    public static void main(String argv[]) {
        // --- Activité : init ---
        int n = 6;

        int puiss = 3;

        Calcul calc = new Calcul();
        Logger log = new Logger();

        // --- FORK : début des séquences parallèles ---
        Thread thread_branche1_fact = new Thread(() -> {
            // --- Activité (thread) : branche1_fact ---

            resFact = calc.factorial(n);


        });
        Thread thread_branche2_power = new Thread(() -> {
            // --- Activité (thread) : branche2_power ---

            resPower = calc.power(n, puiss);


        });

        thread_branche1_fact.start();
        thread_branche2_power.start();

        // --- JOIN : synchronisation des threads ---
        try {
            thread_branche1_fact.join();
            thread_branche2_power.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // --- Activité : affichage ---
        log.printValue(resFact);

        log.printValue(resPower);





    }
}
