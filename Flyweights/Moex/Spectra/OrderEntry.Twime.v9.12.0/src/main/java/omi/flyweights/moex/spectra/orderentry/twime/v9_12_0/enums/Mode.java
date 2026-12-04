package omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.enums;

/**
 * Mode
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Mode {

    /**
     * DontChangeOrderQty
     */
    DONT_CHANGE_ORDER_QTY((short) 0),

    /**
     * ChangeOrderQty
     */
    CHANGE_ORDER_QTY((short) 1),

    /**
     * CheckOrderQtyAndCancelOrder
     */
    CHECK_ORDER_QTY_AND_CANCEL_ORDER((short) 2),

    /**
     * FixStyleReplace
     */
    FIX_STYLE_REPLACE((short) 3);

    private static final Mode[] BY_WIRE = new Mode[256];

    static {
        for (Mode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Mode(short wire) {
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
    public static Mode get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
