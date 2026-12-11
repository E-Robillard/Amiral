package be.erobillard.amiral.api.models.space.responses;

import be.erobillard.amiral.bll.models.space.results.SpaceItemResult;

public record SpaceItemResponse(
        Long id,
        String name
) {
    public static SpaceItemResponse fromResult(SpaceItemResult result) {
        return new SpaceItemResponse(result.id(), result.name());
    }
}
