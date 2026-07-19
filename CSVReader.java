import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CSVReader {

    public static void main(String[] args) {

        String csvFile = "students.csv";
        String line = "";
        String csvSplitBy = ",";

        int jumlahBaris = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(csvFile))) {

            while ((line = br.readLine()) != null) {

                String[] data = line.split(csvSplitBy);

                for (String isi : data) {
                    System.out.print(isi + "\t");
                }
                System.out.println();

                jumlahBaris++;
            }

            System.out.println("\nJumlah baris = " + jumlahBaris);
            System.out.println("Jumlah data = " + (jumlahBaris - 1));

        } catch (IOException e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());
        }
    }
}