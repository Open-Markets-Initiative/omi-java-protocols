package omi.euronext.optiq.marketdatagateway.sbe.v5_28.enums;

import java.util.Optional;

/**
 * effectiveDateIndicator
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum EffectiveDateIndicator {

    /**
     * Seller_declaration_is_received_on_the_cur_trading_session_day
     */
    SELLER_DECLARATION_IS_RECEIVED_ON_THE_CUR_TRADING_SESSION_DAY((short) 0, "Seller_declaration_is_received_on_the_cur_trading_session_day"),

    /**
     * Seller_declaration_received_before_the_cur_trading_session_day
     */
    SELLER_DECLARATION_RECEIVED_BEFORE_THE_CUR_TRADING_SESSION_DAY((short) 1, "Seller_declaration_received_before_the_cur_trading_session_day"),

    /**
     * effectiveDateIndicator
     */
    NO_VALUE((short) 255, "effectiveDateIndicator");

    private final short wire;

    private final String description;

    EffectiveDateIndicator(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<EffectiveDateIndicator> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(SELLER_DECLARATION_IS_RECEIVED_ON_THE_CUR_TRADING_SESSION_DAY);
            case 1 -> Optional.of(SELLER_DECLARATION_RECEIVED_BEFORE_THE_CUR_TRADING_SESSION_DAY);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
