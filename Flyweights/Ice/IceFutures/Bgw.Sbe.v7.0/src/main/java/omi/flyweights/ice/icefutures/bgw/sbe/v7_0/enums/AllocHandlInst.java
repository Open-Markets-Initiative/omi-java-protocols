package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums;

/**
 * allocHandlInst
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AllocHandlInst {

    /**
     * Average price transaction
     */
    APT('A'),

    /**
     * Give up
     */
    G('G'),

    /**
     * allocHandlInst
     */
    NO_VALUE('0');

    private static final AllocHandlInst[] BY_WIRE = new AllocHandlInst[256];

    static {
        for (AllocHandlInst value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AllocHandlInst(char wire) {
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
    public static AllocHandlInst get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
