package omi.bmv.bmvmarketdata.product25.intra.v1_1.enums;

import java.util.Optional;

/**
 * See Catalogue of Codes of System Event on the Connections and Appendix document
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CodeOfEvent {

    /**
     * Start Of System Hours
     */
    START_OF_SYSTEM_HOURS('A', "Start Of System Hours"),

    /**
     * Cancelation Of Offers
     */
    CANCELATION_OF_OFFERS('B', "Cancelation Of Offers"),

    /**
     * Start Of Opening Auction
     */
    START_OF_OPENING_AUCTION('C', "Start Of Opening Auction"),

    /**
     * Start Of Continuous Market
     */
    START_OF_CONTINUOUS_MARKET('D', "Start Of Continuous Market"),

    /**
     * Start Of Wap Period
     */
    START_OF_WAP_PERIOD('E', "Start Of Wap Period"),

    /**
     * Continuous Market Ends
     */
    CONTINUOUS_MARKET_ENDS('F', "Continuous Market Ends"),

    /**
     * Start Of After Closing Phase
     */
    START_OF_AFTER_CLOSING_PHASE('G', "Start Of After Closing Phase"),

    /**
     * It Ends After Closing
     */
    IT_ENDS_AFTER_CLOSING('H', "It Ends After Closing"),

    /**
     * Transmission Of Final Prices Ends
     */
    TRANSMISSION_OF_FINAL_PRICES_ENDS('J', "Transmission Of Final Prices Ends"),

    /**
     * End Of System Hours
     */
    END_OF_SYSTEM_HOURS('K', "End Of System Hours"),

    /**
     * Start Of Administrative Recess
     */
    START_OF_ADMINISTRATIVE_RECESS('M', "Start Of Administrative Recess"),

    /**
     * End Of Administrative Recess
     */
    END_OF_ADMINISTRATIVE_RECESS('N', "End Of Administrative Recess"),

    /**
     * Start Dvmamx Markets
     */
    START_DVMAMX_MARKETS('O', "Start Dvmamx Markets"),

    /**
     * End Of Dvma Markets
     */
    END_OF_DVMA_MARKETS('P', "End Of Dvma Markets"),

    /**
     * End Of Mx Markets
     */
    END_OF_MX_MARKETS('Q', "End Of Mx Markets"),

    /**
     * Start Of Opc Modality
     */
    START_OF_OPC_MODALITY('R', "Start Of Opc Modality"),

    /**
     * End Of Opc Modality
     */
    END_OF_OPC_MODALITY('S', "End Of Opc Modality"),

    /**
     * Start Of Settlement Auction
     */
    START_OF_SETTLEMENT_AUCTION('T', "Start Of Settlement Auction"),

    /**
     * End Of Settlement Auction
     */
    END_OF_SETTLEMENT_AUCTION('U', "End Of Settlement Auction"),

    /**
     * Final Register Of Settlement Prices
     */
    FINAL_REGISTER_OF_SETTLEMENT_PRICES('V', "Final Register Of Settlement Prices"),

    /**
     * Open Interest
     */
    OPEN_INTEREST('W', "Open Interest");

    private final char wire;

    private final String description;

    CodeOfEvent(char wire, String description) {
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
    public static Optional<CodeOfEvent> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(START_OF_SYSTEM_HOURS);
            case 'B' -> Optional.of(CANCELATION_OF_OFFERS);
            case 'C' -> Optional.of(START_OF_OPENING_AUCTION);
            case 'D' -> Optional.of(START_OF_CONTINUOUS_MARKET);
            case 'E' -> Optional.of(START_OF_WAP_PERIOD);
            case 'F' -> Optional.of(CONTINUOUS_MARKET_ENDS);
            case 'G' -> Optional.of(START_OF_AFTER_CLOSING_PHASE);
            case 'H' -> Optional.of(IT_ENDS_AFTER_CLOSING);
            case 'J' -> Optional.of(TRANSMISSION_OF_FINAL_PRICES_ENDS);
            case 'K' -> Optional.of(END_OF_SYSTEM_HOURS);
            case 'M' -> Optional.of(START_OF_ADMINISTRATIVE_RECESS);
            case 'N' -> Optional.of(END_OF_ADMINISTRATIVE_RECESS);
            case 'O' -> Optional.of(START_DVMAMX_MARKETS);
            case 'P' -> Optional.of(END_OF_DVMA_MARKETS);
            case 'Q' -> Optional.of(END_OF_MX_MARKETS);
            case 'R' -> Optional.of(START_OF_OPC_MODALITY);
            case 'S' -> Optional.of(END_OF_OPC_MODALITY);
            case 'T' -> Optional.of(START_OF_SETTLEMENT_AUCTION);
            case 'U' -> Optional.of(END_OF_SETTLEMENT_AUCTION);
            case 'V' -> Optional.of(FINAL_REGISTER_OF_SETTLEMENT_PRICES);
            case 'W' -> Optional.of(OPEN_INTEREST);
            default -> Optional.empty();
        };
    }
}
