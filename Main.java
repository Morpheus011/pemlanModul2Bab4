package Encapsulation1;

public class Main {
    public static void main(String[] args) {

        Pelanggan andi = new Pelanggan("3800000001", "Andi", 1500000, "1234"); // Silver
        Pelanggan cici = new Pelanggan("7400000003", "Cici", 50000, "9999"); // Platinum
        Pelanggan budi = new Pelanggan("5600000002", "Budi", 500000, "5678"); // Gold

        andi.beli("1234", 1200000);

        cici.beli("9999", 45000);

        budi.topUp("0000", 50000);
        budi.topUp("1111", 50000);
        budi.topUp("2222", 50000);
    }
}