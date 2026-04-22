package org.game.bai5_ss13;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "don_thuoc")
public class DonThuoc {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Mã bệnh nhân không được để trống")
    private String maBenhNhan;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date ngayKeDon;

    @OneToMany(mappedBy = "donThuoc", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<ChiTietDonThuoc> chiTietDonThuocs = new ArrayList<>();

    public DonThuoc(Long id, String maBenhNhan, Date ngayKeDon, List<ChiTietDonThuoc> chiTietDonThuocs) {
        this.id = id;
        this.maBenhNhan = maBenhNhan;
        this.ngayKeDon = ngayKeDon;
        this.chiTietDonThuocs = chiTietDonThuocs;
    }

    public DonThuoc() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMaBenhNhan() {
        return maBenhNhan;
    }

    public void setMaBenhNhan(String maBenhNhan) {
        this.maBenhNhan = maBenhNhan;
    }

    public Date getNgayKeDon() {
        return ngayKeDon;
    }

    public void setNgayKeDon(Date ngayKeDon) {
        this.ngayKeDon = ngayKeDon;
    }

    public List<ChiTietDonThuoc> getChiTietDonThuocs() {
        return chiTietDonThuocs;
    }

    public void setChiTietDonThuocs(List<ChiTietDonThuoc> chiTietDonThuocs) {
        this.chiTietDonThuocs = chiTietDonThuocs;
    }
}
