package omi.sse.ssesecurities.mdgw.is120.v0_63.enums;

import java.util.Optional;

/**
 * Security type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TickbytickMarketDataMessageSecuritytype {

    /**
     * Bonds (non-matched trading)
     */
    BONDS_NONMATCHED_TRADING((short) 13, "Bonds (non-matched trading)");

    private final short wire;

    private final String description;

    TickbytickMarketDataMessageSecuritytype(short wire, String description) {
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
    public static Optional<TickbytickMarketDataMessageSecuritytype> fromWire(short wire) {
        return wire == 13 ? Optional.of(BONDS_NONMATCHED_TRADING) : Optional.empty();
    }
}
