package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_16.enums;

/**
 * guaranteeIndicator
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum GuaranteeIndicator {

    /**
     * This_instrument_is_not_guaranteed
     */
    THIS_INSTRUMENT_IS_NOT_GUARANTEED((short) 0),

    /**
     * This_instrument_is_guaranteed
     */
    THIS_INSTRUMENT_IS_GUARANTEED((short) 1),

    /**
     * This_instrument_is_not_clearable
     */
    THIS_INSTRUMENT_IS_NOT_CLEARABLE((short) 2),

    /**
     * Guaranteed_Cleared_Borrowing_Lending_Service
     */
    GUARANTEED_CLEARED_BORROWING_LENDING_SERVICE((short) 8),

    /**
     * guaranteeIndicator
     */
    NO_VALUE((short) 255);

    private static final GuaranteeIndicator[] BY_WIRE = new GuaranteeIndicator[256];

    static {
        for (GuaranteeIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    GuaranteeIndicator(short wire) {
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
    public static GuaranteeIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
