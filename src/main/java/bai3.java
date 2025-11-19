import java.util.List;

import entity.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

public class bai3 {

	public static void main(String[] args) {
	    EntityManagerFactory factory = Persistence.createEntityManagerFactory("PolyOE");
	    EntityManager em = factory.createEntityManager();

	    String jpql = "SELECT o FROM User o WHERE o.email LIKE :search AND o.admin = :role";
	    TypedQuery<User> query = em.createQuery(jpql, User.class);

	    query.setParameter("search", "%@fpt.edu.vn");
	    query.setParameter("role", false);

	    List<User> list = query.getResultList();

	    list.forEach(user -> {
	        String fullname = user.getFullname();
	        boolean admin = user.isAdmin();
	        System.out.println(fullname + ": " + admin);
	    });

	    em.close();
	    factory.close();
	}


}
