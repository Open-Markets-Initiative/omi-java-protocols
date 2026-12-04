package omi.flyweights.bmv.bmvmarketdata.product25.intra.v1_1.enums;

/**
 * See Catalogue of Codes of System Event on the Connections and Appendix document
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CodeOfEvent {

    /**
     * Start Of System Hours
     */
    START_OF_SYSTEM_HOURS('A'),

    /**
     * Cancelation Of Offers
     */
    CANCELATION_OF_OFFERS('B'),

    /**
     * Start Of Opening Auction
     */
    START_OF_OPENING_AUCTION('C'),

    /**
     * Start Of Continuous Market
     */
    START_OF_CONTINUOUS_MARKET('D'),

    /**
     * Start Of Wap Period
     */
    START_OF_WAP_PERIOD('E'),

    /**
     * Continuous Market Ends
     */
    CONTINUOUS_MARKET_ENDS('F'),

    /**
     * Start Of After Closing Phase
     */
    START_OF_AFTER_CLOSING_PHASE('G'),

    /**
     * It Ends After Closing
     */
    IT_ENDS_AFTER_CLOSING('H'),

    /**
     * Transmission Of Final Prices Ends
     */
    TRANSMISSION_OF_FINAL_PRICES_ENDS('J'),

    /**
     * End Of System Hours
     */
    END_OF_SYSTEM_HOURS('K'),

    /**
     * Start Of Administrative Recess
     */
    START_OF_ADMINISTRATIVE_RECESS('M'),

    /**
     * End Of Administrative Recess
     */
    END_OF_ADMINISTRATIVE_RECESS('N'),

    /**
     * Start Dvmamx Markets
     */
    START_DVMAMX_MARKETS('O'),

    /**
     * End Of Dvma Markets
     */
    END_OF_DVMA_MARKETS('P'),

    /**
     * End Of Mx Markets
     */
    END_OF_MX_MARKETS('Q'),

    /**
     * Start Of Opc Modality
     */
    START_OF_OPC_MODALITY('R'),

    /**
     * End Of Opc Modality
     */
    END_OF_OPC_MODALITY('S'),

    /**
     * Start Of Settlement Auction
     */
    START_OF_SETTLEMENT_AUCTION('T'),

    /**
     * End Of Settlement Auction
     */
    END_OF_SETTLEMENT_AUCTION('U'),

    /**
     * Final Register Of Settlement Prices
     */
    FINAL_REGISTER_OF_SETTLEMENT_PRICES('V'),

    /**
     * Open Interest
     */
    OPEN_INTEREST('W');

    private static final CodeOfEvent[] BY_WIRE = new CodeOfEvent[256];

    static {
        for (CodeOfEvent value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CodeOfEvent(char wire) {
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
    public static CodeOfEvent get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
