import java.io.*;
import java.net.*;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            // 1. Input user
            System.out.print("Masukkan nama domain: ");
            String domain = input.nextLine();

            // 2. Ambil IP dari domain (InetAddress)
            InetAddress address = InetAddress.getByName(domain);
            String hostName = address.getHostName();
            String ipAddress = address.getHostAddress();

            // 3. Simpan ke file (Output Stream)
            BufferedWriter writer = new BufferedWriter(new FileWriter("log_jaringan.txt", true));

            writer.write("===== LOG JARINGAN =====");
            writer.newLine();
            writer.write("Host Name : " + hostName);
            writer.newLine();
            writer.write("IP Address: " + ipAddress);
            writer.newLine();
            writer.write("========================");
            writer.newLine();

            writer.close();
            System.out.println("\nData berhasil disimpan ke log_jaringan.txt\n");

            // 4. Baca kembali file (Input Stream)
            BufferedReader reader = new BufferedReader(new FileReader("log_jaringan.txt"));

            String line;
            System.out.println("Isi File Log:");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            reader.close();

        } catch (UnknownHostException e) {
            System.out.println("Domain tidak ditemukan!");
        } catch (IOException e) {
            System.out.println("Terjadi error: " + e.getMessage());
        }

        input.close();
    }
}