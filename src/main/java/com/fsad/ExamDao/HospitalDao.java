package com.fsad.ExamDao;

public class HospitalDao {


	public class HospitalDAO {

	    public void saveHospital(Product Hospital) {

	        Transaction tx = session.beginTransaction();

	        session.save(product);

	        tx.commit();
	        session.close();
	    }

	    public Hospital getHospital(int id) {

	        Session session = HibernateUtil.getSessionFactory().openSession();

	        Product product = session.get(Hospital.class, id);

	        session.close();

	        return product;
	    }

	    public void updateHospital(int id, double price, int quantity) {

	        Session session = HibernateUtil.getSessionFactory().openSession();
	        Transaction tx = session.beginTransaction();

	        Product Hospital= session.get(Product.class, id);

	        Hospital.setPrice(price);
	        Hospital.setQuantity(quantity);

	        session.update(product);

	        tx.commit();
	        session.close();
	    }

	    public void deleteHospital(int id) {

	        Session session = HibernateUtil.getSessionFactory().openSession();
	        Transaction tx = session.beginTransaction();

	        Product product = session.get(Product.class, id);

	        session.delete(product);

	        tx.commit();
	        session.close();
	    }
	}
}
