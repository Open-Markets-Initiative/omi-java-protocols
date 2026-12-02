package omi.flyweights.siac.opra.output.obi.v4_0.enums;

/**
 * Equity And Index Last Sale message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EquityAndIndexLastSaleMessageType {

    /**
     * Indicates that the transaction was a regular sale and was made without stated conditions.
     */
    REGULAR(' '),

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
     * Transaction is an option contract for which the terms have been adjusted to reflect a stock dividend, stock split, or similar event. Prefix appears solely for information; process as a regular transaction.
     */
    AJST('K'),

    /**
     * Transaction represents a trade in two options in the same class (a buy and a sell in the same class). Prefix appears solely for information; process as a regular transaction.
     */
    SPRD('L'),

    /**
     * Transaction represents a trade in two options in the same class (a buy and a sell in a put and a call). Prefix appears solely for information; process as a regular transaction.
     */
    STDL('M'),

    /**
     * Transaction is the execution of a sale at a price agreed upon by the floor personnel involved, where a condition of the trade is that it reported following a non-stopped trade of the same series at the same price.
     */
    STPD('N'),

    /**
     * Cancel stopped transaction.
     */
    CSTP('O'),

    /**
     * Transaction represents the option portion of an order involving a single option leg (buy or sell of a call or put) and stock. Prefix appears solely for information: process as a regular transaction.
     */
    BWRT('P'),

    /**
     * Transaction represents the buying of a call and the selling of a put for the same underlying stock or index. Prefix appears solely for information; process as a regular transaction.
     */
    CMBO('Q'),

    /**
     * Transaction was the execution of an order which was “stopped” at a price that did not constitute a Trade-Through on another market at the time of the stop. Process like a normal transaction.
     */
    SPIM('R'),

    /**
     * Transaction was the execution of an order identified as an Intermarket Sweep Order. Process like normal transaction.
     */
    ISOI('S'),

    /**
     * Transaction reflects the execution of a “benchmark trade”. A “Benchmark Trade” is a trade resulting from the matching of “Benchmark Orders”. A “Benchmark Order” is an order for which the price is not based, directly or indirectly, on the quote price of the option at the time of the order’s execution and for which the material terms were not reasonably determinable at the time a commitment to trade the order was made. Process like a normal transaction except don’t update “last”.
     */
    BNMT('T'),

    /**
     * Transaction is Trade Through Exempt. The transaction should be treated like a regular sale.
     */
    XMPT('X'),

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
    CBMO('t');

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
