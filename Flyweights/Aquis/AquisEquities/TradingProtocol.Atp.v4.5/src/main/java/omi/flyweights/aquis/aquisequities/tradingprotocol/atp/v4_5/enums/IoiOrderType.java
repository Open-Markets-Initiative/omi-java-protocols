package omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_5.enums;

/**
 * IOI order type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum IoiOrderType {

    /**
     * Mid pegged (AMP)
     */
    MID_PEGGED((short) 12),

    /**
     * Aquis Vwap Match
     */
    AQUIS_VWAP_MATCH((short) 17),

    /**
     * Targeted Aquis Vwap Match
     */
    TARGETED_AQUIS_VWAP_MATCH((short) 18),

    /**
     * Reserved
     */
    RESERVED((short) 20);

    private static final IoiOrderType[] BY_WIRE = new IoiOrderType[256];

    static {
        for (IoiOrderType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    IoiOrderType(short wire) {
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
    public static IoiOrderType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
