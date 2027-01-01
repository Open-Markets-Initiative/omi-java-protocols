package omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.enums;

import java.util.Optional;

/**
 * Whether the security may be traded
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PermittedToTrade {

    /**
     * Listed But Not Permitted To Trade
     */
    LISTED_BUT_NOT_PERMITTED_TO_TRADE((short) 0, "Listed But Not Permitted To Trade"),

    /**
     * Permitted To Trade
     */
    PERMITTED_TO_TRADE((short) 1, "Permitted To Trade"),

    /**
     * Trading allowed only in case of outage at Bse
     */
    BSE_LISTED((short) 2, "Trading allowed only in case of outage at Bse");

    private final short wire;

    private final String description;

    PermittedToTrade(short wire, String description) {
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
    public static Optional<PermittedToTrade> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(LISTED_BUT_NOT_PERMITTED_TO_TRADE);
            case 1 -> Optional.of(PERMITTED_TO_TRADE);
            case 2 -> Optional.of(BSE_LISTED);
            default -> Optional.empty();
        };
    }
}
