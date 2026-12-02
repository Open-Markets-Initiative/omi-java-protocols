package omi.flyweights.txse.txseequities.bale.rake.v1_0.enums;

/**
 * Whether this trade is exempt from Reg NMS Rule 611 trade-through protection (CTA/UTP sale condition category/level 2).
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum TradeThroughExemptionReason {

    /**
     * No trade-through exemption.
     */
    NONE((byte) 0),

    /**
     * Intermarket Sweep Order (ISO) (CTA/UTP: 'F').
     */
    INTERMARKET_SWEEP((byte) 1);

    private static final TradeThroughExemptionReason[] BY_WIRE = new TradeThroughExemptionReason[256];

    static {
        for (TradeThroughExemptionReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    TradeThroughExemptionReason(byte wire) {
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
    public static TradeThroughExemptionReason get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
