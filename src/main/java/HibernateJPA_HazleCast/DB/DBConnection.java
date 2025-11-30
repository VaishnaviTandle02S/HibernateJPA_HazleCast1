package HibernateJPA_HazleCast.DB;

import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class DBConnection {

    private static EntityManagerFactory emf;

    // Singleton - only one EMF object created for entire application
    public static EntityManagerFactory getEntryManagerFactory() {

        if (emf == null) {
            emf = Persistence.createEntityManagerFactory("myPersistenceUnit");
        }
        return emf;
    }
}
