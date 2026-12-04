package omi.hkex.hkexderivatives.combinedrefresh.omd.v2_3.enums;

import java.util.Optional;

/**
 * Status of the THM
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ThmStatus {

    /**
     * Trading Halted
     */
    TRADING_HALTED((short) 0, "Trading Halted");

    private final short wire;

    private final String description;

    ThmStatus(short wire, String description) {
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
    public static Optional<ThmStatus> fromWire(short wire) {
        return wire == 0 ? Optional.of(TRADING_HALTED) : Optional.empty();
    }
}
