package com.example.data;

import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;


// Suodattaminen Criteria API
@Repository
public class SupplySearchRepository {

    // Tietokanta
    private final EntityManager entityManager;

    //Konstruktori
    public SupplySearchRepository(EntityManager entityManager) {
        this.entityManager = entityManager;
    }


    // Tarvikkeiden haku
    public List<Supply> search(String name,
                               String manufacturer,
                               Integer quantity,
                               LocalDate startDate,
                               LocalDate endDate,
                               Long categoryId,
                               String categoryName,
                               String keyword) {

        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Supply> query = cb.createQuery(Supply.class);
        Root<Supply> root = query.from(Supply.class);
        List<Predicate> predicates = new ArrayList<>();

        // Nimen perusteella
        if (name != null && !name.isBlank()) {

            predicates.add(cb.like(
                    cb.lower(root.get("name")),
                    "%" + name.toLowerCase() + "%"
            ));
        }

        // Valmistajan perusteella
        if (manufacturer != null && !manufacturer.isBlank()) {

            predicates.add(cb.like(
                    cb.lower(root.get("manufacturer")),
                    "%" + manufacturer.toLowerCase() + "%"
            ));
        }


        // Hakusanalla
        if (keyword != null && !keyword.isBlank()) {

            // tekstihaku
            String pattern = "%" + keyword.toLowerCase() + "%";

            // tarvikkeen nimi
            Predicate namePredicate = cb.like(
                    cb.lower(root.get("name")), pattern
            );

            // valmistaja
            Predicate manufacturerPredicate = cb.like(
                    cb.lower(root.get("manufacturer")), pattern
            );

            // yhdistetään OR toiminnalla
            predicates.add(cb.or(
                    namePredicate, manufacturerPredicate
            ));
        }






        // Vähimmäismäärän perusteella
        if (quantity != null) {

            predicates.add(cb.greaterThanOrEqualTo(
                    root.<Integer>get("quantity"), quantity
            ));
        }

        // Tilauspäivän alaraja
        if (startDate != null) {

            predicates.add(cb.greaterThanOrEqualTo(
                    root.<LocalDate>get("orderDate"), startDate
            ));
        }

        // Tilauspäivän yläraja
        if (endDate != null) {

            predicates.add(cb.lessThanOrEqualTo(
                    root.<LocalDate>get("orderDate"), endDate
            ));
        }


        // Suodatus kategorian perusteella JOINin avulla
        if (categoryId != null ||
                (categoryName != null && !categoryName.isBlank())) {

            // Yhdistetään Supply ja Category entiteetit
            Join<Supply, Category> categoryJoin =
                    root.join("category", JoinType.INNER);

            // Suodatus kategorian idn perusteella
            if (categoryId != null) {

                predicates.add(cb.equal(
                        categoryJoin.get("id"), categoryId
                ));
            }

            // Suodatus kategorian nimen perusteella
            if (categoryName != null && !categoryName.isBlank()) {

                predicates.add(cb.like(
                        cb.lower(categoryJoin.get("name")),
                        "%" + categoryName.toLowerCase() + "%"
                ));
            }
        }

        // Yhdistetään annetut ehdot
        query.select(root);

        query.where(predicates.toArray(new Predicate[0]));

        return entityManager.createQuery(query).getResultList();


    }

}
