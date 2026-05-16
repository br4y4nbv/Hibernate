package mx.com.gm.test.ciclovida;

import jakarta.persistence.*;
import mx.com.gm.domain.Contacto;

public class Estado2RecuperarObjetoPersistente {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("HibernateJpaPU");
        EntityManager em = emf.createEntityManager();
        
        //Recuperar un objeto de la base de datos
        Contacto contacto = null;
        
        //Se recupera el objeto
        contacto = em.find(Contacto.class, 3);
        
        //Detached
        System.out.println("contacto = " + contacto);
    }
}
