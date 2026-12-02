package omi.flyweights.nyse.arcaoptions.deepfeed.pillar.v1_2_m.enums;

/**
 * Customer or Firm capacity specified with the order. Only valid for BOLD (Type = B).
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Capacity {

    /**
     * Na Space Or 0 X 20
     */
    NA_SPACE_OR_0X20(' '),

    /**
     * Customer
     */
    CUSTOMER('0'),

    /**
     * Firm
     */
    FIRM('1'),

    /**
     * Broker Dealer
     */
    BROKER_DEALER('2'),

    /**
     * Market Maker
     */
    MARKET_MAKER('3'),

    /**
     * Away Market Maker
     */
    AWAY_MARKET_MAKER('5'),

    /**
     * Professional Customer
     */
    PROFESSIONAL_CUSTOMER('8');

    private static final Capacity[] BY_WIRE = new Capacity[256];

    static {
        for (Capacity value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Capacity(char wire) {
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
    public static Capacity get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
