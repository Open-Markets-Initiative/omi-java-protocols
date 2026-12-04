package omi.flyweights.gpw.bondspot.bonds.xdp.v6_8.enums;

/**
 * The type of this message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * This message informs about the accrued interest for bonds and mortgage- backed bonds
     */
    ACCRUED_INTEREST_MESSAGE(601),

    /**
     * This message informs about the interest for settlement day for bonds and mortgage-backed bonds
     */
    INTEREST_FOR_SETTLEMENT_DAY_MESSAGE(602),

    /**
     * This message informs about the values of particular types of yield to maturity (YTM)
     */
    YIELD_TO_MATURITY_MESSAGE(603);

    private static final MessageType[] VALUES = values();

    private final int wire;

    MessageType(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MessageType get(int wire) {
        for (MessageType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
