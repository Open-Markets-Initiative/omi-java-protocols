package omi.binance.binancespot.fixapi.sbe.v1_2.enums;

import java.util.Optional;

/**
 * ContingencyType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ContingencyTypeOptional {

    /**
     * OneCancelsTheOther
     */
    ONE_CANCELS_THE_OTHER((short) 1, "OneCancelsTheOther"),

    /**
     * OneTriggersTheOther
     */
    ONE_TRIGGERS_THE_OTHER((short) 2, "OneTriggersTheOther"),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE((short) 254, "NonRepresentable"),

    /**
     * ContingencyType
     */
    NO_VALUE((short) 255, "ContingencyType");

    private final short wire;

    private final String description;

    ContingencyTypeOptional(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<ContingencyTypeOptional> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(ONE_CANCELS_THE_OTHER);
            case 2 -> Optional.of(ONE_TRIGGERS_THE_OTHER);
            case 254 -> Optional.of(NON_REPRESENTABLE);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
