package omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_8.enums;

/**
 * Expanded MessageType, by which additional subcategories of a MessageType assign different functionalities based on each specific definition.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MsgTypeExt {

    /**
     * Same Product As The Original Order Input
     */
    SAME_PRODUCT_AS_THE_ORIGINAL_ORDER_INPUT((short) 0),

    /**
     * Single Leg Order With A Numeric Product Serial Number
     */
    SINGLE_LEG_ORDER_WITH_A_NUMERIC_PRODUCT_SERIAL_NUMBER((short) 1),

    /**
     * Single Leg Order With A Textual Product Symbol
     */
    SINGLE_LEG_ORDER_WITH_A_TEXTUAL_PRODUCT_SYMBOL((short) 2),

    /**
     * Multi Leg Order With A Numeric Product Serial Number
     */
    MULTI_LEG_ORDER_WITH_A_NUMERIC_PRODUCT_SERIAL_NUMBER((short) 3),

    /**
     * Multi Leg Order With A Textual Product Symbol
     */
    MULTI_LEG_ORDER_WITH_A_TEXTUAL_PRODUCT_SYMBOL((short) 4),

    /**
     * Unexpected Error Record
     */
    UNEXPECTED_ERROR_RECORD((short) 255);

    private static final MsgTypeExt[] BY_WIRE = new MsgTypeExt[256];

    static {
        for (MsgTypeExt value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MsgTypeExt(short wire) {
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
    public static MsgTypeExt get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
