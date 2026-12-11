package be.erobillard.amiral.api.models.space.requests;

import org.hibernate.validator.constraints.Length;
import org.jspecify.annotations.NonNull;

public record CreateSpaceRequest (
        @NonNull @Length(max = 355) String name
){}
