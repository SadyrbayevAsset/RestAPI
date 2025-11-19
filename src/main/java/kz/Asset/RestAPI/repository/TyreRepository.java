package kz.Asset.RestAPI.repository;

import jakarta.transaction.Transactional;
import kz.Asset.RestAPI.entity.Tyre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Transactional
@Repository
public interface TyreRepository extends JpaRepository<Tyre,Long> {
}
