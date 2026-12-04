package omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.enums;

/**
 * Settlement type
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum SettlType {

    /**
     * Multilateral Netting
     */
    MULTILATERAL_NETTING(103),

    /**
     * Gross Settlement
     */
    GROSS_SETTLEMENT(104);

    private static final SettlType[] VALUES = values();

    private final int wire;

    SettlType(int wire) {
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
    public static SettlType get(int wire) {
        for (SettlType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
