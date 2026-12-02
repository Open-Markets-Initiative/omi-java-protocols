package omi.flyweights.cme.brokertec.ilink3.sbe.v8_4.enums;

/**
 * Average pricing indicator
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AvgPxIndicator {

    /**
     * Average pricing indicator
     */
    NO_VALUE((short) 255),

    /**
     * No Average Pricing
     */
    NO_AVERAGE_PRICING((short) 0),

    /**
     * Trade is part of an Average Price Group Identified by the AvgPxGrp ID
     */
    TRADEISPARTOFAN_AVERAGE_PRICE_GROUP_IDENTIFIEDBYTHE_AVG_PX_GRP_ID((short) 1),

    /**
     * Trade is part of a Notional Value Average Price Group
     */
    TRADEISPARTOFA_NOTIONAL_VALUE_AVERAGE_PRICE_GROUP((short) 3);

    private static final AvgPxIndicator[] BY_WIRE = new AvgPxIndicator[256];

    static {
        for (AvgPxIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    AvgPxIndicator(short wire) {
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
    public static AvgPxIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
