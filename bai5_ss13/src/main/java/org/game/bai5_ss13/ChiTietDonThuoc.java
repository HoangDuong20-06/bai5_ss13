package org.game.bai5_ss13;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;

@Entity
@Table(name = "chi_tiet_don_thuoc")
public class ChiTietDonThuoc {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "don_thuoc_id")
    private DonThuoc donThuoc;

    @Min(value = 1, message = "Số lượng thuốc phải lớn hơn 0")
    private int soLuong;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public DonThuoc getDonThuoc() {
        return donThuoc;
    }

    public void setDonThuoc(DonThuoc donThuoc) {
        this.donThuoc = donThuoc;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }
}
