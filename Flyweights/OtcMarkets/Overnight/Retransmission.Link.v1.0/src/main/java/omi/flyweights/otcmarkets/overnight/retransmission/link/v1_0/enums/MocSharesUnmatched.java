package omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.enums;

/**
 * Indicates if any MOC shares are left unmatched.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MocSharesUnmatched {

    /**
     * Buy MOC shares not matched.
     */
    BUY_MOC_NOT_MATCHED('B'),

    /**
     * Sell MOC shares not matched.
     */
    SELL_MOC_NOT_MATCHED('S'),

    /**
     * no MOC shares not matched.
     */
    NO_MOC_UNMATCHED('O');

    private static final MocSharesUnmatched[] BY_WIRE = new MocSharesUnmatched[256];

    static {
        for (MocSharesUnmatched value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MocSharesUnmatched(char wire) {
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
    public static MocSharesUnmatched get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
