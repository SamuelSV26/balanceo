public class main {
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);        
        Pila<Character> pila = new Pila<>();

        System.out.println("Escriba la ecuacion:");
        String ecuacion = scanner.nextLine();
        System.out.println("La ecuacion es: " + ecuacion);

        for (int i = 0; i < ecuacion.length(); i++) {
            char caracter = ecuacion.charAt(i);
            
            if (caracter == '(') {
                pila.push(caracter);
            } else if (caracter == ')') {      
                if (pila.isEmpty()) {
                    System.out.println("La ecuacion no esta desbalanceada");
                    return;
                } else {     
                    pila.pop();
                }
            }
        }

        if (pila.isEmpty()) {
            System.out.println("La ecuacion es correcta");
        } else {
            System.out.println("La ecuacion no esta desbalanceada");
        }

        scanner.close();
    }
}
