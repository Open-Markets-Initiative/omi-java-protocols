package omi.flyweights.nasdaq.ntxoptions.cti.itch.v1_3.enums;

/**
 * Liquidity indicator. Additional alphanumeric values may be added in the future and should be considered as potential valid values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Liquidity {

    /**
     * Add
     */
    ADD('A'),

    /**
     * Remove
     */
    REMOVE('R'),

    /**
     * Order Exposure Alerted (Flash Order)
     */
    ORDER_EXPOSURE_ALERTED('J'),

    /**
     * Executed against a Flash Order
     */
    EXECUTED_AGAINST_A_FLASH_ORDER('K'),

    /**
     * Opening Trade Customer to Customer (not available on PHLX XL)
     */
    OPENING_TRADE_CUSTOMER_TO_CUSTOMER('F'),

    /**
     * Opening Trade (not available on PHLX XL)
     */
    OPENING_TRADE('O'),

    /**
     * None (not applicable)
     */
    NONE('N');

    private static final Liquidity[] BY_WIRE = new Liquidity[256];

    static {
        for (Liquidity value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Liquidity(char wire) {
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
    public static Liquidity get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
