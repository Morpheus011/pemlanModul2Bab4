package Encapsulation1;

public class Pelanggan {
    private String noPelanggan;
    private String nama;
    private double saldo;
    private String pin;
    private int gagalLogin;
    private boolean diblokir;
    // Qois Ahmad
    // 255150700111028

    public Pelanggan(String noPelanggan, String nama, double saldoAwal, String pin) {
        if (noPelanggan.length() != 10) {
            throw new IllegalArgumentException("Nomor pelanggan harus 10 digit.");
        }
        // Qois Ahmad
        // 255150700111028
        this.noPelanggan = noPelanggan;
        this.nama = nama;
        this.saldo = saldoAwal;
        this.pin = pin;
        this.gagalLogin = 0;
        this.diblokir = false;
    }

    public String getNoPelanggan() {
        return noPelanggan;
    }
    // Qois Ahmad
    // 255150700111028

    public String getNama() {
        return nama;
    }

    public double getSaldo() {
        return saldo;
    }

    private boolean cekPin(String inputPin) {
        if (diblokir) {
            System.out.println("AKUN DIBLOKIR: Silakan hubungi CS.");
            return false;
        }
        // Qois Ahmad
        // 255150700111028
        if (this.pin.equals(inputPin)) {
            gagalLogin = 0;
            return true;
        } else {
            gagalLogin++;
            System.out.println("PIN SALAH! (Percobaan " + gagalLogin + "/3)");
            if (gagalLogin >= 3) {
                diblokir = true;
                System.out.println("PERINGATAN: Akun Anda telah diblokir.");
            }
            return false;
        }
    }

    private double hitungCashback(double nominal) {
        String tipe = this.noPelanggan.substring(0, 2); // Ambil 2 digit awal
        double cashback = 0;
        // Qois Ahmad
        // 255150700111028
        if (tipe.equals("38")) {
            if (nominal > 1000000)
                cashback = nominal * 0.05;
        } else if (tipe.equals("56")) {
            if (nominal > 1000000)
                cashback = nominal * 0.07;
            else
                cashback = nominal * 0.02;
        } else if (tipe.equals("74")) {
            if (nominal > 1000000)
                cashback = nominal * 0.10;
            else
                cashback = nominal * 0.05;
        }
        return cashback;
    }

    // 4. JALUR RESMI: Satu-satunya cara mengubah saldo adalah lewat method Beli /
    // TopUp
    public void beli(String inputPin, double nominal) {
        System.out.println("\n--- Proses Pembelian Rp" + nominal + " (" + this.nama + ") ---");

        if (!cekPin(inputPin))
            return;

        double cashback = hitungCashback(nominal);
        double saldoAkhir = this.saldo - nominal + cashback;
        if (saldoAkhir < 10000) {
            System.out.println("GAGAL: Saldo pasca transaksi di bawah Rp10.000");
        } else {
            this.saldo = saldoAkhir;
            System.out.println("SUKSES! Cashback: Rp" + cashback + " | Saldo sekarang: Rp" + this.saldo);
        }
    }

    public void topUp(String inputPin, double nominal) {
        System.out.println("\n--- Proses Top Up Rp" + nominal + " (" + this.nama + ") ---");
        // Qois Ahmad
        // 255150700111028
        if (!cekPin(inputPin))
            return;

        this.saldo += nominal;
        System.out.println("SUKSES! Saldo sekarang: Rp" + this.saldo);
    }
}