package com;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class FetchById {

	public static void main(String[] args) {
		EntityManagerFactory emf= Persistence.createEntityManagerFactory("dev");
		EntityManager em=emf.createEntityManager();
		
		
		product p=em.find(product.class, 1);
		System.out.println(p);
		product p1=em.find(product.class, 2);
		System.out.println(p1);
		

	}

}
