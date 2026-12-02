package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_67.enums;

/**
 * Template ID used to encode the message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * DCMarketStatusChangeMessage
     */
    DC_MARKET_STATUS_CHANGE_MESSAGE(16001),

    /**
     * DCPriceUpdateMessage
     */
    DC_PRICE_UPDATE_MESSAGE(16003),

    /**
     * DCLongOrderMessage
     */
    DC_LONG_ORDER_MESSAGE(16006),

    /**
     * DCShortOrderRejectMessage
     */
    DC_SHORT_ORDER_REJECT_MESSAGE(16010),

    /**
     * DCShortTradeCancellationMessage
     */
    DC_SHORT_TRADE_CANCELLATION_MESSAGE(16016),

    /**
     * DCStaticCollarsMessage
     */
    DC_STATIC_COLLARS_MESSAGE(16018),

    /**
     * DCTradeBustNotificationMessage
     */
    DC_TRADE_BUST_NOTIFICATION_MESSAGE(16021),

    /**
     * DCQuoteMessage
     */
    DC_QUOTE_MESSAGE(16050),

    /**
     * DCAFQRFEMessage
     */
    DCAFQRFE_MESSAGE(16051),

    /**
     * DCDeclarationNewMessage
     */
    DC_DECLARATION_NEW_MESSAGE(16052),

    /**
     * DCShortDeclarationRejectMessage
     */
    DC_SHORT_DECLARATION_REJECT_MESSAGE(16053),

    /**
     * DCShortDeclarationCancelMessage
     */
    DC_SHORT_DECLARATION_CANCEL_MESSAGE(16054),

    /**
     * DCShortTradeDeclarationMessage
     */
    DC_SHORT_TRADE_DECLARATION_MESSAGE(16055),

    /**
     * DCShortTradeDeclarationCancellationMessage
     */
    DC_SHORT_TRADE_DECLARATION_CANCELLATION_MESSAGE(16056),

    /**
     * DCTradeBustDeclarationMessage
     */
    DC_TRADE_BUST_DECLARATION_MESSAGE(16057),

    /**
     * DCTradeMessage
     */
    DC_TRADE_MESSAGE(16058),

    /**
     * DCShortDeclarationFillMessage
     */
    DC_SHORT_DECLARATION_FILL_MESSAGE(16059),

    /**
     * DCQuoteRequestMessage
     */
    DC_QUOTE_REQUEST_MESSAGE(16060),

    /**
     * DCClearBookMessage
     */
    DC_CLEAR_BOOK_MESSAGE(16061);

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
