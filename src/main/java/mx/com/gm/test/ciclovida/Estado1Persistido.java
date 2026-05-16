package mx.com.gm.test.ciclovida;

import jakarta.persistence.*;
import mx.com.gm.domain.Contacto;

public class Estado1Persistido {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("HibernateJpaPU");
        EntityManager em = emf.createEntityManager();
        
        //1. Estado transitivo
        Contacto contacto  = new Contacto();
        contacto.setEmail("clara");
        contacto.setTelefono("330022556");
        
        //2. persistir el objeto
        em.getTransaction().begin();
        
        em.persist(contacto);
        
        em.getTransaction().commit();
        
        //3. Detached (separado de la base de datos)
        System.out.println("contacto = " + contacto);
    }
}
