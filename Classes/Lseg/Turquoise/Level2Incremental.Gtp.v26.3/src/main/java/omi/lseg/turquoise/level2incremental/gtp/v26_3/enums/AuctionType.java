package omi.lseg.turquoise.level2incremental.gtp.v26_3.enums;

import java.util.Optional;

/**
 * Not Applicable to Turquoise
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AuctionType {

    /**
     * Frequent Lit Auctions
     */
    FREQUENT_PERIODIC_AUCTIONS('L', "Frequent Lit Auctions");

    private final char wire;

    private final String description;

    AuctionType(char wire, String description) {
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
    public static Optional<AuctionType> fromWire(char wire) {
        return wire == 'L' ? Optional.of(FREQUENT_PERIODIC_AUCTIONS) : Optional.empty();
    }
}
