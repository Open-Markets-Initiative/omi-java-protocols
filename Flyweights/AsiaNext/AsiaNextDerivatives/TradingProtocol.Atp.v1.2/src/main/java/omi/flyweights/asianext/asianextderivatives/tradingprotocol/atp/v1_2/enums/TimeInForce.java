package omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.enums;

/**
 * Time in force
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TimeInForce {

    /**
     * Order Add Extended only; mandatory when orderType = 16 (RFQ Quote)
     */
    DAY((short) 1),

    /**
     * Fill or Kill (FOK)
     */
    FILL_OR_KILL((short) 2),

    /**
     * Immediate or Cancel (IOC)
     */
    IMMEDIATE_OR_CANCEL((short) 3),

    /**
     * Good Till Date (GTD), Order Add Extended only
     */
    GOOD_TILL_DATE((short) 4);

    private static final TimeInForce[] BY_WIRE = new TimeInForce[256];

    static {
        for (TimeInForce value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TimeInForce(short wire) {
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
    public static TimeInForce get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
