/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package latihanresponsi.controller;

import javax.swing.JOptionPane;
import latihanresponsi.model.recruit.DAORecruit;
import latihanresponsi.model.recruit.InterfaceDAORecruit;
import latihanresponsi.model.recruit.ModelRecruit;
import latihanresponsi.views.PanelRecruitment;

/**
 *
 * @author Orions29
 */
public class ControllerRecruit {
    private PanelRecruitment view;
    private InterfaceDAORecruit dao;
    
    public ControllerRecruit(PanelRecruitment view){
        this.view = view;
        this.dao = new DAORecruit();
    }
    
    public void insertData(String nama, String path, String writingTxt, String codingTxt, String interviewTxt) {
//        validasi kalau input kuosong
        if (nama.trim().isEmpty() || writingTxt.isEmpty() || codingTxt.isEmpty() || interviewTxt.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Isi form dulu, jangan kosongan salah satu atau semuanya!");
            return;
        }

        try {
//            konversi tipe data dari input
            int writing = Integer.parseInt(writingTxt);
            int coding = Integer.parseInt(codingTxt);
            int interview = Integer.parseInt(interviewTxt);

//            validasi input skor ujian harus berada pada rentang 0 - 100
            if (writing < 0 || writing > 100 || coding < 0 || coding > 100 || interview < 0 || interview > 100) {
                JOptionPane.showMessageDialog(view, "Validasi Gagal: Nilai harus berada di rentang 0 - 100!");
                return;
            }
            
            float score = (writing + coding + interview) / 3.0f;
            String status = (score >= 85) ? "DITERIMA" : "TIDAK DITERIMA";

//            Masukin ke model nanti 
            ModelRecruit mr = new ModelRecruit();
            mr.setNama(nama);
            mr.setPath(path);
            mr.setWriting(writing);
            mr.setCoding(coding);
            mr.setInterview(interview);
            mr.setScore(score);
            mr.setStatus(status);
//            Eksekusi aje boy
            dao.insert(mr);
//            biar tabel di panel nanti ke refresh
            view.loadData();
            JOptionPane.showMessageDialog(view, "Kandidat ditambahkan! Status: " + status);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Input kacau! Pastikan nilai berupa angka bulat.");
        }
    }

    /**
     * Logic buat update data 
     * @param selectedId id yang dipilih
     * @param nama
     * @param path
     * @param writingTxt
     * @param codingTxt
     * @param interviewTxt 
     */
    public void updateData(int selectedId, String nama, String path, String writingTxt, String codingTxt, String interviewTxt) {
        if (selectedId == -1) {
            JOptionPane.showMessageDialog(view, "Pilih dulu data di tabel yang mau di-update!");
            return;
        }
        
        if (nama.trim().isEmpty() || writingTxt.isEmpty() || codingTxt.isEmpty() || interviewTxt.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Data tidak boleh kosong saat update!");
            return;
        }

        try {
            int writing = Integer.parseInt(writingTxt);
            int coding = Integer.parseInt(codingTxt);
            int interview = Integer.parseInt(interviewTxt);

            if (writing < 0 || writing > 100 || coding < 0 || coding > 100 || interview < 0 || interview > 100) {
                JOptionPane.showMessageDialog(view, "Validasi Gagal: Nilai harus berada di rentang 0 - 100!");
                return;
            }

            float score = (writing + coding + interview) / 3.0f;
//            Penentuan di terima atau endak
            String status = (score >= 85) ? "Accepted" : "Rejected";

//             Bungkus ke Model lengkap dengan ID untuk acuan WHERE id=?
            ModelRecruit mr = new ModelRecruit();
            mr.setId(selectedId);
            mr.setNama(nama);
            mr.setPath(path);
            mr.setWriting(writing);
            mr.setCoding(coding);
            mr.setInterview(interview);
            mr.setScore(score);
            mr.setStatus(status);

//             Eksekusi Update via DAO
            dao.update(mr);

            view.loadData();
            JOptionPane.showMessageDialog(view, "Data berhasil di-update! Status akhir: " + status);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Input kacau! Pastikan nilai berupa angka bulat.");
        }
    }

/**
 * Buat Ngapus data nanti
 * @param selectedId id yang dipilih
 */
    public void deleteData(int selectedId) {
        if (selectedId == -1) {
            JOptionPane.showMessageDialog(view, "Pilih data di tabel dulu!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(view, "Yakin hapus data ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            dao.delete(selectedId);
            view.loadData();
            JOptionPane.showMessageDialog(view, "Data berhasil dihapus!");
        }
    }
}
