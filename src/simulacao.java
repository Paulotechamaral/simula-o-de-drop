import java.util.Random;

public calss simulacao;
static Random random = new Random();

static int errosConsecutivos = 0;
static int monstrosSemDrop = 0;

public static void main(String[] args) {

    int vidaMonstro = 5;
    int monstrosMortos = 0;

    while (monstrosMortos < 20) {
        System.out.println("\n Novo monstro apareceu! ");

        vidaMonstro = 5;

        while (vidaMonstro > 0) {
            atacarMonstro();
            if (ataqueAcertou()) {
                vidaMonstro--;
                System.out.println("Ataque acertou! Vida do monstro: " + vidaMonstro);
                errosConsecutivos = 0;
            } else {
                errosConsecutivos++;
                System.out.println("Ataque errou!");
            }
        }

        monstrosMortos++;
        System.out.println("Monstro Derrotado! Total de mortos: " + monstrosMortos);
        verificaDrop();
    }
}

static boolean ataqueAcertou() {
    int chance = 50 + (errosConsecutivos * 5);
    if (chance > 90) chance = 90;

    int rolagem = random.nextInt(100) + 1;
    return rolagem <= chance;
}

static void atacarMonstro() {
    try {
        Thread.sleep(1500); //simula o tempo de ataque
    } catch (InterruptedException e) {
        e.printStackTrace();
    }
}

static void verificaDrop() {
    int chanceDrop = 3;

    if (monstrosSemDrop > 0) {
        chanceDrop += monstrosSemDrop;
    }

    if (chanceDrop > 15) chanceDrop = 15;

    int rolagem = random.nextInt(100) + 1;

    if (rolagem <= chanceDrop) {
        System.out.println("Item raro dropado! (" + chanceDrop + "%)");
        monstrosSemDrop = 0;
    } else {
        monstrosSemDrop++;
        System.out.println("Nada dropou... Chance atual: " + chanceDrop + "%");
    }

}




