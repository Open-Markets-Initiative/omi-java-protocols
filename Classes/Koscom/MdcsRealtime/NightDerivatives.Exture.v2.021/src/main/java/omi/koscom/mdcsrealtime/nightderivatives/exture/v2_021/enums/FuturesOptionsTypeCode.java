package omi.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * 0: N/A C: Call Options F: Futures P: Put Options.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum FuturesOptionsTypeCode {

    /**
     * N/A
     */
    NOT_APPLICABLE('0', "N/A"),

    /**
     * Call Options
     */
    CALL_OPTIONS('C', "Call Options"),

    /**
     * Futures
     */
    FUTURES('F', "Futures"),

    /**
     * Put Options
     */
    PUT_OPTIONS('P', "Put Options");

    private final char wire;

    private final String description;

    FuturesOptionsTypeCode(char wire, String description) {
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
    public static Optional<FuturesOptionsTypeCode> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(NOT_APPLICABLE);
            case 'C' -> Optional.of(CALL_OPTIONS);
            case 'F' -> Optional.of(FUTURES);
            case 'P' -> Optional.of(PUT_OPTIONS);
            default -> Optional.empty();
        };
    }
}
