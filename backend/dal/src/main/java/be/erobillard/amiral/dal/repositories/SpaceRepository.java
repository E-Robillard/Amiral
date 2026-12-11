package be.erobillard.amiral.dal.repositories;

import be.erobillard.amiral.dl.entities.Space;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SpaceRepository extends JpaRepository<Space, Long> {

    @Query("select m.space from Membership m where m.user.id = :userId order by m.createdAt asc")
    List<Space> listSpaceFromUserId(@Param("userId") Long userId);

}
