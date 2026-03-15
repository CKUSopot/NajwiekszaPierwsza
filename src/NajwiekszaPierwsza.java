import java.util.Scanner;
/**
 * 10. Napisz program NajwiekszaPierwsza, który po podaniu przez użytkownika liczby
 * wartości, zadeklaruje tablicę o tym rozmiarze, wczyta do tej tablicy liczby, a następnie:
 * • Odszuka największy element
 * • Zamieni ją z pierwszym elementem
 */
public class NajwiekszaPierwsza {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Podaj liczbę wartości: ");
        int liczba = scanner.nextInt();
        int[] tablica = new int[liczba];
        for (int i = 0; i < liczba; i++) {
            System.out.printf("Podaj element numer %d tablicy: ", i + 1);
            tablica[i] = scanner.nextInt();
        }
        int najwekszy = tablica[0];
        System.out.print("Tablica początkowa:");
        int i = 0;
        int indeks = 0;
        for(int el: tablica){
            System.out.print(el + " ");
            if(el>najwekszy){
                najwekszy = el;
                indeks = i;
            }
            i++;
        }
        System.out.println("\nNajwekszy element tablicy = " + najwekszy);
        int pierwszy = tablica[0];
        tablica[0] = najwekszy;
        tablica[indeks] = pierwszy;
        System.out.print("Druga tablica: ");
        for(int el: tablica){
            System.out.print(el + " ");
        }
    }
}
