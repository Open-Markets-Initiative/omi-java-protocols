package omi.flyweights.eurex.t7.eti.fbe.v13_0.enums;

/**
 * Defines the InstrAttribType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum InstrAttribType {

    /**
     * Variable rate
     */
    VARIABLE_RATE((short) 5),

    /**
     * Coupon rate
     */
    COUPON_RATE((short) 100),

    /**
     * Offset to the variable coupon rate
     */
    OFFSET_TO_THE_VARIABLE_COUPON_RATE((short) 101),

    /**
     * Swap Customer 1
     */
    SWAP_CUSTOMER_1((short) 102),

    /**
     * Swap Customer 2
     */
    SWAP_CUSTOMER_2((short) 103),

    /**
     * Cash Basket Reference
     */
    CASH_BASKET_REFERENCE((short) 104),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final InstrAttribType[] BY_WIRE = new InstrAttribType[256];

    static {
        for (InstrAttribType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    InstrAttribType(short wire) {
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
    public static InstrAttribType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
