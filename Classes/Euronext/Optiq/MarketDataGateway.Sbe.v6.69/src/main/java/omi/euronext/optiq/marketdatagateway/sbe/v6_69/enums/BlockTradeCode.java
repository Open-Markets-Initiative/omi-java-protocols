package omi.euronext.optiq.marketdatagateway.sbe.v6_69.enums;

import java.util.Optional;

/**
 * blockTradeCode
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BlockTradeCode {

    /**
     * Block_Trade
     */
    BLOCK_TRADE('B', "Block_Trade"),

    /**
     * Regular_trade_or_Negotiated_deal
     */
    REGULAR_TRADE_OR_NEGOTIATED_DEAL('N', "Regular_trade_or_Negotiated_deal"),

    /**
     * Undefined
     */
    UNDEFINED('-', "Undefined"),

    /**
     * blockTradeCode
     */
    NO_VALUE('0', "blockTradeCode");

    private final char wire;

    private final String description;

    BlockTradeCode(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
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
    public static Optional<BlockTradeCode> fromWire(char wire) {
        return switch (wire) {
            case 'B' -> Optional.of(BLOCK_TRADE);
            case 'N' -> Optional.of(REGULAR_TRADE_OR_NEGOTIATED_DEAL);
            case '-' -> Optional.of(UNDEFINED);
            case '0' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
