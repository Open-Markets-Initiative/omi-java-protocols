package omi.flyweights.jpx.tseequities.standard.flex.v19_5.enums;

/**
 * Indicates whether this has changed or not.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CurrentChangeFlag {

    /**
     * Execution Price is higher than last one.
     */
    CHANGED_GOING_UP('1'),

    /**
     * Execution Price is lower than last one.
     */
    CHANGED_GOING_DOWN('2'),

    /**
     * Execution Price is same as last one.
     */
    CHANGED_SAME('3'),

    /**
     * Execution with no last price or ZARABA Close.
     */
    CHANGED_OTHER_THAN_ABOVE('4'),

    /**
     * Space is set when this tag is sent as Backup Information or All-Day Information.
     */
    OTHER_THAN_THE_ABOVE(' ');

    private static final CurrentChangeFlag[] BY_WIRE = new CurrentChangeFlag[256];

    static {
        for (CurrentChangeFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CurrentChangeFlag(char wire) {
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
    public static CurrentChangeFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
