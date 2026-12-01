package omi.siac.opra.output.obi.v6_1.enums;

import java.util.Optional;

/**
 * Equity And Index Last Sale message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EquityAndIndexLastSaleMessageType {

    /**
     * Transaction previously reported (other than as the last or opening report for the particular option contract) is now to be cancelled.
     */
    CANC('A', "Transaction previously reported (other than as the last or opening report for the particular option contract) is now to be cancelled."),

    /**
     * Transaction is being reported late and is out of sequence; i.e., later transactions have been reported for the particular option contract.
     */
    OSEQ('B', "Transaction is being reported late and is out of sequence; i.e., later transactions have been reported for the particular option contract."),

    /**
     * Transaction is the last reported for the particular option contract and is now cancelled.
     */
    CNCL('C', "Transaction is the last reported for the particular option contract and is now cancelled."),

    /**
     * Transaction is being reported late, but is in the correct sequence; i.e., no later transactions have been reported for the particular option contract.
     */
    LATE('D', "Transaction is being reported late, but is in the correct sequence; i.e., no later transactions have been reported for the particular option contract."),

    /**
     * Transaction was the first one (opening) reported this day for the particular option contract. Although later transactions have been reported, this transaction is now to be cancelled.
     */
    CNCO('E', "Transaction was the first one (opening) reported this day for the particular option contract. Although later transactions have been reported, this transaction is now to be cancelled."),

    /**
     * Transaction is a late report of the opening trade and is out of sequence; i.e., other transactions have been reported for the particular option contract.
     */
    OPEN('F', "Transaction is a late report of the opening trade and is out of sequence; i.e., other transactions have been reported for the particular option contract."),

    /**
     * Transaction was the only one reported this day for the particular option contract and is now to be cancelled.
     */
    CNOL('G', "Transaction was the only one reported this day for the particular option contract and is now to be cancelled."),

    /**
     * Transaction is a late report of the opening trade, but is in the correct sequence; i.e., no other transactions have been reported for the particular option contract.
     */
    OPNL('H', "Transaction is a late report of the opening trade, but is in the correct sequence; i.e., no other transactions have been reported for the particular option contract."),

    /**
     * Transaction was executed electronically. Prefix appears solely for information; process as a regular transaction.
     */
    AUTO('I', "Transaction was executed electronically. Prefix appears solely for information; process as a regular transaction."),

    /**
     * Transaction is a reopening of an option contract in which trading has been previously halted. Prefix appears solely for information; process as a regular transaction.
     */
    REOP('J', "Transaction is a reopening of an option contract in which trading has been previously halted. Prefix appears solely for information; process as a regular transaction."),

    /**
     * Transaction was the execution of an order identified as an Intermarket Sweep Order. Process like normal transaction.
     */
    ISOI('S', "Transaction was the execution of an order identified as an Intermarket Sweep Order. Process like normal transaction."),

    /**
     * Single Leg Auction Non ISO
     */
    SLAN('a', "Single Leg Auction Non ISO"),

    /**
     * Single Leg Auction ISO
     */
    SLAI('b', "Single Leg Auction ISO"),

    /**
     * Single Leg Cross Non ISO
     */
    SLCN('c', "Single Leg Cross Non ISO"),

    /**
     * Single Leg Cross ISO
     */
    SCLI('d', "Single Leg Cross ISO"),

    /**
     * Single Leg Floor Trade
     */
    SLFT('e', "Single Leg Floor Trade"),

    /**
     * Multi Leg auto-electronic trade
     */
    MLET('f', "Multi Leg auto-electronic trade"),

    /**
     * Multi Leg Auction
     */
    MLAT('g', "Multi Leg Auction"),

    /**
     * Multi Leg Cross
     */
    MLCT('h', "Multi Leg Cross"),

    /**
     * Multi Leg floor trade
     */
    MLFT('i', "Multi Leg floor trade"),

    /**
     * Multi Leg auto-electronic trade against single leg(s)
     */
    MESL('j', "Multi Leg auto-electronic trade against single leg(s)"),

    /**
     * Stock Options Auction
     */
    TLAT('k', "Stock Options Auction"),

    /**
     * Multi Leg Auction against single leg(s)
     */
    MASL('l', "Multi Leg Auction against single leg(s)"),

    /**
     * Multi Leg floor trade against single leg(s)
     */
    MFSL('m', "Multi Leg floor trade against single leg(s)"),

    /**
     * Stock Options auto-electronic trade
     */
    TLET('n', "Stock Options auto-electronic trade"),

    /**
     * Stock Options Cross
     */
    TLCT('o', "Stock Options Cross"),

    /**
     * Stock Options floor trade
     */
    TLFT('p', "Stock Options floor trade"),

    /**
     * Stock Options auto-electronic trade against single leg(s)
     */
    TESL('q', "Stock Options auto-electronic trade against single leg(s)"),

    /**
     * Stock Options Auction against single leg(s)
     */
    TASL('r', "Stock Options Auction against single leg(s)"),

    /**
     * Stock Options floor trade against single leg(s)
     */
    TFSL('s', "Stock Options floor trade against single leg(s)"),

    /**
     * Multi Leg Floor Trade of Proprietary Products
     */
    CBMO('t', "Multi Leg Floor Trade of Proprietary Products"),

    /**
     * Multilateral Compression Trade of Proprietary Products: Transaction represents an execution in a proprietary product done as part of a multilateral compression.
     */
    MCTP('u', "Multilateral Compression Trade of Proprietary Products: Transaction represents an execution in a proprietary product done as part of a multilateral compression."),

    /**
     * Extended Hours Trade: Transaction represents a trade that was executed outside of regular market hours.
     */
    EXHT('v', "Extended Hours Trade: Transaction represents a trade that was executed outside of regular market hours.");

    private final char wire;

    private final String description;

    EquityAndIndexLastSaleMessageType(char wire, String description) {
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
    public static Optional<EquityAndIndexLastSaleMessageType> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(CANC);
            case 'B' -> Optional.of(OSEQ);
            case 'C' -> Optional.of(CNCL);
            case 'D' -> Optional.of(LATE);
            case 'E' -> Optional.of(CNCO);
            case 'F' -> Optional.of(OPEN);
            case 'G' -> Optional.of(CNOL);
            case 'H' -> Optional.of(OPNL);
            case 'I' -> Optional.of(AUTO);
            case 'J' -> Optional.of(REOP);
            case 'S' -> Optional.of(ISOI);
            case 'a' -> Optional.of(SLAN);
            case 'b' -> Optional.of(SLAI);
            case 'c' -> Optional.of(SLCN);
            case 'd' -> Optional.of(SCLI);
            case 'e' -> Optional.of(SLFT);
            case 'f' -> Optional.of(MLET);
            case 'g' -> Optional.of(MLAT);
            case 'h' -> Optional.of(MLCT);
            case 'i' -> Optional.of(MLFT);
            case 'j' -> Optional.of(MESL);
            case 'k' -> Optional.of(TLAT);
            case 'l' -> Optional.of(MASL);
            case 'm' -> Optional.of(MFSL);
            case 'n' -> Optional.of(TLET);
            case 'o' -> Optional.of(TLCT);
            case 'p' -> Optional.of(TLFT);
            case 'q' -> Optional.of(TESL);
            case 'r' -> Optional.of(TASL);
            case 's' -> Optional.of(TFSL);
            case 't' -> Optional.of(CBMO);
            case 'u' -> Optional.of(MCTP);
            case 'v' -> Optional.of(EXHT);
            default -> Optional.empty();
        };
    }
}
