package be.erobillard.amiral.api.cron;

import be.erobillard.amiral.bll.services.InvitationService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component @RequiredArgsConstructor
public class InvitationCron {

    private final InvitationService invitationService;

    @Scheduled(fixedDelay = 300_000)
    @Transactional
    public void run() {
        invitationService.markOutdated();
    }
}