package omi.lseg.lse24.level2incrementalrecovery.gtp.v2_0.enums;

import java.util.Optional;

/**
 * Market Identification Code (MIC) of the venue where the transaction was executed
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum VenueOfExecution {

    /**
     * Xloe London Stock Exchange 24
     */
    XLOE_LONDON_STOCK_EXCHANGE_24((short) 26, "Xloe London Stock Exchange 24");

    private final short wire;

    private final String description;

    VenueOfExecution(short wire, String description) {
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
    public static Optional<VenueOfExecution> fromWire(short wire) {
        return wire == 26 ? Optional.of(XLOE_LONDON_STOCK_EXCHANGE_24) : Optional.empty();
    }
}
