package omi.lseg.lse24.mifid2posttraderecovery.gtp.v1_0.enums;

import java.util.Optional;

/**
 * Indicates whether the report cancels or amends a previous report.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ModificationIndicator {

    /**
     * Trade Cancellation Canc
     */
    TRADE_CANCELLATION_CANC('C', "Trade Cancellation Canc"),

    /**
     * Trade Amendment Amnd
     */
    TRADE_AMENDMENT_AMND('A', "Trade Amendment Amnd"),

    /**
     * New Trade
     */
    NEW_TRADE('-', "New Trade");

    private final char wire;

    private final String description;

    ModificationIndicator(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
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
    public static Optional<ModificationIndicator> fromWire(char wire) {
        return switch (wire) {
            case 'C' -> Optional.of(TRADE_CANCELLATION_CANC);
            case 'A' -> Optional.of(TRADE_AMENDMENT_AMND);
            case '-' -> Optional.of(NEW_TRADE);
            default -> Optional.empty();
        };
    }
}
