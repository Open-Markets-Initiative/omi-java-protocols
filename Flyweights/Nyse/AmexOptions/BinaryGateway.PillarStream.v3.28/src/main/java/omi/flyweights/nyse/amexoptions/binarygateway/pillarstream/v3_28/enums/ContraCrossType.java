package omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.enums;

/**
 * Cross type of the contra side
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum ContraCrossType {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE(0),

    /**
     * Price Improvement CUBE
     */
    PRICE_IMPROVEMENT_CUBE(5),

    /**
     * AON CUBE (Solicitation)
     */
    AONCUBE_SOLICITATION(7),

    /**
     * QCC
     */
    QCC(10),

    /**
     * Customer to Customer Cross
     */
    CUSTOMER_TO_CUSTOMER_CROSS(11);

    private static final ContraCrossType[] VALUES = values();

    private final int wire;

    ContraCrossType(int wire) {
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
    public static ContraCrossType get(int wire) {
        for (ContraCrossType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
