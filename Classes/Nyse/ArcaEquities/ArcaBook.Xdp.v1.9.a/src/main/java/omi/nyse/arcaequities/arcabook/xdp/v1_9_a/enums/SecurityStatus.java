package omi.nyse.arcaequities.arcabook.xdp.v1_9_a.enums;

import java.util.Optional;

/**
 * Halt Status Codes and Short Sale Restriction Codes. Note: For NYSE Arca, only the following values are valid: '4', '5' and 'E'.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SecurityStatus {

    /**
     * Opening Delay
     */
    OPENING_DELAY('3', "Opening Delay"),

    /**
     * Trading Halt
     */
    TRADING_HALT('4', "Trading Halt"),

    /**
     * Resume
     */
    RESUME('5', "Resume"),

    /**
     * No open/no resume
     */
    NO_OPENNO_RESUME('6', "No open/no resume"),

    /**
     * Short Sale Restriction Activated (Day 1)
     */
    SHORT_SALE_RESTRICTION_ACTIVATED_DAY_1('A', "Short Sale Restriction Activated (Day 1)"),

    /**
     * Short Sale Restriction Continued (Day 2)
     */
    SHORT_SALE_RESTRICTION_CONTINUED_DAY_2('C', "Short Sale Restriction Continued (Day 2)"),

    /**
     * Short Sale Restriction Deactivated
     */
    SHORT_SALE_RESTRICTION_DEACTIVATED('D', "Short Sale Restriction Deactivated"),

    /**
     * No Short Sale in Effect. Only in the event of a prior day correction/cancel affecting the Short Sale Restriction
     */
    NO_SHORT_SALE_IN_EFFECT('~', "No Short Sale in Effect. Only in the event of a prior day correction/cancel affecting the Short Sale Restriction"),

    /**
     * Short Sale restriction in Effect. Only in the event of a prior day correction/cancel affecting the Short Sale Restriction
     */
    SHORT_SALE_RESTRICTION_IN_EFFECT('E', "Short Sale restriction in Effect. Only in the event of a prior day correction/cancel affecting the Short Sale Restriction");

    private final char wire;

    private final String description;

    SecurityStatus(char wire, String description) {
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
    public static Optional<SecurityStatus> fromWire(char wire) {
        return switch (wire) {
            case '3' -> Optional.of(OPENING_DELAY);
            case '4' -> Optional.of(TRADING_HALT);
            case '5' -> Optional.of(RESUME);
            case '6' -> Optional.of(NO_OPENNO_RESUME);
            case 'A' -> Optional.of(SHORT_SALE_RESTRICTION_ACTIVATED_DAY_1);
            case 'C' -> Optional.of(SHORT_SALE_RESTRICTION_CONTINUED_DAY_2);
            case 'D' -> Optional.of(SHORT_SALE_RESTRICTION_DEACTIVATED);
            case '~' -> Optional.of(NO_SHORT_SALE_IN_EFFECT);
            case 'E' -> Optional.of(SHORT_SALE_RESTRICTION_IN_EFFECT);
            default -> Optional.empty();
        };
    }
}
