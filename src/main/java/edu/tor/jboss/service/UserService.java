package edu.tor.jboss.service;

import edu.tor.jboss.dto.UserVO;
import edu.tor.jboss.model.Order;
import edu.tor.jboss.model.*;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.criteria.*;
import java.util.ArrayList;
import java.util.List;

/**
 * User: tor
 * Date: 17.03.2026
 * Time: 19:14
 */
@Stateless
public class UserService {
    @PersistenceContext
    private EntityManager em;

    public UserService() {
    }

    UserService(EntityManager em) {
        this.em = em;
    }

    public List<UserVO> findUsers(
            String name,
            Long departmentId,
            Long categoryId) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<UserVO> cq = cb.createQuery(UserVO.class);
        Root<User> user = cq.from(User.class);
        Join<User, Department> d = user.join(User_.department);
        Join<User, Order> o = user.join(User_.orders);
        Join<Order, Product> p = o.join(Order_.product);
        Join<Product, Category> c = p.join(Product_.category);
        List<Predicate> predicates = new ArrayList<Predicate>();
        if (name != null) {
            predicates.add(cb.equal(user.get(User_.name), name));
        }
        if (departmentId != null) {
            predicates.add(cb.equal(d.get(Department_.id), departmentId));
        }
        if (categoryId != null) {
            predicates.add(cb.equal(c.get(Category_.id), categoryId));
        }
        if (predicates.isEmpty()) {
            predicates.add(cb.isNotNull(user.get(User_.name)));
        }
        cq.select(cb.construct(
                UserVO.class,
                user.get(User_.id),
                user.get(User_.name),
                d.get(Department_.name),
                c.get(Category_.name)
        ));
        cq.where(cb.and(predicates.toArray(new Predicate[0])));
        cq.distinct(true);
        return em.createQuery(cq).getResultList();
    }

    public List<User> findUsers(String name) {

        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<User> cq = cb.createQuery(User.class);

        Root<User> user = cq.from(User.class);
        Join<User, Order> o = user.join("orders", JoinType.LEFT);
        Join<Order, Product> p = o.join("product", JoinType.LEFT);
        Join<Product, Category> c = p.join("category", JoinType.LEFT);

        List<Predicate> predicates = new ArrayList<Predicate>();

        if (name != null) {
            predicates.add(cb.equal(user.get("name"), name));
        }

        cq.select(user).distinct(true);

        if (!predicates.isEmpty()) {
            cq.where(cb.and(predicates.toArray(new Predicate[0])));
        }

        return em.createQuery(cq).getResultList();
    }
}
