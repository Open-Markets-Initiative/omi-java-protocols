package omi.flyweights.moex.spectra.orderslogincremental.simba.v9_12_0.enums;

/**
 * Message template identifier
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * HeartbeatMessage
     */
    HEARTBEAT_MESSAGE(1),

    /**
     * SequenceResetMessage
     */
    SEQUENCE_RESET_MESSAGE(2),

    /**
     * BestPricesMessage
     */
    BEST_PRICES_MESSAGE(14),

    /**
     * EmptyBookMessage
     */
    EMPTY_BOOK_MESSAGE(4),

    /**
     * OrderUpdateMessage
     */
    ORDER_UPDATE_MESSAGE(15),

    /**
     * OrderExecutionMessage
     */
    ORDER_EXECUTION_MESSAGE(16),

    /**
     * OrderBookSnapshotMessage
     */
    ORDER_BOOK_SNAPSHOT_MESSAGE(17),

    /**
     * SecurityDefinitionMessage
     */
    SECURITY_DEFINITION_MESSAGE(29),

    /**
     * SecurityStatusMessage
     */
    SECURITY_STATUS_MESSAGE(28),

    /**
     * SecurityDefinitionUpdateReportMessage
     */
    SECURITY_DEFINITION_UPDATE_REPORT_MESSAGE(10),

    /**
     * TradingSessionStatusMessage
     */
    TRADING_SESSION_STATUS_MESSAGE(26),

    /**
     * DiscreteAuctionMessage
     */
    DISCRETE_AUCTION_MESSAGE(24),

    /**
     * SecurityMassStatusMessage
     */
    SECURITY_MASS_STATUS_MESSAGE(19),

    /**
     * SecurityGroupStatusMessage
     */
    SECURITY_GROUP_STATUS_MESSAGE(22),

    /**
     * LogonMessage
     */
    LOGON_MESSAGE(1000),

    /**
     * LogoutMessage
     */
    LOGOUT_MESSAGE(1001),

    /**
     * MarketDataRequestMessage
     */
    MARKET_DATA_REQUEST_MESSAGE(1002),

    /**
     * MarketDataDummyMessage
     */
    MARKET_DATA_DUMMY_MESSAGE(1003);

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
