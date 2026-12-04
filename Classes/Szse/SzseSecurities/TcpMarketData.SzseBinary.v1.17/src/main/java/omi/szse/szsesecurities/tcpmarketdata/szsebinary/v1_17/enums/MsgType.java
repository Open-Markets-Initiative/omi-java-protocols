package omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.enums;

import java.util.Optional;

/**
 * Type of a message
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum MsgType {

    /**
     * Logon message is the first message sent out to Market Data GateWay by Vendor Supplied System. Vendor Supplied System sets up a connection with Market Data GateWay through a logon message, and Market Data GateWay confirms the logon success through a logon message of its own, so both sides transmit this message type.
     */
    LOGON_MESSAGE(0x1L, "Logon message is the first message sent out to Market Data GateWay by Vendor Supplied System. Vendor Supplied System sets up a connection with Market Data GateWay through a logon message, and Market Data GateWay confirms the logon success through a logon message of its own, so both sides transmit this message type."),

    /**
     * When the connection request from Vendor Supplied System is not accepted, Market Data GateWay sends a logout message to refuse the logon request. Vendor Supplied System also sends a logout message voluntarily to disconnect, so both sides transmit this message type.
     */
    LOGOUT_MESSAGE(0x2L, "When the connection request from Vendor Supplied System is not accepted, Market Data GateWay sends a logout message to refuse the logon request. Vendor Supplied System also sends a logout message voluntarily to disconnect, so both sides transmit this message type."),

    /**
     * Heartbeat message checks the Tcp connection status between Market Data GateWay and Vendor Supplied System. When one party is at an idle period of data sending it sends a Heartbeat regularly to check the healthiness of the connection, so both sides transmit this message type. BodyLength is 0 and the message carries no body.
     */
    HEARTBEAT_MESSAGE(0x3L, "Heartbeat message checks the Tcp connection status between Market Data GateWay and Vendor Supplied System. When one party is at an idle period of data sending it sends a Heartbeat regularly to check the healthiness of the connection, so both sides transmit this message type. BodyLength is 0 and the message carries no body."),

    /**
     * Sent on a market data channel every 3 seconds, carrying the sequence number of the last market data message on the channel.
     */
    CHANNEL_HEARTBEAT_MESSAGE(0x5F3CFL, "Sent on a market data channel every 3 seconds, carrying the sequence number of the last market data message on the channel."),

    /**
     * Vendor Supplied System sends a re-transmission message to Market Data GateWay, which returns the re-transmission data needed followed by a re-transmission message indicating completion, or the failure reason if it fails. Market Data GateWay handles multiple requests in the order in which they arrive, so this message type is transmitted by both sides; ResendStatus and RejectText are only effective on the gateway reply.
     */
    RETRANSMITTING_MESSAGE(0x5F3CEL, "Vendor Supplied System sends a re-transmission message to Market Data GateWay, which returns the re-transmission data needed followed by a re-transmission message indicating completion, or the failure reason if it fails. Market Data GateWay handles multiple requests in the order in which they arrive, so this message type is transmitted by both sides; ResendStatus and RejectText are only effective on the gateway reply."),

    /**
     * Vendor Supplied System reports the number of client users connected to it at the current time to the Market Data GateWay front-end processor at regular intervals. Only the Vendor Supplied System of a vendor sends this message.
     */
    CLIENT_USER_INFORMATION_REPORTING_MESSAGE(0x5F3CDL, "Vendor Supplied System reports the number of client users connected to it at the current time to the Market Data GateWay front-end processor at regular intervals. Only the Vendor Supplied System of a vendor sends this message."),

    /**
     * Each snapshot channel sends the statistic message of the snapshot channel every 15 seconds.
     */
    STATISTICS_OF_SNAPSHOT_DATA_CHANNEL_MESSAGE(0x5F3CAL, "Each snapshot channel sends the statistic message of the snapshot channel every 15 seconds."),

    /**
     * Rejects an application layer message that satisfies the session layer rules but does not satisfy the rules of the business layer. It reports on an incorrect re-transmitted message or client user information reporting message declared by the user.
     */
    BUSINESS_REJECT_MESSAGE(0x8L, "Rejects an application layer message that satisfies the session layer rules but does not satisfy the rules of the business layer. It reports on an incorrect re-transmitted message or client user information reporting message declared by the user."),

    /**
     * Released every 3 seconds, carrying the trading session state of a market and, for stock connect, the daily quota balance.
     */
    REAL_TIME_MARKET_STATUS_MESSAGE(0x5F383L, "Released every 3 seconds, carrying the trading session state of a market and, for stock connect, the daily quota balance."),

    /**
     * Released every 15 seconds, carrying the security status and the state of each business switch of one security.
     */
    REAL_TIME_STATUS_OF_SECURITY_MESSAGE(0x5F37DL, "Released every 15 seconds, carrying the security status and the state of each business switch of one security."),

    /**
     * Carries an announcement file. An empty NewsID indicates an announcement summary, an aggregate list of the current announcement files in text format carried in RawData as repeated BulletNum, ID, NAME, SIZE and TIME lines; under the multicast distribution protocol the summary carries no content and RawDataLength is fixed to 0.
     */
    ANNOUNCEMENTS_MESSAGE(0x5F37CL, "Carries an announcement file. An empty NewsID indicates an announcement summary, an aggregate list of the current announcement files in text format carried in RawData as repeated BulletNum, ID, NAME, SIZE and TIME lines; under the multicast distribution protocol the summary carries no content and RawDataLength is fixed to 0."),

    /**
     * Snapshot of the cash auction, carrying market data categories 010 for equities, funds and bonds and 040 for option auction. The call auction discloses the virtual matched price and quantity in the buy 1 and sell 1 levels, with the bid or offer left quantity at that price in level 2.
     */
    SNAPSHOT_DATA_OF_CASH_AUCTION_MESSAGE(0x4944FL, "Snapshot of the cash auction, carrying market data categories 010 for equities, funds and bonds and 040 for option auction. The call auction discloses the virtual matched price and quantity in the buy 1 and sell 1 levels, with the bid or offer left quantity at that price in level 2."),

    /**
     * Snapshot carrying market data categories 020 bond general pledged repo matching deal, 030 bond distribution and 410 spot bond trading. Market data entries 0 and 1 are used only to reveal the order of matching transactions.
     */
    SNAPSHOT_DATA_OF_SPOT_BOND_TRADING_MESSAGE(0x494B3L, "Snapshot carrying market data categories 020 bond general pledged repo matching deal, 030 bond distribution and 410 spot bond trading. Market data entries 0 and 1 are used only to reveal the order of matching transactions."),

    /**
     * Snapshot carrying market data categories 060 after-hour-trading block trade with close price and 061 after-hour-trading block trade with volume weighted average price.
     */
    SNAPSHOT_DATA_OF_AFTER_HOUR_TRADING_BLOCK_TRADE_MESSAGE(0x49643L, "Snapshot carrying market data categories 060 after-hour-trading block trade with close price and 061 after-hour-trading block trade with volume weighted average price."),

    /**
     * Snapshot carrying market data category 370, snapshot of after-hour-trading.
     */
    SNAPSHOT_DATA_OF_AFTER_HOUR_TRADING_MESSAGE(0x4A25FL, "Snapshot carrying market data category 370, snapshot of after-hour-trading."),

    /**
     * Snapshot carrying market data category 630, real time market data of eligible Hong Kong stocks, including the cooling-off periods of the Volatility Control Mechanism.
     */
    SNAPSHOT_DATA_OF_ELIGIBLE_HK_STOCKS_MESSAGE(0x4AC87L, "Snapshot carrying market data category 630, real time market data of eligible Hong Kong stocks, including the cooling-off periods of the Volatility Control Mechanism."),

    /**
     * Snapshot carrying market data categories 900 index and 920 CNI Indices snapshot data.
     */
    INDEX_SNAPSHOT_MESSAGE(0x4B713L, "Snapshot carrying market data categories 900 index and 920 CNI Indices snapshot data."),

    /**
     * Snapshot carrying market data category 910, statistic indicators.
     */
    STATISTIC_INDICATOR_SNAPSHOT_MESSAGE(0x4B777L, "Snapshot carrying market data category 910, statistic indicators."),

    /**
     * Snapshot carrying market data category 930, real time reference net value of funds. PrevClosePx, NumTrades, TotalVolumeTrade and TotalValueTrade are fixed to 0 for this message.
     */
    REAL_TIME_REFERENCE_NET_VALUE_OF_FUNDS_SNAPSHOT_MESSAGE(0x4B7DBL, "Snapshot carrying market data category 930, real time reference net value of funds. PrevClosePx, NumTrades, TotalVolumeTrade and TotalValueTrade are fixed to 0 for this message."),

    /**
     * Order tick carrying market data categories 011 for equities, funds and bonds in the call auction of the spot market, 021 pledge-style repo and 041 call auction in options.
     */
    ORDER_TICK_DATA_IN_CALL_AUCTION_MESSAGE(0x494A0L, "Order tick carrying market data categories 011 for equities, funds and bonds in the call auction of the spot market, 021 pledge-style repo and 041 call auction in options."),

    /**
     * Order tick carrying market data categories 051 indication of interest of negotiable trade and 052 quote of negotiable trade.
     */
    ORDER_TICK_DATA_OF_NEGOTIABLE_TRADE_MESSAGE(0x49630L, "Order tick carrying market data categories 051 indication of interest of negotiable trade and 052 quote of negotiable trade."),

    /**
     * Order tick carrying market data category 071, security lending.
     */
    ORDER_TICK_DATA_OF_SECURITY_LENDING_MESSAGE(0x496F8L, "Order tick carrying market data category 071, security lending."),

    /**
     * Order tick carrying market data categories 021 bond general pledged repo matching deal and 411 spot bond trading matching deal.
     */
    ORDER_TICK_DATA_OF_SPOT_BOND_TRADING_MATCHING_DEAL_MESSAGE(0x49504L, "Order tick carrying market data categories 021 bond general pledged repo matching deal and 411 spot bond trading matching deal."),

    /**
     * Order tick carrying market data categories 415 spot bond trading declaration of intent and 417 spot bond trading large amount matching deal, for spot bond trading other than bid.
     */
    ORDER_TICK_DATA_OF_SPOT_BOND_TRADING_QUOTATION_MESSAGE(0x49568L, "Order tick carrying market data categories 415 spot bond trading declaration of intent and 417 spot bond trading large amount matching deal, for spot bond trading other than bid."),

    /**
     * Order tick carrying market data category 416, spot bond trading bidding deal, covering the bid order and bid reservation.
     */
    ORDER_TICK_DATA_OF_BID_QUOTATION_MESSAGE(0x495CCL, "Order tick carrying market data category 416, spot bond trading bidding deal, covering the bid order and bid reservation."),

    /**
     * Transaction tick carrying market data categories 011 for equities, funds and bonds in the call auction of the spot market, 021 pledge-style repo and 041 call auction in options. The sequence number of tick order and tick transaction data in the same channel is consecutive.
     */
    TRANSACTION_TICK_DATA_IN_CALL_AUCTION_MESSAGE(0x4949FL, "Transaction tick carrying market data categories 011 for equities, funds and bonds in the call auction of the spot market, 021 pledge-style repo and 041 call auction in options. The sequence number of tick order and tick transaction data in the same channel is consecutive."),

    /**
     * Transaction tick carrying market data categories 051 indication of interest of negotiable trade and 052 quote of negotiable trade.
     */
    TRANSACTION_TICK_DATA_OF_NEGOTIABLE_TRADE_MESSAGE(0x4962FL, "Transaction tick carrying market data categories 051 indication of interest of negotiable trade and 052 quote of negotiable trade."),

    /**
     * Transaction tick carrying market data category 071, security lending.
     */
    TRANSACTION_TICK_DATA_OF_SECURITY_LENDING_MESSAGE(0x496F7L, "Transaction tick carrying market data category 071, security lending."),

    /**
     * Transaction tick carrying market data categories 021 bond general pledged repo matching deal and 411 spot bond trading matching deal.
     */
    TRANSACTION_TICK_DATA_OF_BOND_GENERAL_PLEDGED_REPO_MESSAGE(0x49503L, "Transaction tick carrying market data categories 021 bond general pledged repo matching deal and 411 spot bond trading matching deal."),

    /**
     * Transaction tick carrying market data categories 412 spot bond trading negotiated deal, 413 click deal, 414 inquiry deal and 417 large amount matching deal, for spot bond trading other than bid.
     */
    TRANSACTION_TICK_DATA_OF_SPOT_BOND_TRADING_QUOTATION_MESSAGE(0x49567L, "Transaction tick carrying market data categories 412 spot bond trading negotiated deal, 413 click deal, 414 inquiry deal and 417 large amount matching deal, for spot bond trading other than bid."),

    /**
     * Transaction tick carrying market data category 416, spot bond trading bidding deal.
     */
    TRANSACTION_TICK_DATA_OF_BID_QUOTATION_MESSAGE(0x495CBL, "Transaction tick carrying market data category 416, spot bond trading bidding deal.");

    private final long wire;

    private final String description;

    MsgType(long wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public long wire() {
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
    public static Optional<MsgType> fromWire(long wire) {
        if (wire == 1L) {
            return Optional.of(LOGON_MESSAGE);
        }
        if (wire == 2L) {
            return Optional.of(LOGOUT_MESSAGE);
        }
        if (wire == 3L) {
            return Optional.of(HEARTBEAT_MESSAGE);
        }
        if (wire == 390095L) {
            return Optional.of(CHANNEL_HEARTBEAT_MESSAGE);
        }
        if (wire == 390094L) {
            return Optional.of(RETRANSMITTING_MESSAGE);
        }
        if (wire == 390093L) {
            return Optional.of(CLIENT_USER_INFORMATION_REPORTING_MESSAGE);
        }
        if (wire == 390090L) {
            return Optional.of(STATISTICS_OF_SNAPSHOT_DATA_CHANNEL_MESSAGE);
        }
        if (wire == 8L) {
            return Optional.of(BUSINESS_REJECT_MESSAGE);
        }
        if (wire == 390019L) {
            return Optional.of(REAL_TIME_MARKET_STATUS_MESSAGE);
        }
        if (wire == 390013L) {
            return Optional.of(REAL_TIME_STATUS_OF_SECURITY_MESSAGE);
        }
        if (wire == 390012L) {
            return Optional.of(ANNOUNCEMENTS_MESSAGE);
        }
        if (wire == 300111L) {
            return Optional.of(SNAPSHOT_DATA_OF_CASH_AUCTION_MESSAGE);
        }
        if (wire == 300211L) {
            return Optional.of(SNAPSHOT_DATA_OF_SPOT_BOND_TRADING_MESSAGE);
        }
        if (wire == 300611L) {
            return Optional.of(SNAPSHOT_DATA_OF_AFTER_HOUR_TRADING_BLOCK_TRADE_MESSAGE);
        }
        if (wire == 303711L) {
            return Optional.of(SNAPSHOT_DATA_OF_AFTER_HOUR_TRADING_MESSAGE);
        }
        if (wire == 306311L) {
            return Optional.of(SNAPSHOT_DATA_OF_ELIGIBLE_HK_STOCKS_MESSAGE);
        }
        if (wire == 309011L) {
            return Optional.of(INDEX_SNAPSHOT_MESSAGE);
        }
        if (wire == 309111L) {
            return Optional.of(STATISTIC_INDICATOR_SNAPSHOT_MESSAGE);
        }
        if (wire == 309211L) {
            return Optional.of(REAL_TIME_REFERENCE_NET_VALUE_OF_FUNDS_SNAPSHOT_MESSAGE);
        }
        if (wire == 300192L) {
            return Optional.of(ORDER_TICK_DATA_IN_CALL_AUCTION_MESSAGE);
        }
        if (wire == 300592L) {
            return Optional.of(ORDER_TICK_DATA_OF_NEGOTIABLE_TRADE_MESSAGE);
        }
        if (wire == 300792L) {
            return Optional.of(ORDER_TICK_DATA_OF_SECURITY_LENDING_MESSAGE);
        }
        if (wire == 300292L) {
            return Optional.of(ORDER_TICK_DATA_OF_SPOT_BOND_TRADING_MATCHING_DEAL_MESSAGE);
        }
        if (wire == 300392L) {
            return Optional.of(ORDER_TICK_DATA_OF_SPOT_BOND_TRADING_QUOTATION_MESSAGE);
        }
        if (wire == 300492L) {
            return Optional.of(ORDER_TICK_DATA_OF_BID_QUOTATION_MESSAGE);
        }
        if (wire == 300191L) {
            return Optional.of(TRANSACTION_TICK_DATA_IN_CALL_AUCTION_MESSAGE);
        }
        if (wire == 300591L) {
            return Optional.of(TRANSACTION_TICK_DATA_OF_NEGOTIABLE_TRADE_MESSAGE);
        }
        if (wire == 300791L) {
            return Optional.of(TRANSACTION_TICK_DATA_OF_SECURITY_LENDING_MESSAGE);
        }
        if (wire == 300291L) {
            return Optional.of(TRANSACTION_TICK_DATA_OF_BOND_GENERAL_PLEDGED_REPO_MESSAGE);
        }
        if (wire == 300391L) {
            return Optional.of(TRANSACTION_TICK_DATA_OF_SPOT_BOND_TRADING_QUOTATION_MESSAGE);
        }
        if (wire == 300491L) {
            return Optional.of(TRANSACTION_TICK_DATA_OF_BID_QUOTATION_MESSAGE);
        }
        return Optional.empty();
    }
}
