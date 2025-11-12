package com.sarath;

import com.sarath.entity.Actor;
import com.sarath.entity.Film;
import jakarta.persistence.*;

import java.time.Instant;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("myPersistenceUnit");
        EntityManager em = emf.createEntityManager();
        em.setFlushMode(FlushModeType.COMMIT);
        EntityTransaction transaction = em.getTransaction();
        transaction.begin();
        Actor actor = em.find(Actor.class, 73, LockModeType.PESSIMISTIC_WRITE);
        transaction.commit();
        em.close();
        emf.close();
    }
}
