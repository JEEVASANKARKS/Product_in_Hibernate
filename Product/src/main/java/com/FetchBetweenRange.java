package com;

import java.util.*;

import jakarta.persistence.*;

public class FetchBetweenRange {

	public static void main(String[] args) {
		EntityManagerFactory emf= Persistence.createEntityManagerFactory("dev");
		EntityManager em=emf.createEntityManager();
		
		Query q= em.createQuery("select e from product e");
		
		List<product> l=q.getResultList();
		
//		System.out.println(l);
		
		for(product p : l) {
			System.out.println(p);
		}
		
	}

}
