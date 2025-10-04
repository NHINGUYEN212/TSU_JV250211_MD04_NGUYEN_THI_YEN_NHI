package com.ra.final_exam_javaweb.repository;

import com.ra.final_exam_javaweb.model.entity.Flight;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import java.util.List;

@Repository
public class FlightRepository {

    @PersistenceContext
    private EntityManager entityManager;

//    1 lay danh sach
    public List<Flight> findAll(String searchName) {
        StringBuilder hql = new StringBuilder("from Flight where 1=1");
        if(searchName != null && !searchName.isEmpty()){
            hql.append(" and lower(flightName) like lower(:searchName)");
        }
        Query query = entityManager.createQuery(hql.toString(), Flight.class);
        if(searchName != null && !searchName.isEmpty()){
            query.setParameter("searchName", "%"+searchName.toLowerCase()+"%");
        }
        return query.getResultList();
    }
//  2 Tim kiem theo dia diem
    public Flight findByStartAndEnd(String start, String end) {
        try {
           return entityManager.createQuery("from Flight where startingPoint = :start and destination = :end", Flight.class)
                   .setParameter("start", start)
                   .setParameter("end", end)
                   .getSingleResult();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

//    Tim theo id
    public Flight findById(int id) {
        return entityManager.find(Flight.class, id);
    }

    public void save(Flight flight) {
        entityManager.persist(flight);
    }

    public void update(Flight flight) {
        entityManager.merge(flight);
    }
}
