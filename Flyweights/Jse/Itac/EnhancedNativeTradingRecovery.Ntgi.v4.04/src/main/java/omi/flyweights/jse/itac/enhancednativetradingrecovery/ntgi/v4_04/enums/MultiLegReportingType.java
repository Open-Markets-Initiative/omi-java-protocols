package omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.enums;

/**
 * Type of trade
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MultiLegReportingType {

    /**
     * Trade Of Single Instrument
     */
    TRADE_OF_SINGLE_INSTRUMENT((short) 1),

    /**
     * Leg Trade Of A Multi Leg Instrument
     */
    LEG_TRADE_OF_A_MULTI_LEG_INSTRUMENT((short) 2),

    /**
     * Trade Of Multi Leg Instrument
     */
    TRADE_OF_MULTI_LEG_INSTRUMENT((short) 3);

    private static final MultiLegReportingType[] BY_WIRE = new MultiLegReportingType[256];

    static {
        for (MultiLegReportingType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MultiLegReportingType(short wire) {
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
    public static MultiLegReportingType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
