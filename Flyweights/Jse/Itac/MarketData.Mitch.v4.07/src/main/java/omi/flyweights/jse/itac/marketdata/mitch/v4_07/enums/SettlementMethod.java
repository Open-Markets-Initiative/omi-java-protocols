package omi.flyweights.jse.itac.marketdata.mitch.v4_07.enums;

/**
 * Settlement method of the underlying contract. Contains only spaces if the instrument has no settlement method. Derivative market data groups only.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SettlementMethod {

    /**
     * No Settlement Method
     */
    NO_SETTLEMENT_METHOD(' '),

    /**
     * Cash
     */
    CASH('C'),

    /**
     * Physical
     */
    PHYSICAL('P');

    private static final SettlementMethod[] BY_WIRE = new SettlementMethod[256];

    static {
        for (SettlementMethod value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SettlementMethod(char wire) {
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
    public static SettlementMethod get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
