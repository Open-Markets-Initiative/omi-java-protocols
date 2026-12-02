package omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.enums;

/**
 * Capacity of the RFQ.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderCapacity {

    /**
     * Matched Principal Mtch
     */
    MATCHED_PRINCIPAL_MTCH((short) 1),

    /**
     * Dealing On Own Account Deal
     */
    DEALING_ON_OWN_ACCOUNT_DEAL((short) 2),

    /**
     * Any Other Trading Capacity Aotc
     */
    ANY_OTHER_TRADING_CAPACITY_AOTC((short) 3);

    private static final OrderCapacity[] BY_WIRE = new OrderCapacity[256];

    static {
        for (OrderCapacity value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OrderCapacity(short wire) {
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
    public static OrderCapacity get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
