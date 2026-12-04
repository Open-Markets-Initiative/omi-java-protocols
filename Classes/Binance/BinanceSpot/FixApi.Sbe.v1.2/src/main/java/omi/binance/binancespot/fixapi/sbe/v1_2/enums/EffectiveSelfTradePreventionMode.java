package omi.binance.binancespot.fixapi.sbe.v1_2.enums;

import java.util.Optional;

/**
 * EffectiveSelfTradePreventionMode
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EffectiveSelfTradePreventionMode {

    /**
     * None
     */
    NONE('1', "None"),

    /**
     * ExpireTaker
     */
    EXPIRE_TAKER('2', "ExpireTaker"),

    /**
     * ExpireMaker
     */
    EXPIRE_MAKER('3', "ExpireMaker"),

    /**
     * ExpireBoth
     */
    EXPIRE_BOTH('4', "ExpireBoth"),

    /**
     * Decrement
     */
    DECREMENT('5', "Decrement"),

    /**
     * Transfer
     */
    TRANSFER('6', "Transfer"),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE('~', "NonRepresentable"),

    /**
     * EffectiveSelfTradePreventionMode
     */
    NO_VALUE('0', "EffectiveSelfTradePreventionMode");

    private final char wire;

    private final String description;

    EffectiveSelfTradePreventionMode(char wire, String description) {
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
    public static Optional<EffectiveSelfTradePreventionMode> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(NONE);
            case '2' -> Optional.of(EXPIRE_TAKER);
            case '3' -> Optional.of(EXPIRE_MAKER);
            case '4' -> Optional.of(EXPIRE_BOTH);
            case '5' -> Optional.of(DECREMENT);
            case '6' -> Optional.of(TRANSFER);
            case '~' -> Optional.of(NON_REPRESENTABLE);
            case '0' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
