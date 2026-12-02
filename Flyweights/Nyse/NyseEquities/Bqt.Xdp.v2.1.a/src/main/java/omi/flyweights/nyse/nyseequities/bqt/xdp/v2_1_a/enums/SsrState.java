package omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.enums;

/**
 * The current SSR state, which this msg updates if the Security Status field contains an SSR Code. Valid
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SsrState {

    /**
     * No Short Sale Restriction in Effect
     */
    NO_SHORT_SALE_RESTRICTION_IN_EFFECT('~'),

    /**
     * Short Sale Restriction in Effect
     */
    SHORT_SALE_RESTRICTION_IN_EFFECT('E'),

    /**
     * NULL (0x00), default when the field is not populated
     */
    NO_VALUE('0');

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
