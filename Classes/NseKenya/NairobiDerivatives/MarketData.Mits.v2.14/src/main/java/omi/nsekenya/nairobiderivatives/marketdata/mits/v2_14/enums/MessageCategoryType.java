package omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.enums;

import java.util.Optional;

/**
 * Indicates the filter for this news message.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageCategoryType {

    /**
     * General
     */
    GENERAL((short) 1, "General"),

    /**
     * Instrument
     */
    INSTRUMENT((short) 2, "Instrument"),

    /**
     * Sector
     */
    SECTOR((short) 3, "Sector");

    private final short wire;

    private final String description;

    MessageCategoryType(short wire, String description) {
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
    public static Optional<MessageCategoryType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(GENERAL);
            case 2 -> Optional.of(INSTRUMENT);
            case 3 -> Optional.of(SECTOR);
            default -> Optional.empty();
        };
    }
}
