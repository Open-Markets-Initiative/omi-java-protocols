package omi.flyweights.nyse.amexequities.openbook.xdp.v1_9_a.enums;

/**
 * Trading sessions the order is eligible for. For NYSE and NYSE MKT, only 2 is applicable.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradeSession {

    /**
     * Ok For Morning Hours
     */
    OK_FOR_MORNING_HOURS((short) 1),

    /**
     * Ok For National Hours Core
     */
    OK_FOR_NATIONAL_HOURS_CORE((short) 2),

    /**
     * Ok For Morning And Core
     */
    OK_FOR_MORNING_AND_CORE((short) 3),

    /**
     * Ok For Late Hours
     */
    OK_FOR_LATE_HOURS((short) 4),

    /**
     * Ok For Core And Late
     */
    OK_FOR_CORE_AND_LATE((short) 6),

    /**
     * Ok For Morning Core And Late
     */
    OK_FOR_MORNING_CORE_AND_LATE((short) 7);

    private static final TradeSession[] BY_WIRE = new TradeSession[256];

    static {
        for (TradeSession value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradeSession(short wire) {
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
    public static TradeSession get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
