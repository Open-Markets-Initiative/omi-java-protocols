package omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.enums;

/**
 * Indicates the type of short sale. Will not be used for Buy orders but Sell orders should have this tag populated for MiFID
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ShortSaleType {

    /**
     * Indicates the type of short sale. Will not be used for Buy orders but Sell orders should have this tag populated for MiFID
     */
    NO_VALUE((short) 255),

    /**
     * Long Sell
     */
    LONG_SELL((short) 0),

    /**
     * Short Sale With No Exemption SESH
     */
    SHORT_SALE_WITH_NO_EXEMPTION_SESH((short) 1),

    /**
     * Short Sale With Exemption SSEX
     */
    SHORT_SALE_WITH_EXEMPTION_SSEX((short) 2),

    /**
     * Undisclosed Sell Information Not Available UNDI
     */
    UNDISCLOSED_SELL_INFORMATION_NOT_AVAILABLE_UNDI((short) 3);

    private static final ShortSaleType[] BY_WIRE = new ShortSaleType[256];

    static {
        for (ShortSaleType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ShortSaleType(short wire) {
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
    public static ShortSaleType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
