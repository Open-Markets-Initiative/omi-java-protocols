package omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_13.enums;

/**
 * The security type of the instrument.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SecurityType {

    /**
     * Equity
     */
    EQUITY((short) 1),

    /**
     * Debt
     */
    DEBT((short) 2),

    /**
     * Closed End Fund
     */
    CLOSED_END_FUND((short) 3),

    /**
     * Depositary Receipt
     */
    DEPOSITARY_RECEIPT((short) 4),

    /**
     * Exchange Traded Fund
     */
    EXCHANGE_TRADED_FUND((short) 5),

    /**
     * Foreign Listed Security
     */
    FOREIGN_LISTED_SECURITY((short) 6),

    /**
     * Structured Product
     */
    STRUCTURED_PRODUCT((short) 7),

    /**
     * Unit
     */
    UNIT((short) 8),

    /**
     * Warrant
     */
    WARRANT((short) 9),

    /**
     * Unlisted Security
     */
    UNLISTED_SECURITY((short) 52);

    private static final SecurityType[] BY_WIRE = new SecurityType[256];

    static {
        for (SecurityType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SecurityType(short wire) {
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
    public static SecurityType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
