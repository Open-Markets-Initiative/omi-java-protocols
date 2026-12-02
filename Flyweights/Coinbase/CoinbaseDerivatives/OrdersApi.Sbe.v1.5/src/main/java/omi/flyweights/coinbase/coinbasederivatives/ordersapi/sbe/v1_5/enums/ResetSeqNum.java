package omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_5.enums;

/**
 * resetSeqNum
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum ResetSeqNum {

    /**
     * FALSE
     */
    FALSE((byte) 0),

    /**
     * TRUE
     */
    TRUE((byte) 1);

    private static final ResetSeqNum[] BY_WIRE = new ResetSeqNum[256];

    static {
        for (ResetSeqNum value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    ResetSeqNum(byte wire) {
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
    public static ResetSeqNum get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
