package omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums;

/**
 * Reference Trading Venue
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ReferenceTradingVenue {

    /**
     * Valencia
     */
    VALENCIA('1'),

    /**
     * Bilbao
     */
    BILBAO('2'),

    /**
     * Barcelona
     */
    BARCELONA('4'),

    /**
     * Madrid
     */
    MADRID('8');

    private static final ReferenceTradingVenue[] BY_WIRE = new ReferenceTradingVenue[256];

    static {
        for (ReferenceTradingVenue value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ReferenceTradingVenue(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static ReferenceTradingVenue get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
