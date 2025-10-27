package com;

import jakarta.persistence.*;

public class Update {

	public static void main(String[] args) {
		
		EntityManagerFactory emf= Persistence.createEntityManagerFactory("dev");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		
		product e=em.find(product.class, 1);
		
		if(e!=null) {
			e.setPrice(800.0);
			
			et.begin();
			em.merge(e);
			et.commit();
			System.out.println("Data updated");
		}
		else {
			System.out.println("Id is Not Found !!");
		}
	}

}
