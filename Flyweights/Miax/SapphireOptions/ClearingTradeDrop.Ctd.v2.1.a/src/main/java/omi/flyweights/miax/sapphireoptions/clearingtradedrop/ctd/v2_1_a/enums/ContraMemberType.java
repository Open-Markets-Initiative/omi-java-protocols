package omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums;

/**
 * Member Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ContraMemberType {

    /**
     * Option leg: Electronic Exchange Member (EEM)
     */
    ELECTRONIC_EXCHANGE_MEMBER('E'),

    /**
     * Option leg: Market Maker
     */
    MARKET_MAKER('M'),

    /**
     * Option leg: Routing Broker
     */
    ROUTING_BROKER('R'),

    /**
     * Option leg: Floor Broker
     */
    FLOOR_BROKER('B'),

    /**
     * Option leg: Floor Market Maker
     */
    FLOOR_MARKET_MAKER('F'),

    /**
     * Option leg: ‘*’ (asterisk) = downgraded for older version
     */
    DOWNGRADED_FOR_OLDER_VERSION('*'),

    /**
     * Stock leg: ‘ ‘ (space) = Not applicable
     */
    NOT_APPLICABLE(' ');

    private static final ContraMemberType[] BY_WIRE = new ContraMemberType[256];

    static {
        for (ContraMemberType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ContraMemberType(char wire) {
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
    public static ContraMemberType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
