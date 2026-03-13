package com.klef.fsad.exam;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo {
	public static void main(String[] args) {
		SessionFactory sf = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
		Session s = sf.openSession();
		Transaction tx = s.beginTransaction();
		
		Transport transport = new Transport();
		transport.setName("Raju");
		transport.setDate("13-3-26");
		transport.setStatus("Travelling via Car");
		s.persist(transport);
		tx.commit();
		
		//like wise we should add records one by one.
		
		String hql = "from Transport";
		Query<Transport>  query = s.createQuery(hql, Transport.class);
		List<Transport> result = query.getResultList();
		for(Transport t : result) {
			System.out.println(t.getName() + "\t" +  t.getDate() + "\t" + t.getStatus() + "\t" + t.getId());
			
		}
		s.close();
		sf.close();
		
	}

}
