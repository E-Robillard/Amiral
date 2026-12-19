package be.erobillard.amiral.bll.models.utils;

public record OccurrenceRange(long nMin, long nMax) {
    public static final OccurrenceRange EMPTY = new OccurrenceRange(0, -1);
}
