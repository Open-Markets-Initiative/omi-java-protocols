package omi.flyweights.nasdaq.nasdaqcanada.orderentry.ouch.v5_0_1_4.enums;

/**
 * Appendage Id
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderExecutedOptionalField {

    /**
     * Order Executed Optional UserRefIdx Enum
     */
    USERREFIDX((short) 37),

    /**
     * Order Executed Optional ExecuteMatch Enum
     */
    EXECUTEMATCH((short) 38),

    /**
     * Order Executed Optional SecondaryOrderID Enum
     */
    SECONDARYORDERID((short) 40),

    /**
     * Order Executed Optional BrokerPref Enum
     */
    BROKERPREF((short) 42),

    /**
     * Order Executed Optional PrincipalTrade Enum
     */
    PRINCIPALTRADE((short) 13),

    /**
     * Order Executed Optional WashTrade Enum
     */
    WASHTRADE((short) 41),

    /**
     * Order Executed Optional CumRate Enum
     */
    CUMRATE((short) 36);

    private static final OrderExecutedOptionalField[] BY_WIRE = new OrderExecutedOptionalField[256];

    static {
        for (OrderExecutedOptionalField value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OrderExecutedOptionalField(short wire) {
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
    public static OrderExecutedOptionalField get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
