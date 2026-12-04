package omi.jse.itac.marketdata.mitch.v4_07.enums;

import java.util.Optional;

/**
 * Settlement method of the underlying contract. Contains only spaces if the instrument has no settlement method. Derivative market data groups only.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SettlementMethod {

    /**
     * No Settlement Method
     */
    NO_SETTLEMENT_METHOD(' ', "No Settlement Method"),

    /**
     * Cash
     */
    CASH('C', "Cash"),

    /**
     * Physical
     */
    PHYSICAL('P', "Physical");

    private final char wire;

    private final String description;

    SettlementMethod(char wire, String description) {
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
    public static Optional<SettlementMethod> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(NO_SETTLEMENT_METHOD);
            case 'C' -> Optional.of(CASH);
            case 'P' -> Optional.of(PHYSICAL);
            default -> Optional.empty();
        };
    }
}
