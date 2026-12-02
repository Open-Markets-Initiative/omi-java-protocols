package omi.flyweights.siac.opra.output.obi.v6_3_a.enums;

/**
 * Message type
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
     * Single Leg Auction Non ISO: Transaction was the execution of an electronic order which was "stopped" at a price and traded in a two sided auction mechanism that goes through an exposure period.
     */
    SLAN('a'),

    /**
     * Single Leg Auction ISO: Transaction was the execution of an Intermarket Sweep electronic order which was "stopped" at a price and traded in a two sided auction mechanism that goes through an exposure period.
     */
    SLAI('b'),

    /**
     * Single Leg Cross Non ISO: Transaction was the execution of an electronic order which was "stopped" at a price and traded in a two sided crossing mechanism that does not go through an exposure period.
     */
    SLCN('c'),

    /**
     * Single Leg Cross ISO: Transaction was the execution of an Intermarket Sweep electronic order which was "stopped" at a price and traded in a two sided crossing mechanism that does not go through an exposure period.
     */
    SCLI('d'),

    /**
     * Single Leg Floor Trade: Transaction represents a non-electronic trade executed on a trading floor.
     */
    SLFT('e'),

    /**
     * Multi Leg auto-electronic trade: Transaction represents an electronic execution of a multi leg order traded in a complex order book.
     */
    MLET('f'),

    /**
     * Multi Leg Auction: Transaction was the execution of an electronic multi leg order which was "stopped" at a price and traded in a two sided auction mechanism that goes through an exposure period in a complex order book.
     */
    MLAT('g'),

    /**
     * Multi Leg Cross: Transaction was the execution of an electronic multi leg order which was "stopped" at a price and traded in a two sided crossing mechanism that does not go through an exposure period.
     */
    MLCT('h'),

    /**
     * Multi Leg floor trade: Transaction represents a non-electronic multi leg order trade executed against other multi-leg order(s) on a trading floor.
     */
    MLFT('i'),

    /**
     * Multi Leg auto-electronic trade against single leg(s): Transaction represents an electronic execution of a multi Leg order traded against single leg orders/ quotes.
     */
    MESL('j'),

    /**
     * Stock Options Auction: Transaction was the execution of an electronic multi leg stock/options order which was "stopped" at a price and traded in a two sided auction mechanism that goes through an exposure period in a complex order book.
     */
    TLAT('k'),

    /**
     * Multi Leg Auction against single leg(s): Transaction was the execution of an electronic multi leg order which was "stopped" at a price and traded in a two sided auction mechanism that goes through an exposure period and trades against single leg orders/ quotes.
     */
    MASL('l'),

    /**
     * Multi Leg floor trade against single leg(s): Transaction represents a non-electronic multi leg order trade executed on a trading floor against single leg orders/ quotes.
     */
    MFSL('m'),

    /**
     * Stock Options auto-electronic trade: Transaction represents an electronic execution of a multi leg stock/options order traded in a complex order book.
     */
    TLET('n'),

    /**
     * Stock Options Cross: Transaction was the execution of an electronic multi leg stock/options order which was "stopped" at a price and traded in a two sided crossing mechanism that does not go through an exposure period.
     */
    TLCT('o'),

    /**
     * Stock Options floor trade: Transaction represents a non-electronic multi leg order stock/options trade executed on a trading floor in a Complex order book.
     */
    TLFT('p'),

    /**
     * Stock Options auto-electronic trade against single leg(s): Transaction represents an electronic execution of a multi Leg stock/options order traded against single leg orders/ quotes.
     */
    TESL('q'),

    /**
     * Stock Options Auction against single leg(s): Transaction was the execution of an electronic multi leg stock/options order which was "stopped" at a price and traded in a two sided auction mechanism that goes through an exposure period and trades against single leg orders/ quotes.
     */
    TASL('r'),

    /**
     * Stock Options floor trade against single leg(s): Transaction represents a non-electronic multi leg stock/options order trade executed on a trading floor against single leg orders/ quotes.
     */
    TFSL('s'),

    /**
     * Multi Leg Floor Trade of Proprietary Products: Transaction represents execution of a proprietary product non-electronic multi leg order with at least 3 legs.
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
