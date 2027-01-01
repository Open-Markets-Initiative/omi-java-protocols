package omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.enums;

import java.util.Optional;

/**
 * Latest auction market status available at the workstation
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AuctionMarketStatus {

    /**
     * PreOpen, only for the normal market
     */
    PREOPEN((short) 0, "PreOpen, only for the normal market"),

    /**
     * Open
     */
    OPEN((short) 1, "Open"),

    /**
     * Closed
     */
    CLOSED((short) 2, "Closed"),

    /**
     * Preopen ended; chapter 3 describes this value as Suspended
     */
    PREOPEN_ENDED((short) 3, "Preopen ended; chapter 3 describes this value as Suspended");

    private final short wire;

    private final String description;

    AuctionMarketStatus(short wire, String description) {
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
    public static Optional<AuctionMarketStatus> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(PREOPEN);
            case 1 -> Optional.of(OPEN);
            case 2 -> Optional.of(CLOSED);
            case 3 -> Optional.of(PREOPEN_ENDED);
            default -> Optional.empty();
        };
    }
}
