package omi.flyweights.databento.marketdata.normalized.dbn.v3.enums;

/**
 * The state of short sell restrictions for the instrument
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IsShortSellRestricted {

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

    private static final IsShortSellRestricted[] BY_WIRE = new IsShortSellRestricted[256];

    static {
        for (IsShortSellRestricted value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    IsShortSellRestricted(char wire) {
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
    public static IsShortSellRestricted get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
