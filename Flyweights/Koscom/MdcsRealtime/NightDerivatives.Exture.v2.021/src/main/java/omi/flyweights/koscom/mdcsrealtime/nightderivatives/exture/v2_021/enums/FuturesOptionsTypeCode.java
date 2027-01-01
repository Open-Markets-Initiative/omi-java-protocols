package omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums;

/**
 * 0: N/A C: Call Options F: Futures P: Put Options.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum FuturesOptionsTypeCode {

    /**
     * N/A
     */
    NOT_APPLICABLE('0'),

    /**
     * Call Options
     */
    CALL_OPTIONS('C'),

    /**
     * Futures
     */
    FUTURES('F'),

    /**
     * Put Options
     */
    PUT_OPTIONS('P');

    private static final FuturesOptionsTypeCode[] BY_WIRE = new FuturesOptionsTypeCode[256];

    static {
        for (FuturesOptionsTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    FuturesOptionsTypeCode(char wire) {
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
    public static FuturesOptionsTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
