package be.erobillard.amiral.bll.models.space.results;

import be.erobillard.amiral.dl.entities.Space;

public record SpaceItemResult(
        Long id,
        String name
) {
    public static SpaceItemResult fromSpace(Space space) {
        return new SpaceItemResult(space.getId(), space.getName());
    }
}
