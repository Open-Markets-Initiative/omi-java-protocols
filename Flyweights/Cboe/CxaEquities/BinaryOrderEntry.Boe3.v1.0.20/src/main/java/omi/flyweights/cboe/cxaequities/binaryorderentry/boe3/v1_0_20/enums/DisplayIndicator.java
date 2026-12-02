package omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums;

/**
 * Treatment of Post Only orders on entry if creating a locked NBBO
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DisplayIndicator {

    /**
     * Default
     */
    POST_ONLY_ORDERS_WHICH_WOULD_LOCK_THE_NBBO_ON_ENTRY_ARE_ALLOWED_TO_DO_SO('V'),

    /**
     * Cancel Back A Post Only Order On Entry If It Were To Create A Locked Nbbo
     */
    CANCEL_BACK_A_POST_ONLY_ORDER_ON_ENTRY_IF_IT_WERE_TO_CREATE_A_LOCKED_NBBO('R');

    private static final DisplayIndicator[] BY_WIRE = new DisplayIndicator[256];

    static {
        for (DisplayIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DisplayIndicator(char wire) {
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
    public static DisplayIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
