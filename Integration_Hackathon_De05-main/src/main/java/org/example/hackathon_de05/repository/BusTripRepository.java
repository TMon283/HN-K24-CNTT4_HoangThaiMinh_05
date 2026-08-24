package org.example.hackathon_de05.repository;

import org.example.hackathon_de05.model.entity.BusRoute;
import org.example.hackathon_de05.model.entity.BusTrip;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface BusTripRepository extends JpaRepository<BusTrip, Long> {
    BusTrip findBusTripsByName(String name);
    List<BusTrip> findBusTripsByBusRoute(BusRoute busRoute);
}
