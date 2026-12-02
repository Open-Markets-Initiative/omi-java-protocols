package omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.enums;

/**
 * Reason the trade was broken (see Broken Trade Reasons).
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Reason {

    /**
     * Supervisory The Trade Was Manually Broken By The Exchange
     */
    SUPERVISORY_THE_TRADE_WAS_MANUALLY_BROKEN_BY_THE_EXCHANGE('S'),

    /**
     * Amended
     */
    AMENDED('A');

    private static final Reason[] BY_WIRE = new Reason[256];

    static {
        for (Reason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Reason(char wire) {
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
    public static Reason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
