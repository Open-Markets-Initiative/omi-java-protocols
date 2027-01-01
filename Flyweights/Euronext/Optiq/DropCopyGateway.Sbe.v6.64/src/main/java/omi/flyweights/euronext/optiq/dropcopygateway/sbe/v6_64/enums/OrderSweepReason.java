package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_64.enums;

/**
 * orderSweepReason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderSweepReason {

    /**
     * DVC_Breached
     */
    DVC_BREACHED((short) 1),

    /**
     * Instrument_not_eligible_for_Dark
     */
    INSTRUMENT_NOT_ELIGIBLE_FOR_DARK((short) 2),

    /**
     * No_full_execution_on_DOB
     */
    NO_FULL_EXECUTION_ON_DOB((short) 3),

    /**
     * orderSweepReason
     */
    NO_VALUE((short) 255);

    private static final OrderSweepReason[] BY_WIRE = new OrderSweepReason[256];

    static {
        for (OrderSweepReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OrderSweepReason(short wire) {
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
    public static OrderSweepReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
