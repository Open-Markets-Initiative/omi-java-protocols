package omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_h.enums;

/**
 * The current SSR state, which this msg updates if the Security Status field contains an SSR Code.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SsrState {

    /**
     * No Short Sale Restriction In Effect
     */
    NO_SHORT_SALE_RESTRICTION_IN_EFFECT('~'),

    /**
     * Short Sale Restriction In Effect
     */
    SHORT_SALE_RESTRICTION_IN_EFFECT('E');

    private static final SsrState[] BY_WIRE = new SsrState[256];

    static {
        for (SsrState value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SsrState(char wire) {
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
    public static SsrState get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
