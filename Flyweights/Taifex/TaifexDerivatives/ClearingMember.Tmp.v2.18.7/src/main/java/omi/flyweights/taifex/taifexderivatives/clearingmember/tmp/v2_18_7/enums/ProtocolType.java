package omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.enums;

/**
 * Source of new order data, distinguishing the protocol the order was placed over.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ProtocolType {

    /**
     * Reserved
     */
    RESERVED((short) 0),

    /**
     * Tmp
     */
    TMP((short) 1),

    /**
     * Fix
     */
    FIX((short) 2);

    private static final ProtocolType[] BY_WIRE = new ProtocolType[256];

    static {
        for (ProtocolType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ProtocolType(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static ProtocolType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
