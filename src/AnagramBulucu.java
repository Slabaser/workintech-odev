/* Soru 1) Anagram Kelimeleri Bulma
Açıklama: Bir String[] dizisindeki kelimeler içinde anagram olan kelime çiftlerini bulup yazdıran bir program yazınız.
Dizi olarak;
new String[]{"elma", "alem", "male", "masa", "sama"}
new String[]{"listen", "silent", "hello", "enlist", "dog", "god"}   kullanabilirsiniz.
Özellikler:
•	String[] dizisi kullanılmalı
•	if yapısı ile karşılaştırmalar yapılmalı
•	String metodları (toLowerCase(), toCharArray(), equals(), length) vb kullanılabilir.Araştırma konusu.
•	Arrays.sort() ile sıralama yapılması
•	Constructor overloading uygulanabilir.—Zorunlu değil. (parametresiz ve kelimeler dizisi alan bir parametreli constructor olarak kullanılabilir.)
 */

import java.util.Arrays;

public class AnagramBulucu {
    public static void main(String[] args) {
        String[] arr1 = new String[]{"elma", "alem", "male", "masa", "sama"};
        String[] arr2 = new String[]{"listen", "silent", "hello", "enlist", "dog", "god"};

        System.out.println("arr1");
        findAnagram(arr1);

        System.out.println("\n arr2");
        findAnagram(arr2);

    }

    public static boolean isAnagram(String word1, String word2) {
        if (word1.length() != word2.length()) {
            return false;
        }
        word1 = word1.toLowerCase();
        word2 = word2.toLowerCase();

        char[] chr1 = word1.toCharArray();
        char[] chr2 = word2.toCharArray();

        Arrays.sort(chr1);
        Arrays.sort(chr2);

        return Arrays.equals(chr1, chr2);
    }

    public static void findAnagram(String[] arrs) {
        for (int i = 0; i < arrs.length; i++) {
            for (int j = i + 1; j < arrs.length; j++) {

                if (isAnagram(arrs[i], arrs[j])) {
                    System.out.println(arrs[i] + " " + arrs[j]);
                }
            }
        }
    }

}