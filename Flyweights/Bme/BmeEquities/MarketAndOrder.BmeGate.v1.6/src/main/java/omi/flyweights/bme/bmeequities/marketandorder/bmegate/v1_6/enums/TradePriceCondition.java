package omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums;

/**
 * MMT 3.8
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradePriceCondition {

    /**
     * Plain Vanilla Trade
     */
    PLAIN_VANILLA_TRADE(' '),

    /**
     * Non Price Forming Trade Formerly Defined As A Technical Trade Npft
     */
    NON_PRICE_FORMING_TRADE_FORMERLY_DEFINED_AS_A_TECHNICAL_TRADE_NPFT('5'),

    /**
     * Trade not Contributing to the Price Discovery Process (formerly defined as a Technical Trade) "TNCP" to be discontinued as of 1st January 2024
     */
    TRADE_NOT_CONTRIBUTING_TO_PRICE_DISCOVERY_TNCP('6');

    private static final TradePriceCondition[] BY_WIRE = new TradePriceCondition[256];

    static {
        for (TradePriceCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradePriceCondition(char wire) {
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
    public static TradePriceCondition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
