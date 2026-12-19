package be.erobillard.amiral.dal.repositories;

import be.erobillard.amiral.dl.entities.CalendarEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface CalendarRepository extends JpaRepository<CalendarEvent, Long> {

    @Query("""
        select t from CalendarEvent t
        where t.space.id = :spaceId
            and (t.authorId = :userId or not t.isPrivate)
            and t.startDate <= :to
            and (t.endDate >= :from or (
                t.repeat is not null and (t.repeat.repeatUntil is null or t.repeat.repeatUntil >= :from)
            ))
        order by t.startDate asc, t.startTime nulls first, t.endDate asc, t.id asc
    """)
    List<CalendarEvent> findAllCandidateBetween(Long spaceId, Long userId, LocalDate from, LocalDate to);

}
