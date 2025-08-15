public class WannaBeYours {

    private static final long DELAY_BETWEEN_CHARS_MS = 50;   // atraso entre letras
    private static final double BETWEEN_LINES_S = 0.87;       // pausa entre versos

    public static void main(String[] args) throws InterruptedException {
        String[] lines = {
     
            "Wanna be yours",
            "I wanna be your vacuum cleaner\nWanna be yours...",
            "Breathing in your dust\nWanna be yours...",
            "I wanna be your Ford Cortina\nWanna be yours...", 
            "I will never rust\nWanna be yours...",
            "I just wanna be yours{0.2}\nWanna be yours...",
            "I just wanna be yours{0.2}\nWanna be yours...",   
            "I just wanna be yours{0.2}\nWanna be yours...",
            "{3}"
            
        };

        for (String line : lines) {
            typeLineWithInlinePauses(line);
            System.out.println();
            Thread.sleep((long) (BETWEEN_LINES_S * 1000));
        }
    }

    private static void typeLineWithInlinePauses(String line) throws InterruptedException {
        int i = 0;
        final int n = line.length();

        while (i < n) {
            char c = line.charAt(i);

            // Se encontrar marcador {n} ou {n.n}
            if (c == '{') {
                int j = i + 1;
                StringBuilder numStr = new StringBuilder();

                while (j < n && (Character.isDigit(line.charAt(j)) || line.charAt(j) == '.')) {
                    numStr.append(line.charAt(j));
                    j++;
                }

                if (j < n && line.charAt(j) == '}' && numStr.length() > 0) {
                    double seconds = Double.parseDouble(numStr.toString());
                    Thread.sleep((long) (seconds * 1000));
                    i = j + 1;
                    continue;
                }

                // Se formato inválido, imprime normalmente
                System.out.print(c);
                i++;
                continue;
            }

            // Impressão normal com atraso entre caracteres
            System.out.print(c);
            Thread.sleep(DELAY_BETWEEN_CHARS_MS);
            i++;
        }
    }
}
