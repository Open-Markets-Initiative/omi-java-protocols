package omi.qse.qsecash.marketdata.xdp.v2_6.enums;

import java.util.Optional;

/**
 * If the trade took place during the opening auction or during the core session
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OpeningTradeIndicator {

    /**
     * Opening
     */
    OPENING('O', "Opening"),

    /**
     * Core Session
     */
    CORE_SESSION('S', "Core Session");

    private final char wire;

    private final String description;

    OpeningTradeIndicator(char wire, String description) {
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
    public static Optional<OpeningTradeIndicator> fromWire(char wire) {
        return switch (wire) {
            case 'O' -> Optional.of(OPENING);
            case 'S' -> Optional.of(CORE_SESSION);
            default -> Optional.empty();
        };
    }
}
