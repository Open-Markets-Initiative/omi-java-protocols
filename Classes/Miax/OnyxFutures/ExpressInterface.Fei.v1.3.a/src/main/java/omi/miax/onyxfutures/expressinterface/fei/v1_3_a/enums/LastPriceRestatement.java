package omi.miax.onyxfutures.expressinterface.fei.v1_3_a.enums;

import java.util.Optional;

/**
 * Final Trade Price Restatement for a TAS or BTIC Trade
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LastPriceRestatement {

    /**
     * Final Trade Price For Tasbtic Trade
     */
    FINAL_TRADE_PRICE_FOR_TASBTIC_TRADE('Y', "Final Trade Price For Tasbtic Trade"),

    /**
     * Not Applicable
     */
    NOT_APPLICABLE('N', "Not Applicable");

    private final char wire;

    private final String description;

    LastPriceRestatement(char wire, String description) {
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
    public static Optional<LastPriceRestatement> fromWire(char wire) {
        return switch (wire) {
            case 'Y' -> Optional.of(FINAL_TRADE_PRICE_FOR_TASBTIC_TRADE);
            case 'N' -> Optional.of(NOT_APPLICABLE);
            default -> Optional.empty();
        };
    }
}
