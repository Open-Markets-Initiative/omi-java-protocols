package omi.iex.iexoptions.marketdata.sbe.v1_04.enums;

import java.util.Optional;

/**
 * auctionSummaryType
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum AuctionSummaryType {

    /**
     * Opening
     */
    OPENING((byte) 0, "Opening"),

    /**
     * HaltReOpening
     */
    HALT_RE_OPENING((byte) 1, "HaltReOpening");

    private final byte wire;

    private final String description;

    AuctionSummaryType(byte wire, String description) {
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
    public static Optional<AuctionSummaryType> fromWire(byte wire) {
        return switch (wire) {
            case 0 -> Optional.of(OPENING);
            case 1 -> Optional.of(HALT_RE_OPENING);
            default -> Optional.empty();
        };
    }
}
