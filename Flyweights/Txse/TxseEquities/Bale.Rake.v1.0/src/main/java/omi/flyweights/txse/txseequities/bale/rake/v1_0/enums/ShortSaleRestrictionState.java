package omi.flyweights.txse.txseequities.bale.rake.v1_0.enums;

/**
 * Enum ShortSaleRestrictionState. Short sale restriction state under SEC Rule 201.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum ShortSaleRestrictionState {

    /**
     * No short sale restriction in effect (CTA: Space, UTP: 0).
     */
    NONE((byte) 0),

    /**
     * Restriction activated intra-day (CTA: A, UTP: 1).
     */
    ACTIVATED((byte) 1),

    /**
     * Restriction carried over from previous trading day (CTA: C, UTP: 2).
     */
    CONTINUED((byte) 2),

    /**
     * Restriction deactivated intra-day (CTA: D).
     */
    DEACTIVATED((byte) 3),

    /**
     * Restriction in effect, status unchanged from previous close (CTA: E).
     */
    IN_EFFECT((byte) 4);

    private static final ShortSaleRestrictionState[] BY_WIRE = new ShortSaleRestrictionState[256];

    static {
        for (ShortSaleRestrictionState value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    ShortSaleRestrictionState(byte wire) {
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
    public static ShortSaleRestrictionState get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
