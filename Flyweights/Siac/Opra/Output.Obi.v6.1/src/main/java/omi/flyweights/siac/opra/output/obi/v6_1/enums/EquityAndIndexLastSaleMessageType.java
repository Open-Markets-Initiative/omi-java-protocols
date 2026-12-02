package omi.flyweights.siac.opra.output.obi.v6_1.enums;

/**
 * Equity And Index Last Sale message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EquityAndIndexLastSaleMessageType {

    /**
     * Transaction previously reported (other than as the last or opening report for the particular option contract) is now to be cancelled.
     */
    CANC('A'),

    /**
     * Transaction is being reported late and is out of sequence; i.e., later transactions have been reported for the particular option contract.
     */
    OSEQ('B'),

    /**
     * Transaction is the last reported for the particular option contract and is now cancelled.
     */
    CNCL('C'),

    /**
     * Transaction is being reported late, but is in the correct sequence; i.e., no later transactions have been reported for the particular option contract.
     */
    LATE('D'),

    /**
     * Transaction was the first one (opening) reported this day for the particular option contract. Although later transactions have been reported, this transaction is now to be cancelled.
     */
    CNCO('E'),

    /**
     * Transaction is a late report of the opening trade and is out of sequence; i.e., other transactions have been reported for the particular option contract.
     */
    OPEN('F'),

    /**
     * Transaction was the only one reported this day for the particular option contract and is now to be cancelled.
     */
    CNOL('G'),

    /**
     * Transaction is a late report of the opening trade, but is in the correct sequence; i.e., no other transactions have been reported for the particular option contract.
     */
    OPNL('H'),

    /**
     * Transaction was executed electronically. Prefix appears solely for information; process as a regular transaction.
     */
    AUTO('I'),

    /**
     * Transaction is a reopening of an option contract in which trading has been previously halted. Prefix appears solely for information; process as a regular transaction.
     */
    REOP('J'),

    /**
     * Transaction was the execution of an order identified as an Intermarket Sweep Order. Process like normal transaction.
     */
    ISOI('S'),

    /**
     * Single Leg Auction Non ISO
     */
    SLAN('a'),

    /**
     * Single Leg Auction ISO
     */
    SLAI('b'),

    /**
     * Single Leg Cross Non ISO
     */
    SLCN('c'),

    /**
     * Single Leg Cross ISO
     */
    SCLI('d'),

    /**
     * Single Leg Floor Trade
     */
    SLFT('e'),

    /**
     * Multi Leg auto-electronic trade
     */
    MLET('f'),

    /**
     * Multi Leg Auction
     */
    MLAT('g'),

    /**
     * Multi Leg Cross
     */
    MLCT('h'),

    /**
     * Multi Leg floor trade
     */
    MLFT('i'),

    /**
     * Multi Leg auto-electronic trade against single leg(s)
     */
    MESL('j'),

    /**
     * Stock Options Auction
     */
    TLAT('k'),

    /**
     * Multi Leg Auction against single leg(s)
     */
    MASL('l'),

    /**
     * Multi Leg floor trade against single leg(s)
     */
    MFSL('m'),

    /**
     * Stock Options auto-electronic trade
     */
    TLET('n'),

    /**
     * Stock Options Cross
     */
    TLCT('o'),

    /**
     * Stock Options floor trade
     */
    TLFT('p'),

    /**
     * Stock Options auto-electronic trade against single leg(s)
     */
    TESL('q'),

    /**
     * Stock Options Auction against single leg(s)
     */
    TASL('r'),

    /**
     * Stock Options floor trade against single leg(s)
     */
    TFSL('s'),

    /**
     * Multi Leg Floor Trade of Proprietary Products
     */
    CBMO('t'),

    /**
     * Multilateral Compression Trade of Proprietary Products: Transaction represents an execution in a proprietary product done as part of a multilateral compression.
     */
    MCTP('u'),

    /**
     * Extended Hours Trade: Transaction represents a trade that was executed outside of regular market hours.
     */
    EXHT('v');

    private static final EquityAndIndexLastSaleMessageType[] BY_WIRE = new EquityAndIndexLastSaleMessageType[256];

    static {
        for (EquityAndIndexLastSaleMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EquityAndIndexLastSaleMessageType(char wire) {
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
    public static EquityAndIndexLastSaleMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
