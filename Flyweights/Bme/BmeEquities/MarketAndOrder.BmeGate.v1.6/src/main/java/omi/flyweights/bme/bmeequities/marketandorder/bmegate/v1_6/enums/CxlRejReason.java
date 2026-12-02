package omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums;

/**
 * Rejection motive
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CxlRejReason {

    /**
     * By Trader
     */
    BY_TRADER('1'),

    /**
     * By Supervisor
     */
    BY_SUPERVISOR('3'),

    /**
     * Volume Modification Incorrect New Volume Total Volume Filled
     */
    VOLUME_MODIFICATION_INCORRECT_NEW_VOLUME_TOTAL_VOLUME_FILLED('4'),

    /**
     * Not Executed Immediately
     */
    NOT_EXECUTED_IMMEDIATELY('5'),

    /**
     * Security Not Current Or Not Tradeable For This Member
     */
    SECURITY_NOT_CURRENT_OR_NOT_TRADEABLE_FOR_THIS_MEMBER('6'),

    /**
     * By Limits
     */
    BY_LIMITS('7'),

    /**
     * Cancelled By Market Status
     */
    CANCELLED_BY_MARKET_STATUS('8'),

    /**
     * Invalid Data
     */
    INVALID_DATA('9'),

    /**
     * Disconnection Of The Client Application
     */
    DISCONNECTION_OF_THE_CLIENT_APPLICATION('E'),

    /**
     * Quote Parameters Missing
     */
    QUOTE_PARAMETERS_MISSING('F'),

    /**
     * By Permissions
     */
    BY_PERMISSIONS('G'),

    /**
     * Quote Or Cl Ord Id Incorrect
     */
    QUOTE_OR_CL_ORD_ID_INCORRECT('H'),

    /**
     * Quote Cancelled By Substitution
     */
    QUOTE_CANCELLED_BY_SUBSTITUTION('Q'),

    /**
     * Not Prices For Processing The Order
     */
    NOT_PRICES_FOR_PROCESSING_THE_ORDER('W'),

    /**
     * By End Of Validity Of The Order
     */
    BY_END_OF_VALIDITY_OF_THE_ORDER('X'),

    /**
     * Other
     */
    OTHER('Z'),

    /**
     * Not Authorized
     */
    NOT_AUTHORIZED('a'),

    /**
     * By Minimum Trading Volume
     */
    BY_MINIMUM_TRADING_VOLUME('b'),

    /**
     * Price Not According To The Size Typology
     */
    PRICE_NOT_ACCORDING_TO_THE_SIZE_TYPOLOGY('c'),

    /**
     * The Order Volumemust Be A Multiple Of The Trading Lot Size
     */
    THE_ORDER_VOLUMEMUST_BE_A_MULTIPLE_OF_THE_TRADING_LOT_SIZE('d'),

    /**
     * Order Rejected For Triggering Auction
     */
    ORDER_REJECTED_FOR_TRIGGERING_AUCTION('e'),

    /**
     * By Quantity To Be Displayed
     */
    BY_QUANTITY_TO_BE_DISPLAYED('f'),

    /**
     * Incorrect Price
     */
    INCORRECT_PRICE('g'),

    /**
     * Incorrect Volume
     */
    INCORRECT_VOLUME('h'),

    /**
     * Incorrect Date
     */
    INCORRECT_DATE('i'),

    /**
     * Ioc Order Fails The Authorized Trader Filter
     */
    IOC_ORDER_FAILS_THE_AUTHORIZED_TRADER_FILTER('j'),

    /**
     * By Contract Status
     */
    BY_CONTRACT_STATUS('k'),

    /**
     * Kill Button
     */
    KILL_BUTTON('m'),

    /**
     * Invalid Ork Fields
     */
    INVALID_ORK_FIELDS('x');

    private static final CxlRejReason[] BY_WIRE = new CxlRejReason[256];

    static {
        for (CxlRejReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CxlRejReason(char wire) {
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
    public static CxlRejReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
