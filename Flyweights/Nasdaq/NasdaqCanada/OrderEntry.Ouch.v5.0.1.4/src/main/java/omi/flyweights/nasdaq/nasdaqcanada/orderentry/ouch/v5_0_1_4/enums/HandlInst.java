package omi.flyweights.nasdaq.nasdaqcanada.orderentry.ouch.v5_0_1_4.enums;

/**
 * f = DAO; 1 = OPR Reprice; 5 = OPR Cancel. Default 1
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum HandlInst {

    /**
     * DAO
     */
    DAO('f'),

    /**
     * OPR Reprice
     */
    OPR_REPRICE('1'),

    /**
     * OPR Cancel
     */
    OPR_CANCEL('5');

    private static final HandlInst[] BY_WIRE = new HandlInst[256];

    static {
        for (HandlInst value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    HandlInst(char wire) {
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
    public static HandlInst get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
