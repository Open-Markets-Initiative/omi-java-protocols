package omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums;

/**
 * Handling instruction for the order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum HandlingInst {

    /**
     * Direct Action Order Dao
     */
    DIRECT_ACTION_ORDER_DAO('1'),

    /**
     * Protect And Cancel
     */
    PROTECT_AND_CANCEL('5'),

    /**
     * Protect And Reprice
     */
    PROTECT_AND_REPRICE('6');

    private static final HandlingInst[] BY_WIRE = new HandlingInst[256];

    static {
        for (HandlingInst value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    HandlingInst(char wire) {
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
    public static HandlingInst get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
