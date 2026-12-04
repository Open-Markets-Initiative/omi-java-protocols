package omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.enums;

/**
 * Capacity of the order.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum Capacity {

    /**
     * Matched Principal Mtch
     */
    MATCHED_PRINCIPAL_MTCH((byte) 1),

    /**
     * Dealing On Own Account Deal
     */
    DEALING_ON_OWN_ACCOUNT_DEAL((byte) 2),

    /**
     * Any Other Trading Capacity Aotc
     */
    ANY_OTHER_TRADING_CAPACITY_AOTC((byte) 3);

    private static final Capacity[] BY_WIRE = new Capacity[256];

    static {
        for (Capacity value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    Capacity(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static Capacity get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
