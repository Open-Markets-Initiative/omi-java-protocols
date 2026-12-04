package omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.enums;

/**
 * SBE template identifier of the packet header (e.g., 13004 RefreshHeader / 13005 BeaconMessage)
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * No Value
     */
    NO_VALUE(65535),

    /**
     * Add Complex Instrument TemplateId
     */
    ADD_COMPLEX_INSTRUMENT(13400),

    /**
     * Add Flexible Instrument TemplateId
     */
    ADD_FLEXIBLE_INSTRUMENT(13401),

    /**
     * Add Scaled Simple Instrument TemplateId
     */
    ADD_SCALED_SIMPLE_INSTRUMENT(13402),

    /**
     * Auction Bbo TemplateId
     */
    AUCTION_BBO(13500),

    /**
     * Auction Clearing Price TemplateId
     */
    AUCTION_CLEARING_PRICE(13501),

    /**
     * Cross Request TemplateId
     */
    CROSS_REQUEST(13502),

    /**
     * Execution Summary TemplateId
     */
    EXECUTION_SUMMARY(13202),

    /**
     * Full Order Execution TemplateId
     */
    FULL_ORDER_EXECUTION(13104),

    /**
     * Heartbeat TemplateId
     */
    HEARTBEAT(13001),

    /**
     * Instrument State Change TemplateId
     */
    INSTRUMENT_STATE_CHANGE(13301),

    /**
     * Instrument Summary TemplateId
     */
    INSTRUMENT_SUMMARY(13601),

    /**
     * Mass Instrument State Change TemplateId
     */
    MASS_INSTRUMENT_STATE_CHANGE(13302),

    /**
     * Order Add TemplateId
     */
    ORDER_ADD(13100),

    /**
     * Order Delete TemplateId
     */
    ORDER_DELETE(13102),

    /**
     * Order Mass Delete TemplateId
     */
    ORDER_MASS_DELETE(13103),

    /**
     * Order Modify TemplateId
     */
    ORDER_MODIFY(13101),

    /**
     * Order Modify Same Prio TemplateId
     */
    ORDER_MODIFY_SAME_PRIO(13106),

    /**
     * Packet Header TemplateId
     */
    PACKET_HEADER(13002),

    /**
     * Partial Order Execution TemplateId
     */
    PARTIAL_ORDER_EXECUTION(13105),

    /**
     * Product State Change TemplateId
     */
    PRODUCT_STATE_CHANGE(13300),

    /**
     * Product Summary TemplateId
     */
    PRODUCT_SUMMARY(13600),

    /**
     * Quote Request TemplateId
     */
    QUOTE_REQUEST(13503),

    /**
     * Snapshot Order TemplateId
     */
    SNAPSHOT_ORDER(13602),

    /**
     * Tes Trade Report TemplateId
     */
    TES_TRADE_REPORT(13203),

    /**
     * Top Of Book TemplateId
     */
    TOP_OF_BOOK(13504),

    /**
     * Trade Report TemplateId
     */
    TRADE_REPORT(13201),

    /**
     * Trade Reversal TemplateId
     */
    TRADE_REVERSAL(13200);

    private static final TemplateId[] VALUES = values();

    private final int wire;

    TemplateId(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static TemplateId get(int wire) {
        for (TemplateId value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
