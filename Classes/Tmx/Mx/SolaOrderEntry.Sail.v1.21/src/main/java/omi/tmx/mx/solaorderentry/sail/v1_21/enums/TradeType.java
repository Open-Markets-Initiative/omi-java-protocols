package omi.tmx.mx.solaorderentry.sail.v1_21.enums;

import java.util.Optional;

/**
 * Identifies the origin of the Trade: F = Traded during continuous trading following FIFO algorithm M = Trade entered by MOD O = Traded during opening
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeType {

    /**
     * Traded During Continuous Trading Following Fifo Algorithm
     */
    TRADED_DURING_CONTINUOUS_TRADING_FOLLOWING_FIFO_ALGORITHM('F', "Traded During Continuous Trading Following Fifo Algorithm"),

    /**
     * Trade Entered By Mod
     */
    TRADE_ENTERED_BY_MOD('M', "Trade Entered By Mod"),

    /**
     * Traded During Opening
     */
    TRADED_DURING_OPENING('O', "Traded During Opening");

    private final char wire;

    private final String description;

    TradeType(char wire, String description) {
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
    public static Optional<TradeType> fromWire(char wire) {
        return switch (wire) {
            case 'F' -> Optional.of(TRADED_DURING_CONTINUOUS_TRADING_FOLLOWING_FIFO_ALGORITHM);
            case 'M' -> Optional.of(TRADE_ENTERED_BY_MOD);
            case 'O' -> Optional.of(TRADED_DURING_OPENING);
            default -> Optional.empty();
        };
    }
}
