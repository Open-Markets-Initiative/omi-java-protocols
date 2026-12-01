package omi.lseg.tradeecho.mifid2posttraderecovery.gtp.v24_4.enums;

import java.util.Optional;

/**
 * Duplicative Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DuplicativeIndicator {

    /**
     * Duplicative Trade Report Dupl
     */
    DUPLICATIVE_TRADE_REPORT_DUPL('1', "Duplicative Trade Report Dupl"),

    /**
     * Intra Group Trade Igrp
     */
    INTRA_GROUP_TRADE_IGRP('2', "Intra Group Trade Igrp"),

    /**
     * Duplicative Trade Report Dupl And Intra Group Trade Igrp
     */
    DUPLICATIVE_TRADE_REPORT_DUPL_AND_INTRA_GROUP_TRADE_IGRP('3', "Duplicative Trade Report Dupl And Intra Group Trade Igrp"),

    /**
     * Cross Border Duplicative Trade Report Xbdt
     */
    CROSS_BORDER_DUPLICATIVE_TRADE_REPORT_XBDT('4', "Cross Border Duplicative Trade Report Xbdt"),

    /**
     * Duplicative Trade Report Dupl And Cross Border Duplicative Trade Report Xbdt
     */
    DUPLICATIVE_TRADE_REPORT_DUPL_AND_CROSS_BORDER_DUPLICATIVE_TRADE_REPORT_XBDT('5', "Duplicative Trade Report Dupl And Cross Border Duplicative Trade Report Xbdt"),

    /**
     * Duplicative Trade Report Dupl And Intra Group Trade Igrp And Cross Border Duplicative Trade Report Xbdt
     */
    DUPLICATIVE_TRADE_REPORT_DUPL_AND_INTRA_GROUP_TRADE_IGRP_AND_CROSS_BORDER_DUPLICATIVE_TRADE_REPORT_XBDT('6', "Duplicative Trade Report Dupl And Intra Group Trade Igrp And Cross Border Duplicative Trade Report Xbdt"),

    /**
     * Intra Group Trade Igrp And Cross Border Duplicative Trade Report Xbdt
     */
    INTRA_GROUP_TRADE_IGRP_AND_CROSS_BORDER_DUPLICATIVE_TRADE_REPORT_XBDT('7', "Intra Group Trade Igrp And Cross Border Duplicative Trade Report Xbdt"),

    /**
     * Unique Trade Report
     */
    UNIQUE_TRADE_REPORT('-', "Unique Trade Report");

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
            case '1' -> Optional.of(DUPLICATIVE_TRADE_REPORT_DUPL);
            case '2' -> Optional.of(INTRA_GROUP_TRADE_IGRP);
            case '3' -> Optional.of(DUPLICATIVE_TRADE_REPORT_DUPL_AND_INTRA_GROUP_TRADE_IGRP);
            case '4' -> Optional.of(CROSS_BORDER_DUPLICATIVE_TRADE_REPORT_XBDT);
            case '5' -> Optional.of(DUPLICATIVE_TRADE_REPORT_DUPL_AND_CROSS_BORDER_DUPLICATIVE_TRADE_REPORT_XBDT);
            case '6' -> Optional.of(DUPLICATIVE_TRADE_REPORT_DUPL_AND_INTRA_GROUP_TRADE_IGRP_AND_CROSS_BORDER_DUPLICATIVE_TRADE_REPORT_XBDT);
            case '7' -> Optional.of(INTRA_GROUP_TRADE_IGRP_AND_CROSS_BORDER_DUPLICATIVE_TRADE_REPORT_XBDT);
            case '-' -> Optional.of(UNIQUE_TRADE_REPORT);
            default -> Optional.empty();
        };
    }
}
