import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Pomoc pomoc = new Pomoc();
        Obliczenia obliczenia = new Obliczenia();
        Zapisywanie zapisywanie = new Zapisywanie();
        boolean on = true;

        System.out.println("Jak korzystać z programu: ");
        System.out.println("Najpierw wybierz opcję z menu: działanie, historia, pomoc, exit");
        System.out.println("Wpisz dowolne działanie z dodawania, odejmowania, mnożenia, dzielenia lub potęgowania, otrzymasz wynik np (4 * 6 = 24).");
        System.out.println("Jeśli potrzebujesz więcej informacji to wybierz opcje pomoc");

        while(on) {
            System.out.println("\nWybierz opcję (oblicz, historia, pomoc, exit): ");
            String opcja = scanner.nextLine();
            System.out.println("Wybrano " + opcja);

            switch (opcja) {
                case "pomoc":
                    pomoc.pokazPomoc();
                    break;

                default:
                    System.out.println("Nieprawidłowa opcja");
                    break;

                case "exit":
                    on = false;
                    break;

                case "oblicz":
                    System.out.println("Wpisz działanie: ");
                    String dzialanie = scanner.nextLine();

                    dzialanie = dzialanie.replace(" ", "");
                    int indeks = -1;
                    char znak = ' ';

                    for(int i = 1; i < dzialanie.length(); i++) {
                        char c = dzialanie.charAt(i);

                        if (c == '+' || c == '-' || c == '*' || c == '/' || c == '^') {
                            indeks = i;
                            znak = c;
                            break;
                        }
                    }
                    if(indeks == -1) {
                        System.out.println("Nie znaleziono znaku");
                    } else {
                        double a = Double.parseDouble(dzialanie.substring(0, indeks));
                        double b = Double.parseDouble(dzialanie.substring(indeks + 1));

                        System.out.println("Pierwsza liczba: " + a);
                        System.out.println("Druga liczba: " + b);
                        double wynik = 0;

                        switch(znak) {
                            case '+':
                                wynik = obliczenia.dodawanie(a, b);
                                break;
                            case '-':
                                wynik = obliczenia.odejmowanie(a, b);
                                break;
                            case '*':
                                wynik = obliczenia.mnozenie(a, b);
                                break;
                            case '/':
                                wynik = obliczenia.dzielenie(a, b);
                                break;
                            case '^':
                                wynik = obliczenia.potegowanie(a, b);
                                break;
                        }

                        System.out.println(a + " " + znak + " " + b + " = " + wynik);
                        zapisywanie.zapisz(a + " " + znak + " " + b + " = " + wynik);
                    }
                    break;

                case "historia":
                    zapisywanie.pokazHistorie();
                    break;
            }
        }


        scanner.close();
    }
}