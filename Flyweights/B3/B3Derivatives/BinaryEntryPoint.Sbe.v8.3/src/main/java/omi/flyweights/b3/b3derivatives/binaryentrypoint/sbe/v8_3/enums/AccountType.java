package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.enums;

/**
 * accountType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AccountType {

    /**
     * REMOVE_ACCOUNT_INFORMATION
     */
    REMOVE_ACCOUNT_INFORMATION((short) 38),

    /**
     * REGULAR_ACCOUNT
     */
    REGULAR_ACCOUNT((short) 39),

    /**
     * accountType
     */
    NO_VALUE((short) 0);

    private static final AccountType[] BY_WIRE = new AccountType[256];

    static {
        for (AccountType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    AccountType(short wire) {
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
    public static AccountType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
