package omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.enums;

/**
 * MatchType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MatchType {

    /**
     * OnePartyTradeReport
     */
    ONE_PARTY_TRADE_REPORT('1'),

    /**
     * AutoMatch
     */
    AUTO_MATCH('4'),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE('~'),

    /**
     * MatchType
     */
    NO_VALUE('0');

    private static final MatchType[] BY_WIRE = new MatchType[256];

    static {
        for (MatchType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MatchType(char wire) {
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
    public static MatchType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
