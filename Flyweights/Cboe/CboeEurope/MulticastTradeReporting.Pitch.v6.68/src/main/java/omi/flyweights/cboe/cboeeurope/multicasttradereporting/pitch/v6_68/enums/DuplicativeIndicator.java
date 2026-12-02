package omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.enums;

/**
 * MMT Level 5
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DuplicativeIndicator {

    /**
     * Duplicative Trade Report
     */
    DUPLICATIVE_TRADE_REPORT('1'),

    /**
     * Unique Trade Report
     */
    UNIQUE_TRADE_REPORT('-'),

    /**
     * Igrp
     */
    IGRP('2'),

    /**
     * Dupl Igrp
     */
    DUPL_IGRP('3'),

    /**
     * Xbdt
     */
    XBDT('4'),

    /**
     * Dupl Xbdt
     */
    DUPL_XBDT('5'),

    /**
     * Dupl Xbdt Igrp
     */
    DUPL_XBDT_IGRP('6'),

    /**
     * Xbdt Igrp
     */
    XBDT_IGRP('7');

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
