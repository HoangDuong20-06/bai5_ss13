package org.game.bai5_ss13;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public class DonThuocRepository {
    @Autowired
    private SessionFactory sessionFactory;

    protected Session getSession() {
        return sessionFactory.getCurrentSession();
    }

    public List<DonThuoc> getAll() {
        return getSession().createQuery("from DonThuoc", DonThuoc.class).list();
    }

    public void save(DonThuoc donThuoc) {
        getSession().saveOrUpdate(donThuoc);
    }

    public List<DonThuoc> searchByMaBenhNhan(String maBN) {
        String hql = "from DonThuoc where maBenhNhan like :ma";
        return getSession().createQuery(hql, DonThuoc.class)
                .setParameter("ma", "%" + maBN + "%")
                .list();
    }
}
