package omi.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.enums;

import java.util.Optional;

/**
 * Defines the InstrumentType values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InstrumentType {

    /**
     * Futures
     */
    FUTURES('F', "Futures"),

    /**
     * Options On Futures
     */
    OPTIONS_ON_FUTURES('O', "Options On Futures"),

    /**
     * Trade At Settlement Tas
     */
    TRADE_AT_SETTLEMENT_TAS('T', "Trade At Settlement Tas"),

    /**
     * Basis Trade At Index Close Btic
     */
    BASIS_TRADE_AT_INDEX_CLOSE_BTIC('B', "Basis Trade At Index Close Btic");

    private final char wire;

    private final String description;

    InstrumentType(char wire, String description) {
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
    public static Optional<InstrumentType> fromWire(char wire) {
        return switch (wire) {
            case 'F' -> Optional.of(FUTURES);
            case 'O' -> Optional.of(OPTIONS_ON_FUTURES);
            case 'T' -> Optional.of(TRADE_AT_SETTLEMENT_TAS);
            case 'B' -> Optional.of(BASIS_TRADE_AT_INDEX_CLOSE_BTIC);
            default -> Optional.empty();
        };
    }
}
