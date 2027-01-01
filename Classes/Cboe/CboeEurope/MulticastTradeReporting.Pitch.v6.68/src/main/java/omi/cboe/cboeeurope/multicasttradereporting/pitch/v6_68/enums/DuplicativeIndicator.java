package omi.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.enums;

import java.util.Optional;

/**
 * MMT Level 5
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DuplicativeIndicator {

    /**
     * Dupl
     */
    DUPLICATIVE_TRADE_REPORT('1', "Dupl"),

    /**
     * Unique Trade Report
     */
    UNIQUE_TRADE_REPORT('-', "Unique Trade Report"),

    /**
     * Igrp
     */
    INTRAGROUP_TRADE('2', "Igrp"),

    /**
     * Dupl Igrp
     */
    DUPLICATIVE_TRADE_REPORT_AND_INTRAGROUP_TRADE('3', "Dupl Igrp"),

    /**
     * Xbdt
     */
    CROSS_BORDER_DUPLICATIVE_TRADE_REPORT('4', "Xbdt"),

    /**
     * Dupl Xbdt
     */
    DUPLICATIVE_AND_CROSS_BORDER_DUPLICATIVE_TRADE_REPORT('5', "Dupl Xbdt"),

    /**
     * Dupl Xbdt Igrp
     */
    DUPLICATIVE_AND_CROSS_BORDER_DUPLICATIVE_TRADE_REPORT_AND_INTRAGROUP_TRADE('6', "Dupl Xbdt Igrp"),

    /**
     * Xbdt Igrp
     */
    CROSS_BORDER_DUPLICATIVE_TRADE_REPORT_AND_INTRAGROUP_TRADE('7', "Xbdt Igrp");

    private final char wire;

    private final String description;

    DuplicativeIndicator(char wire, String description) {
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
    public static Optional<DuplicativeIndicator> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(DUPLICATIVE_TRADE_REPORT);
            case '-' -> Optional.of(UNIQUE_TRADE_REPORT);
            case '2' -> Optional.of(INTRAGROUP_TRADE);
            case '3' -> Optional.of(DUPLICATIVE_TRADE_REPORT_AND_INTRAGROUP_TRADE);
            case '4' -> Optional.of(CROSS_BORDER_DUPLICATIVE_TRADE_REPORT);
            case '5' -> Optional.of(DUPLICATIVE_AND_CROSS_BORDER_DUPLICATIVE_TRADE_REPORT);
            case '6' -> Optional.of(DUPLICATIVE_AND_CROSS_BORDER_DUPLICATIVE_TRADE_REPORT_AND_INTRAGROUP_TRADE);
            case '7' -> Optional.of(CROSS_BORDER_DUPLICATIVE_TRADE_REPORT_AND_INTRAGROUP_TRADE);
            default -> Optional.empty();
        };
    }
}
