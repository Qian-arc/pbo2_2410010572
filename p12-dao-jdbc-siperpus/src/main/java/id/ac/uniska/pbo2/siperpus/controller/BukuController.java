/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.controller;
import id.ac.uniska.pbo2.siperpus.dao.BukuDao;
import id.ac.uniska.pbo2.siperpus.dao.DataAksesException;
import id.ac.uniska.pbo2.siperpus.model.Buku;
import id.ac.uniska.pbo2.siperpus.view.PanelBuku;
import java.util.List;
/**
 *
 * @author ASUS TUF
 */
public class BukuController {

    private final BukuDao dao;
    private final PanelBuku view;

    public BukuController(BukuDao dao, PanelBuku view) {
        this.dao = dao;
        this.view = view;

        view.getTambahButton().addActionListener(e -> tambah());
        view.getUbahButton().addActionListener(e -> ubah());
        view.getHapusButton().addActionListener(e -> hapus());
        view.getCariButton().addActionListener(e -> muatData());
        view.getCariField().addActionListener(e -> muatData());

        muatData();
    }

    private void muatData() {
        try {
            String kataKunci = view.getKataKunci();
            List<Buku> data = kataKunci.isEmpty() ? dao.semua() : dao.cari(kataKunci);
            view.tampilkanData(data);
        } catch (DataAksesException e) {
            view.tampilkanKesalahan(e.getMessage());
        }
    }

    private void tambah() {
        Buku baru = view.tampilkanDialog("Tambah Buku", null);
        if (baru == null) {
            return;
        }
        try {
            dao.tambah(baru);
            muatData();
            view.tampilkanInfo("Data buku berhasil ditambahkan.");
        } catch (DataAksesException e) {
            view.tampilkanKesalahan(e.getMessage());
        }
    }

    private void ubah() {
        Buku terpilih = view.getBukuTerpilih();
        if (terpilih == null) {
            return;
        }
        Buku diubah = view.tampilkanDialog("Ubah Buku", terpilih);
        if (diubah == null) {
            return;
        }
        try {
            dao.ubah(diubah);
            muatData();
            view.tampilkanInfo("Data buku berhasil diperbarui.");
        } catch (DataAksesException e) {
            view.tampilkanKesalahan(e.getMessage());
        }
    }

    private void hapus() {
        Buku terpilih = view.getBukuTerpilih();
        if (terpilih == null) {
            return;
        }
        boolean yakin = view.konfirmasi(
                "Hapus buku \"" + terpilih.judul() + "\" (" + terpilih.kode() + ")?");
        if (!yakin) {
            return;
        }
        try {
            dao.hapus(terpilih.id());
            muatData();
            view.tampilkanInfo("Data buku berhasil dihapus.");
        } catch (DataAksesException e) {
            view.tampilkanKesalahan(e.getMessage());
        }
    }
}
