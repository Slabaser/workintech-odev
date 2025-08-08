/* Soru2) Karakter Sayısı Hesaplayan Program
Açıklama: Bir String[] dizisinde geçen harf karakterlerinin kaç kere geçtiğini sayan bir program yazın. Sadece harfler dikkate alınmalı.
Özellikler:
•	Alfabenin 26 harfi için int[26] boyutunda bir dizi tanımlayın. (Türkçe karakterler yok)
•	Sadece harf karakterleri dikkate alınmalı (Character.isLetter() veya 'a' <= ch <= 'z')
•	Küçük/büyük harf farkı önemsizdir → Yani A ve a aynı sayılmalı
•	char ile ASCII işlem yapma (Araştırma Konusu)
•	new String[]{"Java", "Kolay mı?"} gibi bir metin kullanılabilir.
•	Sonuçlar ekrana şu şekilde yazdırılmalı:
a : 3
j : 1
v : 1  …
*/

public class KarakterSayisiHesaplama {
    public static void main(String[] args) {
        String[] metin = {"Java", "Kolay mı?"};
        int[] alfabe = new int[26];

        for (String kelime : metin) {
            for (int i = 0; i < kelime.length(); i++) {
                char ch = kelime.charAt(i);
                if (Character.isLetter(ch)) {
                    ch = Character.toLowerCase(ch);
                    if (ch >= 'a' && ch <= 'z') {
                        int index = ch - 'a';
                        alfabe[index]++;
                    }

                }
            }
        }

        for (int i = 0; i < 26; i++) {
            if (alfabe[i] > 0) {
                char harf = (char) (i + 'a');
                System.out.println(harf + " : " + alfabe[i]);
            }
        }
    }
}
