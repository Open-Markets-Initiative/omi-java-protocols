package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_33.enums;

/**
 * securityCondition
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SecurityCondition {

    /**
     * Normal
     */
    NORMAL('O'),

    /**
     * Ex_Dividend
     */
    EX_DIVIDEND('D'),

    /**
     * Ex_Cap
     */
    EX_CAP('C'),

    /**
     * Ex_Rights
     */
    EX_RIGHTS('R'),

    /**
     * Ex_Entitlement
     */
    EX_ENTITLEMENT('E'),

    /**
     * Dealings_temporarily_suspended
     */
    DEALINGS_TEMPORARILY_SUSPENDED('S'),

    /**
     * Not_Listed
     */
    NOT_LISTED('N'),

    /**
     * securityCondition
     */
    NO_VALUE('0');

    private static final SecurityCondition[] BY_WIRE = new SecurityCondition[256];

    static {
        for (SecurityCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SecurityCondition(char wire) {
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
    public static SecurityCondition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
