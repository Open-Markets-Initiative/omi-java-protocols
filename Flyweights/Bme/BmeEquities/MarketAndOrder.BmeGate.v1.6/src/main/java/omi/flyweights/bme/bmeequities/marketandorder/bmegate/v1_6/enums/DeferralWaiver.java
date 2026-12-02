package omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums;

/**
 * Deferral Waiver
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DeferralWaiver {

    /**
     * Immediate Publication
     */
    IMMEDIATE_PUBLICATION(' ');

    private static final DeferralWaiver[] BY_WIRE = new DeferralWaiver[256];

    static {
        for (DeferralWaiver value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DeferralWaiver(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static DeferralWaiver get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
