package mx.com.gm.test.ciclovida;

import jakarta.persistence.*;
import mx.com.gm.domain.Contacto;

public class Estado4EliminarObjeto {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("HibernateJpaPU");
        EntityManager em = emf.createEntityManager();
        
        //Recuperar un objeto de la base de datos
        Contacto contacto = null;
        
        //Se recupera el objeto
        //1. Estado Transitivo
        contacto = em.find(Contacto.class, 3);

        //2. Se inicia la transaccion
        em.getTransaction().begin();
        
        //3. remove
        em.remove(em.merge(contacto));
        
        em.getTransaction().commit();
        
        //4. Transitivo
        System.out.println("contacto = " + contacto);
    }
}
