package omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v24_4.enums;

/**
 * Duplicative Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DuplicativeIndicator {

    /**
     * Duplicative Trade Report Dupl
     */
    DUPLICATIVE_TRADE_REPORT_DUPL('1'),

    /**
     * Intra Group Trade Igrp
     */
    INTRA_GROUP_TRADE_IGRP('2'),

    /**
     * Duplicative Trade Report Dupl And Intra Group Trade Igrp
     */
    DUPLICATIVE_TRADE_REPORT_DUPL_AND_INTRA_GROUP_TRADE_IGRP('3'),

    /**
     * Cross Border Duplicative Trade Report Xbdt
     */
    CROSS_BORDER_DUPLICATIVE_TRADE_REPORT_XBDT('4'),

    /**
     * Duplicative Trade Report Dupl And Cross Border Duplicative Trade Report Xbdt
     */
    DUPLICATIVE_TRADE_REPORT_DUPL_AND_CROSS_BORDER_DUPLICATIVE_TRADE_REPORT_XBDT('5'),

    /**
     * Duplicative Trade Report Dupl And Intra Group Trade Igrp And Cross Border Duplicative Trade Report Xbdt
     */
    DUPLICATIVE_TRADE_REPORT_DUPL_AND_INTRA_GROUP_TRADE_IGRP_AND_CROSS_BORDER_DUPLICATIVE_TRADE_REPORT_XBDT('6'),

    /**
     * Intra Group Trade Igrp And Cross Border Duplicative Trade Report Xbdt
     */
    INTRA_GROUP_TRADE_IGRP_AND_CROSS_BORDER_DUPLICATIVE_TRADE_REPORT_XBDT('7'),

    /**
     * Unique Trade Report
     */
    UNIQUE_TRADE_REPORT('-');

    private static final DuplicativeIndicator[] BY_WIRE = new DuplicativeIndicator[256];

    static {
        for (DuplicativeIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DuplicativeIndicator(char wire) {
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
    public static DuplicativeIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
