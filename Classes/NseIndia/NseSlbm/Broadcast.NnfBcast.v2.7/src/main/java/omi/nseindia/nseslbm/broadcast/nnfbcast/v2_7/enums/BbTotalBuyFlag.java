package omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.enums;

import java.util.Optional;

/**
 * Whether there is a buy back order on the buy side
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BbTotalBuyFlag {

    /**
     * No buy back order on the buy side
     */
    NO_BUY_BACK_ORDER((short) 0, "No buy back order on the buy side"),

    /**
     * A buy back order on the buy side
     */
    BUY_BACK_ORDER((short) 1, "A buy back order on the buy side");

    private final short wire;

    private final String description;

    BbTotalBuyFlag(short wire, String description) {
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
    public static Optional<BbTotalBuyFlag> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NO_BUY_BACK_ORDER);
            case 1 -> Optional.of(BUY_BACK_ORDER);
            default -> Optional.empty();
        };
    }
}
