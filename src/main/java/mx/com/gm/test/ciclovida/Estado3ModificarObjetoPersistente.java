package mx.com.gm.test.ciclovida;

import jakarta.persistence.*;
import mx.com.gm.domain.Contacto;

public class Estado3ModificarObjetoPersistente {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("HibernateJpaPU");
        EntityManager em = emf.createEntityManager();
        
        //Recuperar un objeto de la base de datos
        Contacto contacto = null;
        
        //Se recupera el objeto
        //1. Estado Transitivo
        contacto = em.find(Contacto.class, 3);

        //Se modifica el objeto
        contacto.setEmail("clara@mail.com");
        
        em.getTransaction().begin();
        
        //2. Estado Persistente
        //em.persist(contacto);
        em.merge(contacto);
        
        em.getTransaction().commit();
        
        //3. Detached
        System.out.println("contacto = " + contacto);
    }
}
