package mg.yoan.newasa.endpoint.event.consumer.model;

import mg.yoan.newasa.PojaGenerated;
import mg.yoan.newasa.endpoint.event.model.PojaEvent;

@PojaGenerated
public record TypedEvent(String typeName, PojaEvent payload) {}
