package omi.flyweights.txse.txseequities.seed.rake.v1_0.enums;

/**
 * Enum RestatementReason.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum RestatementReason {

    /**
     * A new displayed slice of a reserve order has been added to the displayed book.
     */
    RESERVE_REPLENISHED((byte) 1),

    /**
     * A reprice-eligible order has been repriced to a new price.
     */
    REPRICED((byte) 2),

    /**
     * Orders staged awaiting the result of the auction with unfilled residual have been reinstated into continuous book.
     */
    POST_AUCTION((byte) 3);

    private static final RestatementReason[] BY_WIRE = new RestatementReason[256];

    static {
        for (RestatementReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    RestatementReason(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static RestatementReason get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
