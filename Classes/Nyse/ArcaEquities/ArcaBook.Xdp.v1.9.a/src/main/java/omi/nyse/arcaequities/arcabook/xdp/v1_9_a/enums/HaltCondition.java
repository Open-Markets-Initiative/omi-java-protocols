package omi.nyse.arcaequities.arcabook.xdp.v1_9_a.enums;

import java.util.Optional;

/**
 * Halt Condition
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum HaltCondition {

    /**
     * Not applicable
     */
    NOT_APPLICABLE(' ', "Not applicable"),

    /**
     * Security not delayed/halted
     */
    SECURITY_NOT_DELAYEDHALTED('~', "Security not delayed/halted"),

    /**
     * As of Update
     */
    AS_OF_UPDATE('A', "As of Update"),

    /**
     * News dissemination
     */
    NEWS_DISSEMINATION('D', "News dissemination"),

    /**
     * Order imbalance
     */
    ORDER_IMBALANCE('I', "Order imbalance"),

    /**
     * News pending
     */
    NEWS_PENDING('P', "News pending"),

    /**
     * Due to related security - news dissemination
     */
    DUE_TO_RELATED_SECURITY_NEWS_DISSEMINATION('J', "Due to related security - news dissemination"),

    /**
     * Due to related security - news pending
     */
    DUE_TO_RELATED_SECURITY_NEWS_PENDING('K', "Due to related security - news pending"),

    /**
     * Volatility Trading Pause
     */
    VOLATILITY_TRADING_PAUSE('M', "Volatility Trading Pause"),

    /**
     * Due to related security
     */
    DUE_TO_RELATED_SECURITY('Q', "Due to related security"),

    /**
     * Related security (not used)
     */
    RELATED_SECURITY_NOT_USED('S', "Related security (not used)"),

    /**
     * In view of common
     */
    IN_VIEW_OF_COMMON('V', "In view of common"),

    /**
     * Equipment changeover
     */
    EQUIPMENT_CHANGEOVER('X', "Equipment changeover"),

    /**
     * Sub penny Trading
     */
    SUB_PENNY_TRADING('Y', "Sub penny Trading"),

    /**
     * No open/No resume
     */
    NO_OPEN_NO_RESUME('Z', "No open/No resume");

    private final char wire;

    private final String description;

    HaltCondition(char wire, String description) {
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
    public static Optional<HaltCondition> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(NOT_APPLICABLE);
            case '~' -> Optional.of(SECURITY_NOT_DELAYEDHALTED);
            case 'A' -> Optional.of(AS_OF_UPDATE);
            case 'D' -> Optional.of(NEWS_DISSEMINATION);
            case 'I' -> Optional.of(ORDER_IMBALANCE);
            case 'P' -> Optional.of(NEWS_PENDING);
            case 'J' -> Optional.of(DUE_TO_RELATED_SECURITY_NEWS_DISSEMINATION);
            case 'K' -> Optional.of(DUE_TO_RELATED_SECURITY_NEWS_PENDING);
            case 'M' -> Optional.of(VOLATILITY_TRADING_PAUSE);
            case 'Q' -> Optional.of(DUE_TO_RELATED_SECURITY);
            case 'S' -> Optional.of(RELATED_SECURITY_NOT_USED);
            case 'V' -> Optional.of(IN_VIEW_OF_COMMON);
            case 'X' -> Optional.of(EQUIPMENT_CHANGEOVER);
            case 'Y' -> Optional.of(SUB_PENNY_TRADING);
            case 'Z' -> Optional.of(NO_OPEN_NO_RESUME);
            default -> Optional.empty();
        };
    }
}
