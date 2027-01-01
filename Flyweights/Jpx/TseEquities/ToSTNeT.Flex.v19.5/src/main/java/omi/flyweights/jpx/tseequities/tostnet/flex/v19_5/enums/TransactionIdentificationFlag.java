package omi.flyweights.jpx.tseequities.tostnet.flex.v19_5.enums;

/**
 * Indicates the identification of the transaction.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TransactionIdentificationFlag {

    /**
     * Day Transaction
     */
    DAY_TRANSACTION('1'),

    /**
     * Ordinary Transaction T 2 Vwap Transaction
     */
    ORDINARY_TRANSACTION_T2_VWAP_TRANSACTION('2'),

    /**
     * Day Transaction Vwap Transaction
     */
    DAY_TRANSACTION_VWAP_TRANSACTION('3'),

    /**
     * A space is also set for a closing price transaction, and for a trading halt and a release from trading halt.
     */
    ORDINARY_TRANSACTION_T2(' '),

    /**
     * Ordinary Transaction T 1
     */
    ORDINARY_TRANSACTION_T1('A'),

    /**
     * Ordinary Transaction T 1 Vwap Transaction
     */
    ORDINARY_TRANSACTION_T1_VWAP_TRANSACTION('B'),

    /**
     * Ordinary Transaction T 3
     */
    ORDINARY_TRANSACTION_T3('C'),

    /**
     * Ordinary Transaction T 3 Vwap Transaction
     */
    ORDINARY_TRANSACTION_T3_VWAP_TRANSACTION('D'),

    /**
     * Ordinary Transaction T 4
     */
    ORDINARY_TRANSACTION_T4('E'),

    /**
     * Ordinary Transaction T 4 Vwap Transaction
     */
    ORDINARY_TRANSACTION_T4_VWAP_TRANSACTION('F'),

    /**
     * Ordinary Transaction T 5
     */
    ORDINARY_TRANSACTION_T5('G'),

    /**
     * Ordinary Transaction T 5 Vwap Transaction
     */
    ORDINARY_TRANSACTION_T5_VWAP_TRANSACTION('H'),

    /**
     * Ordinary Transaction T 6
     */
    ORDINARY_TRANSACTION_T6('I'),

    /**
     * Ordinary Transaction T 6 Vwap Transaction
     */
    ORDINARY_TRANSACTION_T6_VWAP_TRANSACTION('J'),

    /**
     * Ordinary Transaction T 7
     */
    ORDINARY_TRANSACTION_T7('K'),

    /**
     * Ordinary Transaction T 7 Vwap Transaction
     */
    ORDINARY_TRANSACTION_T7_VWAP_TRANSACTION('L'),

    /**
     * Ordinary Transaction T 8
     */
    ORDINARY_TRANSACTION_T8('M'),

    /**
     * Ordinary Transaction T 8 Vwap Transaction
     */
    ORDINARY_TRANSACTION_T8_VWAP_TRANSACTION('N'),

    /**
     * Ordinary Transaction T 9
     */
    ORDINARY_TRANSACTION_T9('O'),

    /**
     * Ordinary Transaction T 9 Vwap Transaction
     */
    ORDINARY_TRANSACTION_T9_VWAP_TRANSACTION('P');

    private static final TransactionIdentificationFlag[] BY_WIRE = new TransactionIdentificationFlag[256];

    static {
        for (TransactionIdentificationFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TransactionIdentificationFlag(char wire) {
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
    public static TransactionIdentificationFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
