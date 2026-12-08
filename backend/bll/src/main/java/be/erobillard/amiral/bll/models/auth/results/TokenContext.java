package be.erobillard.amiral.bll.models.auth.results;

public record TokenContext(
        long userId,
        int versionId
) {}
