package omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums;

/**
 * 1: Bid_Upper Limit 2: Bid_Lower Limit 3: Ask_Upper Limit 4: Ask_Lower Limit.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AllocationTypeCode {

    /**
     * Bid Upper Limit
     */
    BID_UPPER_LIMIT('1'),

    /**
     * Bid Lower Limit
     */
    BID_LOWER_LIMIT('2'),

    /**
     * Ask Upper Limit
     */
    ASK_UPPER_LIMIT('3'),

    /**
     * Ask Lower Limit
     */
    ASK_LOWER_LIMIT('4');

    private static final AllocationTypeCode[] BY_WIRE = new AllocationTypeCode[256];

    static {
        for (AllocationTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AllocationTypeCode(char wire) {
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
    public static AllocationTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
