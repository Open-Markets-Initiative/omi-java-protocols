package omi.flyweights.hkex.hkexsecurities.mmdh.omd.v2_1.enums;

/**
 * Payload message type code
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MsgType {

    /**
     * The Add Odd Lot Order message is generated when a new odd lot order is inserted into the order book.
     */
    ADD_ODD_LOT_ORDER_MESSAGE(33),

    /**
     * The Aggregate Order Book Update message is sent whenever there is an orderbook change. Applies to Board Lots only.
     */
    AGGREGATE_ORDER_BOOK_UPDATE_MESSAGE(53),

    /**
     * The Broker Queue message contains the priority list of the (max) top 40 broker IDs for a given side, and is generated whenever any of the entries in the list are modified. Entries are ordered according to distance away from the best price. Spread level entries are marked with Type set to 'S'.
     */
    BROKER_QUEUE_MESSAGE(54),

    /**
     * The Closing Price message is generated near the end of the business day for each security. If the closing price is not available, ClosingPrice is set to 0. NumberOfTrades is not populated for SS (OMD Securities Standard) clients.
     */
    CLOSING_PRICE_MESSAGE(62),

    /**
     * The Delete Odd Lot Order message is generated when an existing odd lot order identified by the OrderId is deleted.
     */
    DELETE_ODD_LOT_ORDER_MESSAGE(34),

    /**
     * The Index Definition message contains the static referential data for the given index and is generated at the start of the business day. May be re-disseminated during trading hours.
     */
    INDEX_DEFINITION_MESSAGE(70),

    /**
     * The Index Data message contains all the real-time data for a given index. Fields may be populated with null values to indicate when an update is not provided.
     */
    INDEX_DATA_MESSAGE(71),

    /**
     * The Indicative Equilibrium Price (IEP) message is generated whenever there is change of the IEP or Indicative Equilibrium Volume (IEV) during Pre-Opening Session (POS) or Closing Auction Session (CAS). The IEP is 0 when IEP does not exist.
     */
    INDICATIVE_EQUILIBRIUM_PRICE_MESSAGE(41),

    /**
     * The News message is generated whenever a news update occurs. The message indicates which markets and/or securities the news applies to. If NoMarketCode and NoSecurityCodes are both zero, the news applies to all markets. News may be fragmented across multiple consecutive messages; LastFragment is 'Y' in the message with the last fragment. Headline is only carried in the first message and blanked from the second message onwards.
     */
    NEWS_MESSAGE(22),

    /**
     * The Nominal message may be generated when an order is added, deleted or modified in a book or when trade or trade cancel is performed. Before the first Nominal Price message, the nominal price should be the same as the previous closing price provided in Security Definition (11).
     */
    NOMINAL_PRICE_MESSAGE(40),

    /**
     * The Order Imbalance message provides order imbalance information at the Indicative Equilibrium Price (IEP) during the Pre-Opening Session (POS) and Closing Auction Session (CAS).
     */
    ORDER_IMBALANCE_MESSAGE(56),

    /**
     * The Market Definition message is generated at the start of the business day for each market segment.
     */
    MARKET_DEFINITION_MESSAGE(10),

    /**
     * The Security Definition message contains all the reference data for a security. Security Definition messages may be received intraday (for example the FreeText field may be updated during the day).
     */
    SECURITY_DEFINITION_MESSAGE(11),

    /**
     * The Liquidity Provider message is generated at the start of the business day for securities that have at least one liquidity provider.
     */
    LIQUIDITY_PROVIDER_MESSAGE(13),

    /**
     * The Currency Rate message provides the foreign exchange conversion rates between various foreign currencies and the Hong Kong dollar.
     */
    CURRENCY_RATE_MESSAGE(14),

    /**
     * Reference price, lower and upper price limits for order input during an applicable auction session (POS or CAS). Sent again when there is any change.
     */
    REFERENCE_PRICE_MESSAGE(43),

    /**
     * Client-to-server request to refresh all market state. Server responds with Refresh Response (1202) followed by the snapshot messages, terminated by Refresh Complete (203).
     */
    REFRESH_REQUEST_MESSAGE(1201),

    /**
     * Server acknowledgement of a client Refresh Request.
     */
    REFRESH_RESPONSE_MESSAGE(1202),

    /**
     * Published at the end of a refresh cycle. Once received, the client is up to date and will resume receiving normal data flow.
     */
    REFRESH_COMPLETE_MESSAGE(203),

    /**
     * Sent by MMDH to the client on TCP session establishment. Carries Diffie-Hellman parameters (Prime, Generator, PrimeOrderSubgroup) and the OMD Public Key concatenated with a 16-byte Initialization Vector for AES-CFB password encryption during Logon.
     */
    SEND_KEY_MESSAGE(1105),

    /**
     * Client-to-server message initiating authentication. Password is encrypted using an AES key derived from the Diffie-Hellman shared secret (SHA-256 hashed) with the IV received in SendKey. InternalSeqNum is 0 at start of day or the last received internal sequence number for intraday recovery. If EncryptedNewPasswordLen/EncryptedNewPassword are populated, the logon is treated as a password-change attempt.
     */
    LOGON_MESSAGE(1101),

    /**
     * Server response to a Logon request. Carries HeartBtInterval (heartbeat interval the client must honour), SessionStatus, and PasswordExpiryDays. A TCP disconnect follows SessionStatus 5, 6, 104 or 105 — client should reconnect and wait for a new SendKey before re-attempting Logon.
     */
    LOGON_RESPONSE_MESSAGE(1102),

    /**
     * Server-initiated message informing the client they have been logged out. The server follows with a TCP disconnect.
     */
    LOGOUT_MESSAGE(1103),

    /**
     * The Statistics message provides statistics including volume-weighted average price and turnover. Generated (excluding overseas trades) once after CTS/auction match, manual trade, odd lot trade, or trade cancel. VWAP is not populated for SS (OMD Securities Standard) clients.
     */
    STATISTICS_MESSAGE(60),

    /**
     * The Market Turnover message contains the total turnover (excluding overseas trades) for all securities on a given market segment for a given trading currency. When CurrencyCode is blank, the turnover represents the total for all trading currencies, expressed in HKD. Updates disseminated around every 2 seconds during trading hours.
     */
    MARKET_TURNOVER_MESSAGE(61),

    /**
     * The Yield message is generated for bond securities when their yield percentage changes.
     */
    YIELD_MESSAGE(44),

    /**
     * The Trading Session Status provides information on the status of a market segment. It is sent whenever there is change of trading session. This message may be sent on a separate multicast channel from order and trade data and therefore may not be synchronized.
     */
    TRADING_SESSION_STATUS_MESSAGE(20),

    /**
     * The Security Status message is generated at the start of the business day if the security is not available for trading, and whenever a security state changes.
     */
    SECURITY_STATUS_MESSAGE(21),

    /**
     * Provides updates on the Northbound Daily Quota Balance (DQB) for Shanghai-Hong Kong Stock Connect and Shenzhen-Hong Kong Stock Connect separately. Updates disseminated around every 5 seconds during trading hours.
     */
    STOCK_CONNECT_DAILY_QUOTA_BALANCE_MESSAGE(80),

    /**
     * Provides aggregate turnover under Shanghai-Hong Kong and Shenzhen-Hong Kong Stock Connect programs. Aggregate turnover provided separately for Northbound and Southbound trading. For Northbound, Buy+Sell Turnover only provided after market close (typically by 16:00). For Southbound, updates disseminated around every minute during trading hours.
     */
    STOCK_CONNECT_MARKET_TURNOVER_MESSAGE(81),

    /**
     * The Trade Ticker is an aggregation of several trades into one message, combining quantities of subsequent trades made on a given instrument at a given fixed price.
     */
    TRADE_TICKER_MESSAGE(52),

    /**
     * The VCM Trigger message is generated whenever a cooling off period is triggered by Volatility Control Mechanism (VCM).
     */
    VCM_TRIGGER_MESSAGE(23);

    private static final MsgType[] VALUES = values();

    private final int wire;

    MsgType(int wire) {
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
    public static MsgType get(int wire) {
        for (MsgType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
