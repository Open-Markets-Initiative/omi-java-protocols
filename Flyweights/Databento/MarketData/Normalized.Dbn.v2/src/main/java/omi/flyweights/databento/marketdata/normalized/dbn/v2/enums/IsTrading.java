package omi.flyweights.databento.marketdata.normalized.dbn.v2.enums;

/**
 * The state of trading in the instrument
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IsTrading {

    /**
     * Not Available
     */
    NOT_AVAILABLE('~'),

    /**
     * No
     */
    NO('N'),

    /**
     * Yes
     */
    YES('Y');

    private static final IsTrading[] BY_WIRE = new IsTrading[256];

    static {
        for (IsTrading value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    IsTrading(char wire) {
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
    public static IsTrading get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
