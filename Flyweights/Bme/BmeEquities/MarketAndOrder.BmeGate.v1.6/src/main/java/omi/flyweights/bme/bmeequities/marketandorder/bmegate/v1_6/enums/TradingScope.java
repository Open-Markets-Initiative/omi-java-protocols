package omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums;

/**
 * Trading Scope
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingScope {

    /**
     * Valencia
     */
    VALENCIA((short) 1),

    /**
     * Bilbao
     */
    BILBAO((short) 2),

    /**
     * Valencia And Bilbao
     */
    VALENCIA_AND_BILBAO((short) 3),

    /**
     * Barcelona
     */
    BARCELONA((short) 4),

    /**
     * Valencia And Barcelona
     */
    VALENCIA_AND_BARCELONA((short) 5),

    /**
     * Bilbao And Barcelona
     */
    BILBAO_AND_BARCELONA((short) 6),

    /**
     * Valencia Bilbao And Barcelona
     */
    VALENCIA_BILBAO_AND_BARCELONA((short) 7),

    /**
     * Madrid
     */
    MADRID((short) 8),

    /**
     * Valencia And Madrid
     */
    VALENCIA_AND_MADRID((short) 9),

    /**
     * Bilbao And Madrid
     */
    BILBAO_AND_MADRID((short) 10),

    /**
     * Valencia Bilbao And Madrid
     */
    VALENCIA_BILBAO_AND_MADRID((short) 11),

    /**
     * Barcelona And Madrid
     */
    BARCELONA_AND_MADRID((short) 12),

    /**
     * Valencia Barcelona And Madrid
     */
    VALENCIA_BARCELONA_AND_MADRID((short) 13),

    /**
     * Bilbao Barcelona And Madrid
     */
    BILBAO_BARCELONA_AND_MADRID((short) 14),

    /**
     * Valencia Bilbao Barcelona And Madrid
     */
    VALENCIA_BILBAO_BARCELONA_AND_MADRID((short) 15);

    private static final TradingScope[] BY_WIRE = new TradingScope[256];

    static {
        for (TradingScope value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradingScope(short wire) {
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
    public static TradingScope get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
