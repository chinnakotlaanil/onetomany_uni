package org.jsp.onetomanyuni.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.jsp.onetomanyuni.dto.Movies;
import org.jsp.onetomanyuni.dto.Netflix;

public class NetflixMovie {

	
public EntityManager getEntityManager() {
	EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("dev");
	return entityManagerFactory.createEntityManager();
}
public void saveNetflix(Netflix netflix) {
	EntityManager entityManager=getEntityManager();
	EntityTransaction entityTransaction=entityManager.getTransaction();
	entityTransaction.begin();
	entityManager.persist(netflix);
	entityTransaction.commit();
  }
public void addToWatchLater(int nId, List<Movies> movies) {
    EntityManager entityManager = getEntityManager();
    EntityTransaction entityTransaction = entityManager.getTransaction();

    Netflix netflix = entityManager.find(Netflix.class, nId);
    if (netflix != null) {
     

        List<Movies> watchLater = netflix.getMovies();
     

        watchLater.addAll(movies);
      netflix.setMovies(watchLater);
        
        entityTransaction.begin();
        entityManager.merge(netflix);
        entityTransaction.commit();
        System.out.println("Movies added to Watch Later cart.");
    } else {
        System.out.println("Netflix user not found");
    }
  }
 public void  addmovie(Movies movies) {
	 EntityManager entityManager=getEntityManager();
	EntityTransaction entityTransaction=entityManager.getTransaction();
	   
		entityManager.persist(movies);
		entityTransaction.commit();
		
 }

}
