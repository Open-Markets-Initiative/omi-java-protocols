package omi.aquis.aquisequities.tradingprotocol.atp.v2_10_3.enums;

import java.util.Optional;

/**
 * Short code for party 3, as qualified by tableSelect3
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum ShortCode3 {

    /**
     * NONE (no client ID)
     */
    NONE(0x0L, "NONE (no client ID)"),

    /**
     * AGGR (aggregated)
     */
    AGGR(0x1L, "AGGR (aggregated)"),

    /**
     * PNAL (pending allocation)
     */
    PNAL(0x2L, "PNAL (pending allocation)"),

    /**
     * CLIENT (order instructed by client)
     */
    CLIENT(0x3L, "CLIENT (order instructed by client)");

    private final long wire;

    private final String description;

    ShortCode3(long wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public long wire() {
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
    public static Optional<ShortCode3> fromWire(long wire) {
        if (wire == 0L) {
            return Optional.of(NONE);
        }
        if (wire == 1L) {
            return Optional.of(AGGR);
        }
        if (wire == 2L) {
            return Optional.of(PNAL);
        }
        if (wire == 3L) {
            return Optional.of(CLIENT);
        }
        return Optional.empty();
    }
}
