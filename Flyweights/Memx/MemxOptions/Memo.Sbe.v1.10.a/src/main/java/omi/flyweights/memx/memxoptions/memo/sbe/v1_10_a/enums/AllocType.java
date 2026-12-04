package omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums;

/**
 * Specifies the purpose or type of Allocation message.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AllocType {

    /**
     * PostTradeEdit
     */
    POST_TRADE_EDIT((short) 100),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255);

    private static final AllocType[] BY_WIRE = new AllocType[256];

    static {
        for (AllocType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    AllocType(short wire) {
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
    public static AllocType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
