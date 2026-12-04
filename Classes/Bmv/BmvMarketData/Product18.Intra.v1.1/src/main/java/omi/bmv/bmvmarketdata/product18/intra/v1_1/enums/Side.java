package omi.bmv.bmvmarketdata.product18.intra.v1_1.enums;

import java.util.Optional;

/**
 * O - Buy, 1 - Sell
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum Side {

    /**
     * O - Buy (the document prints the letter O)
     */
    BUY((byte) 0, "O - Buy (the document prints the letter O)"),

    /**
     * Sell
     */
    SELL((byte) 1, "Sell");

    private final byte wire;

    private final String description;

    Side(byte wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public byte wire() {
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
    public static Optional<Side> fromWire(byte wire) {
        return switch (wire) {
            case 0 -> Optional.of(BUY);
            case 1 -> Optional.of(SELL);
            default -> Optional.empty();
        };
    }
}
