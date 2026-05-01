package VeriOlusturucu;

import com.github.javafaker.Faker;
import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
public class VeriOlusturucu {

	public static void main(String[] args) {
		Faker faker = new Faker(new Locale("tr"));
        String dosyaAdi = "veriler.txt";

        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(dosyaAdi), StandardCharsets.UTF_8))) {

            // 1. ŞEHİRLERİ OLUŞTUR 
            for (int s = 0; s < 2000; s++) {
                writer.write("S;" + faker.address().city());
                writer.newLine();
            }

            // 2. İLÇELERİ OLUŞTUR 
            for (int i = 0; i < 3000; i++) {
                writer.write("I;" + faker.address().state());
                writer.newLine();
            }

            // 3. MAHALLELERİ OLUŞTUR 
            for (int m = 0; m < 5000; m++) {
                writer.write("M;" + faker.address().streetName() + " Mahallesi");
                writer.newLine();
            }

            // 4. KİŞİLERİ OLUŞTUR 
           
            for (int k = 0; k < 10000; k++) {
                String isim = faker.name().fullName();
                int yas = faker.number().numberBetween(0, 50);
                writer.write("K," + isim + "," + yas);
                writer.newLine();
            }

            System.out.println(dosyaAdi + " başarıyla oluşturuldu!");

        } catch (Exception e) {
            System.err.println("Dosya oluşturulurken hata: " + e.getMessage());
        }
    }

	}


