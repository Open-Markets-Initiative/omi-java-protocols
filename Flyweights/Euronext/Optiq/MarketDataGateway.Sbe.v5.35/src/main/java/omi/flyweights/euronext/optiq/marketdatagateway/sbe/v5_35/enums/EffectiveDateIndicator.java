package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_35.enums;

/**
 * effectiveDateIndicator
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum EffectiveDateIndicator {

    /**
     * Seller_declaration_is_received_on_the_cur_trading_session_day
     */
    SELLER_DECLARATION_IS_RECEIVED_ON_THE_CUR_TRADING_SESSION_DAY((short) 0),

    /**
     * Seller_declaration_received_before_the_cur_trading_session_day
     */
    SELLER_DECLARATION_RECEIVED_BEFORE_THE_CUR_TRADING_SESSION_DAY((short) 1),

    /**
     * effectiveDateIndicator
     */
    NO_VALUE((short) 255);

    private static final EffectiveDateIndicator[] BY_WIRE = new EffectiveDateIndicator[256];

    static {
        for (EffectiveDateIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    EffectiveDateIndicator(short wire) {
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
    public static EffectiveDateIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
