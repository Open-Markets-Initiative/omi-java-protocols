package omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.enums;

import java.util.Optional;

/**
 * Settlement type of the order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SettlementType {

    /**
     * T 0 Settlement
     */
    T0_SETTLEMENT('0', "T 0 Settlement"),

    /**
     * T 1 Settlement
     */
    T1_SETTLEMENT('1', "T 1 Settlement"),

    /**
     * T 2 Settlement
     */
    T2_SETTLEMENT('2', "T 2 Settlement");

    private final char wire;

    private final String description;

    SettlementType(char wire, String description) {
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
    public static Optional<SettlementType> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(T0_SETTLEMENT);
            case '1' -> Optional.of(T1_SETTLEMENT);
            case '2' -> Optional.of(T2_SETTLEMENT);
            default -> Optional.empty();
        };
    }
}
