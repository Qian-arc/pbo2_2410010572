/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.dao;

import id.ac.uniska.pbo2.siperpus.model.Buku;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author ASUS TUF
 */
public class BukuDaoMemori implements BukuDao {

 
    private final List<Buku> daftar = new ArrayList<>();
    private int idBerikutnya = 1;

    public static BukuDaoMemori denganContoh() {
        BukuDaoMemori dao = new BukuDaoMemori();
        dao.tambah(new Buku(0, "BD-001", "Sistem Basis Data", "Abdul Kadir", 2019, 5));
        dao.tambah(new Buku(0, "GIT-001", "Pro Git", "Scott Chacon", 2014, 3));
        dao.tambah(new Buku(0, "PBO-001", "Core Java Fundamentals", "Cay S. Horstmann", 2024, 4));
        dao.tambah(new Buku(0, "RPL-002", "Clean Code", "Robert C. Martin", 2008, 2));
        return dao;
    }

    @Override
    public List<Buku> semua() {
        return new ArrayList<>(daftar);
    }

    @Override
    public List<Buku> cari(String kataKunci) {
        String kata = kataKunci.toLowerCase();
        List<Buku> hasil = new ArrayList<>();
        for (Buku b : daftar) {
            if (b.kode().toLowerCase().contains(kata)
                    || b.judul().toLowerCase().contains(kata)
                    || b.penulis().toLowerCase().contains(kata)) {
                hasil.add(b);
            }
        }
        return hasil;
    }

    @Override
    public Buku cariId(int id) {
        for (Buku b : daftar) {
            if (b.id() == id) {
                return b;
            }
        }
        return null;
    }

    @Override
    public Buku cariKode(String kode) {
        for (Buku b : daftar) {
            if (b.kode().equalsIgnoreCase(kode)) {
                return b;
            }
        }
        return null;
    }

    @Override
    public Buku tambah(Buku buku) {
        Buku baru = buku.denganId(idBerikutnya++);
        daftar.add(baru);
        return baru;
    }

    @Override
    public void ubah(Buku buku) {
        for (int i = 0; i < daftar.size(); i++) {
            if (daftar.get(i).id() == buku.id()) {
                daftar.set(i, buku);
                return;
            }
        }
    }

    @Override
    public void hapus(int id) {
        daftar.removeIf(b -> b.id() == id);
    }
}