package omi.siac.opra.output.obi.v6_3_a.enums;

import java.util.Optional;

/**
 * Message type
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
     * Single Leg Auction Non ISO: Transaction was the execution of an electronic order which was "stopped" at a price and traded in a two sided auction mechanism that goes through an exposure period.
     */
    SLAN('a', "Single Leg Auction Non ISO: Transaction was the execution of an electronic order which was \"stopped\" at a price and traded in a two sided auction mechanism that goes through an exposure period."),

    /**
     * Single Leg Auction ISO: Transaction was the execution of an Intermarket Sweep electronic order which was "stopped" at a price and traded in a two sided auction mechanism that goes through an exposure period.
     */
    SLAI('b', "Single Leg Auction ISO: Transaction was the execution of an Intermarket Sweep electronic order which was \"stopped\" at a price and traded in a two sided auction mechanism that goes through an exposure period."),

    /**
     * Single Leg Cross Non ISO: Transaction was the execution of an electronic order which was "stopped" at a price and traded in a two sided crossing mechanism that does not go through an exposure period.
     */
    SLCN('c', "Single Leg Cross Non ISO: Transaction was the execution of an electronic order which was \"stopped\" at a price and traded in a two sided crossing mechanism that does not go through an exposure period."),

    /**
     * Single Leg Cross ISO: Transaction was the execution of an Intermarket Sweep electronic order which was "stopped" at a price and traded in a two sided crossing mechanism that does not go through an exposure period.
     */
    SCLI('d', "Single Leg Cross ISO: Transaction was the execution of an Intermarket Sweep electronic order which was \"stopped\" at a price and traded in a two sided crossing mechanism that does not go through an exposure period."),

    /**
     * Single Leg Floor Trade: Transaction represents a non-electronic trade executed on a trading floor.
     */
    SLFT('e', "Single Leg Floor Trade: Transaction represents a non-electronic trade executed on a trading floor."),

    /**
     * Multi Leg auto-electronic trade: Transaction represents an electronic execution of a multi leg order traded in a complex order book.
     */
    MLET('f', "Multi Leg auto-electronic trade: Transaction represents an electronic execution of a multi leg order traded in a complex order book."),

    /**
     * Multi Leg Auction: Transaction was the execution of an electronic multi leg order which was "stopped" at a price and traded in a two sided auction mechanism that goes through an exposure period in a complex order book.
     */
    MLAT('g', "Multi Leg Auction: Transaction was the execution of an electronic multi leg order which was \"stopped\" at a price and traded in a two sided auction mechanism that goes through an exposure period in a complex order book."),

    /**
     * Multi Leg Cross: Transaction was the execution of an electronic multi leg order which was "stopped" at a price and traded in a two sided crossing mechanism that does not go through an exposure period.
     */
    MLCT('h', "Multi Leg Cross: Transaction was the execution of an electronic multi leg order which was \"stopped\" at a price and traded in a two sided crossing mechanism that does not go through an exposure period."),

    /**
     * Multi Leg floor trade: Transaction represents a non-electronic multi leg order trade executed against other multi-leg order(s) on a trading floor.
     */
    MLFT('i', "Multi Leg floor trade: Transaction represents a non-electronic multi leg order trade executed against other multi-leg order(s) on a trading floor."),

    /**
     * Multi Leg auto-electronic trade against single leg(s): Transaction represents an electronic execution of a multi Leg order traded against single leg orders/ quotes.
     */
    MESL('j', "Multi Leg auto-electronic trade against single leg(s): Transaction represents an electronic execution of a multi Leg order traded against single leg orders/ quotes."),

    /**
     * Stock Options Auction: Transaction was the execution of an electronic multi leg stock/options order which was "stopped" at a price and traded in a two sided auction mechanism that goes through an exposure period in a complex order book.
     */
    TLAT('k', "Stock Options Auction: Transaction was the execution of an electronic multi leg stock/options order which was \"stopped\" at a price and traded in a two sided auction mechanism that goes through an exposure period in a complex order book."),

    /**
     * Multi Leg Auction against single leg(s): Transaction was the execution of an electronic multi leg order which was "stopped" at a price and traded in a two sided auction mechanism that goes through an exposure period and trades against single leg orders/ quotes.
     */
    MASL('l', "Multi Leg Auction against single leg(s): Transaction was the execution of an electronic multi leg order which was \"stopped\" at a price and traded in a two sided auction mechanism that goes through an exposure period and trades against single leg orders/ quotes."),

    /**
     * Multi Leg floor trade against single leg(s): Transaction represents a non-electronic multi leg order trade executed on a trading floor against single leg orders/ quotes.
     */
    MFSL('m', "Multi Leg floor trade against single leg(s): Transaction represents a non-electronic multi leg order trade executed on a trading floor against single leg orders/ quotes."),

    /**
     * Stock Options auto-electronic trade: Transaction represents an electronic execution of a multi leg stock/options order traded in a complex order book.
     */
    TLET('n', "Stock Options auto-electronic trade: Transaction represents an electronic execution of a multi leg stock/options order traded in a complex order book."),

    /**
     * Stock Options Cross: Transaction was the execution of an electronic multi leg stock/options order which was "stopped" at a price and traded in a two sided crossing mechanism that does not go through an exposure period.
     */
    TLCT('o', "Stock Options Cross: Transaction was the execution of an electronic multi leg stock/options order which was \"stopped\" at a price and traded in a two sided crossing mechanism that does not go through an exposure period."),

    /**
     * Stock Options floor trade: Transaction represents a non-electronic multi leg order stock/options trade executed on a trading floor in a Complex order book.
     */
    TLFT('p', "Stock Options floor trade: Transaction represents a non-electronic multi leg order stock/options trade executed on a trading floor in a Complex order book."),

    /**
     * Stock Options auto-electronic trade against single leg(s): Transaction represents an electronic execution of a multi Leg stock/options order traded against single leg orders/ quotes.
     */
    TESL('q', "Stock Options auto-electronic trade against single leg(s): Transaction represents an electronic execution of a multi Leg stock/options order traded against single leg orders/ quotes."),

    /**
     * Stock Options Auction against single leg(s): Transaction was the execution of an electronic multi leg stock/options order which was "stopped" at a price and traded in a two sided auction mechanism that goes through an exposure period and trades against single leg orders/ quotes.
     */
    TASL('r', "Stock Options Auction against single leg(s): Transaction was the execution of an electronic multi leg stock/options order which was \"stopped\" at a price and traded in a two sided auction mechanism that goes through an exposure period and trades against single leg orders/ quotes."),

    /**
     * Stock Options floor trade against single leg(s): Transaction represents a non-electronic multi leg stock/options order trade executed on a trading floor against single leg orders/ quotes.
     */
    TFSL('s', "Stock Options floor trade against single leg(s): Transaction represents a non-electronic multi leg stock/options order trade executed on a trading floor against single leg orders/ quotes."),

    /**
     * Multi Leg Floor Trade of Proprietary Products: Transaction represents execution of a proprietary product non-electronic multi leg order with at least 3 legs.
     */
    CBMO('t', "Multi Leg Floor Trade of Proprietary Products: Transaction represents execution of a proprietary product non-electronic multi leg order with at least 3 legs."),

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
