package com.fsad.Main;

import com.fsad.examdao.Hospiatal;
import com.fsad.examdao.Hospital;
import com.fsad.examdao.HospitalDao;
import com.fsad.examdao.Product;
import com.fsad.examdao.ProductDAO;

public class App {
    public static void main(String[] args) {

        HospitalDao dao = new ProductDAO();

        Hospiatal p1 = new Product("X-ray","name of Patient","7200","10");
        Hospital p2 = new Product("Laptop","Gaming Laptop","43000","7");

        dao.saveHospiatal(p1);
        dao.saveHospiatal(p2);

        dao.updateHospiatal(1, 72000, 8);

        dao.deleteHospiatal(2);
    }
}
