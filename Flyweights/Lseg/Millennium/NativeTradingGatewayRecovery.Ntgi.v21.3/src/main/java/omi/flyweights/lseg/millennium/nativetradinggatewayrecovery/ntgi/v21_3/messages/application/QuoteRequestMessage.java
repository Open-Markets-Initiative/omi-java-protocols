package omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.messages.application;

import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.enums.AccountType;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.enums.AutoRfqExecStrategy;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.enums.ClientId;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.enums.ExecutingTrader;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.enums.InvestmentDecisionMaker;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.enums.OrderBook;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.enums.OrderCapacity;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.enums.PrivateQuote;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.enums.QuoteRequestType;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.enums.RfqDiscloseSide;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.enums.Side;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.types.Codec;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.types.Flyweight;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.types.Message;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.types.TextView;

/**
 * Represents the QuoteRequestMessage message from the NativeTradingGatewayRecovery protocol.
 *
 * <p>
 * Carries a Request For Quote. Sent by the Requester to submit an RFQ, and by the server to deliver it to the Market Maker.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 157;

    /**
     * Where {@link #partitionId()} starts, from the message's start.
     */
    public static final int PARTITION_ID_OFFSET = 0;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 1;

    /**
     * Where {@link #quoteReqId()} starts, from the message's start.
     */
    public static final int QUOTE_REQ_ID_OFFSET = 5;

    /**
     * Where {@link #orderBook()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_OFFSET = 15;

    /**
     * Where {@link #privateQuote()} starts, from the message's start.
     */
    public static final int PRIVATE_QUOTE_OFFSET = 16;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 17;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 21;

    /**
     * Where {@link #orderQuantity()} starts, from the message's start.
     */
    public static final int ORDER_QUANTITY_OFFSET = 22;

    /**
     * Where {@link #expireTime()} starts, from the message's start.
     */
    public static final int EXPIRE_TIME_OFFSET = 26;

    /**
     * Where {@link #marketMakers()} starts, from the message's start.
     */
    public static final int MARKET_MAKERS_OFFSET = 30;

    /**
     * Where {@link #contraTrader()} starts, from the message's start.
     */
    public static final int CONTRA_TRADER_OFFSET = 90;

    /**
     * Where {@link #contraFirm()} starts, from the message's start.
     */
    public static final int CONTRA_FIRM_OFFSET = 101;

    /**
     * Where {@link #rfqId()} starts, from the message's start.
     */
    public static final int RFQ_ID_OFFSET = 112;

    /**
     * Where {@link #clientId()} starts, from the message's start.
     */
    public static final int CLIENT_ID_OFFSET = 122;

    /**
     * Where {@link #investmentDecisionMaker()} starts, from the message's start.
     */
    public static final int INVESTMENT_DECISION_MAKER_OFFSET = 126;

    /**
     * Where {@link #executingTrader()} starts, from the message's start.
     */
    public static final int EXECUTING_TRADER_OFFSET = 130;

    /**
     * Where {@link #miFidFlags()} starts, from the message's start.
     */
    public static final int MI_FID_FLAGS_OFFSET = 134;

    /**
     * Where {@link #partyRoleQualifiers()} starts, from the message's start.
     */
    public static final int PARTY_ROLE_QUALIFIERS_OFFSET = 135;

    /**
     * Where {@link #quoteRequestType()} starts, from the message's start.
     */
    public static final int QUOTE_REQUEST_TYPE_OFFSET = 136;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 137;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #rfqExecutionDelay()} starts, from the message's start.
     */
    public static final int RFQ_EXECUTION_DELAY_OFFSET = 145;

    /**
     * Where {@link #rfqMinQuotes()} starts, from the message's start.
     */
    public static final int RFQ_MIN_QUOTES_OFFSET = 146;

    /**
     * Where {@link #accountType()} starts, from the message's start.
     */
    public static final int ACCOUNT_TYPE_OFFSET = 147;

    /**
     * Where {@link #orderCapacity()} starts, from the message's start.
     */
    public static final int ORDER_CAPACITY_OFFSET = 148;

    /**
     * Where {@link #rfqDiscloseSide()} starts, from the message's start.
     */
    public static final int RFQ_DISCLOSE_SIDE_OFFSET = 149;

    /**
     * Where {@link #expireTimeMilliseconds()} starts, from the message's start.
     */
    public static final int EXPIRE_TIME_MILLISECONDS_OFFSET = 150;

    /**
     * Where {@link #autoRfqExecStrategy()} starts, from the message's start.
     */
    public static final int AUTO_RFQ_EXEC_STRATEGY_OFFSET = 154;

    /**
     * Where {@link #numOfCompetitors()} starts, from the message's start.
     */
    public static final int NUM_OF_COMPETITORS_OFFSET = 155;

    /**
     * Where {@link #marketMakerRank()} starts, from the message's start.
     */
    public static final int MARKET_MAKER_RANK_OFFSET = 156;

    private final TextView quoteReqIdView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView marketMakersView = new TextView(60, (byte) '\u0000', false, true);

    private final TextView contraTraderView = new TextView(11, (byte) '\u0000', false, true);

    private final TextView contraFirmView = new TextView(11, (byte) '\u0000', false, true);

    private final TextView rfqIdView = new TextView(10, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteRequestMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * The server will stamp the identifier of the matching partition for the instrument
     *
     * @return the value
     */
    public short partitionId() {
        return (short) (buffer.getByte(offset + PARTITION_ID_OFFSET) & 0xFF);
    }

    /**
     * The server will stamp the message sequence number of the matching partition.
     *
     * @return the value
     */
    public int sequenceNumber() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_NUMBER_OFFSET);
    }

    /**
     * Client specified identifier of the RFQ.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quoteReqId() {
        return quoteReqIdView.wrap(buffer, offset + QUOTE_REQ_ID_OFFSET);
    }

    /**
     * Order Book
     *
     * @return the value, or null when the protocol declares none for {@link #orderBookRaw()}
     */
    public OrderBook orderBook() {
        return OrderBook.get(orderBookRaw());
    }

    /**
     * Order Book
     *
     * @return the value as it was sent
     */
    public short orderBookRaw() {
        return (short) (buffer.getByte(offset + ORDER_BOOK_OFFSET) & 0xFF);
    }

    /**
     * Private Quote
     *
     * @return the value, or null when the protocol declares none for {@link #privateQuoteRaw()}
     */
    public PrivateQuote privateQuote() {
        return PrivateQuote.get(privateQuoteRaw());
    }

    /**
     * Private Quote
     *
     * @return the value as it was sent
     */
    public short privateQuoteRaw() {
        return (short) (buffer.getByte(offset + PRIVATE_QUOTE_OFFSET) & 0xFF);
    }

    /**
     * Identifier of the instrument the Execution Report is sent for.
     *
     * @return the value
     */
    public int instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * Side of the order.
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of the order.
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Quantity that the Requester is expecting to trade.
     *
     * @return the value
     */
    public int orderQuantity() {
        return Codec.getIntLE(buffer, offset + ORDER_QUANTITY_OFFSET);
    }

    /**
     * Indicates the date or the time the RFQ expires, in Unix (Posix) time format (number of seconds after 1 January 1970).
     *
     * @return the value
     */
    public long expireTime() {
        return Codec.getIntLE(buffer, offset + EXPIRE_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Pipe separated list of Firm IDs, if it is required to target this quote request to specific Market Makers.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketMakers() {
        return marketMakersView.wrap(buffer, offset + MARKET_MAKERS_OFFSET);
    }

    /**
     * For Named Models only, the server will stamp the User ID of the Requester to send to the Market Maker.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contraTrader() {
        return contraTraderView.wrap(buffer, offset + CONTRA_TRADER_OFFSET);
    }

    /**
     * For Named Models only, the server will stamp the Firm ID of the Requester to send to the Market Maker.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contraFirm() {
        return contraFirmView.wrap(buffer, offset + CONTRA_FIRM_OFFSET);
    }

    /**
     * The unique identifier of the initial RFQ automatically generated via the server.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rfqId() {
        return rfqIdView.wrap(buffer, offset + RFQ_ID_OFFSET);
    }

    /**
     * Identifier of the client.
     *
     * @return the value, or null when the protocol declares none for {@link #clientIdRaw()}
     */
    public ClientId clientId() {
        return ClientId.get(clientIdRaw());
    }

    /**
     * Identifier of the client.
     *
     * @return the value as it was sent
     */
    public long clientIdRaw() {
        return Codec.getIntLE(buffer, offset + CLIENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifier of the trading member/participant who made investment decision.
     *
     * @return the value, or null when the protocol declares none for {@link #investmentDecisionMakerRaw()}
     */
    public InvestmentDecisionMaker investmentDecisionMaker() {
        return InvestmentDecisionMaker.get(investmentDecisionMakerRaw());
    }

    /**
     * Identifier of the trading member/participant who made investment decision.
     *
     * @return the value as it was sent
     */
    public long investmentDecisionMakerRaw() {
        return Codec.getIntLE(buffer, offset + INVESTMENT_DECISION_MAKER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifier of the trading member/participant who made the execution decision.
     *
     * @return the value, or null when the protocol declares none for {@link #executingTraderRaw()}
     */
    public ExecutingTrader executingTrader() {
        return ExecutingTrader.get(executingTraderRaw());
    }

    /**
     * Identifier of the trading member/participant who made the execution decision.
     *
     * @return the value as it was sent
     */
    public long executingTraderRaw() {
        return Codec.getIntLE(buffer, offset + EXECUTING_TRADER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Flags identifying Dea involvement, Algo and liquidity provision activity
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte miFidFlags() {
        return buffer.getByte(offset + MI_FID_FLAGS_OFFSET);
    }

    /**
     * Direct electronic access involvement
     *
     * @return bit 0 of {@link #miFidFlags()}
     */
    public boolean miFidFlagsDeaFlag() {
        return (miFidFlags() & 1L) != 0L;
    }

    /**
     * Liquidity provision activity
     *
     * @return bit 1 of {@link #miFidFlags()}
     */
    public boolean miFidFlagsLiquidityProvision() {
        return ((miFidFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * Algorithmic trading activity
     *
     * @return bit 2 of {@link #miFidFlags()}
     */
    public boolean miFidFlagsAlgo() {
        return ((miFidFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * Reserved for future use
     *
     * @return bits 3 through 7 of {@link #miFidFlags()}
     */
    public int miFidFlagsReserved() {
        return (int) ((miFidFlags() >>> 3) & 0x1FL);
    }

    /**
     * Further qualification for the Client Id, Investment Decision Maker and Executing Trader identifiers
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte partyRoleQualifiers() {
        return buffer.getByte(offset + PARTY_ROLE_QUALIFIERS_OFFSET);
    }

    /**
     * Qualifies the Client Id short code
     *
     * @return bits 0 through 1 of {@link #partyRoleQualifiers()}
     */
    public int partyRoleQualifiersClientIdQualifier() {
        return (int) (partyRoleQualifiers() & 0x3L);
    }

    /**
     * Qualifies the Investment Decision Maker short code
     *
     * @return bits 2 through 3 of {@link #partyRoleQualifiers()}
     */
    public int partyRoleQualifiersInvestorInformationQualifier() {
        return (int) ((partyRoleQualifiers() >>> 2) & 0x3L);
    }

    /**
     * Qualifies the Executing Trader short code
     *
     * @return bits 4 through 5 of {@link #partyRoleQualifiers()}
     */
    public int partyRoleQualifiersExecutingTraderQualifier() {
        return (int) ((partyRoleQualifiers() >>> 4) & 0x3L);
    }

    /**
     * Reserved for future use
     *
     * @return bits 6 through 7 of {@link #partyRoleQualifiers()}
     */
    public int partyRoleQualifiersReserved() {
        return (int) ((partyRoleQualifiers() >>> 6) & 0x3L);
    }

    /**
     * Indicates the type of Quote Request
     *
     * @return the value, or null when the protocol declares none for {@link #quoteRequestTypeRaw()}
     */
    public QuoteRequestType quoteRequestType() {
        return QuoteRequestType.get(quoteRequestTypeRaw());
    }

    /**
     * Indicates the type of Quote Request
     *
     * @return the value as it was sent
     */
    public short quoteRequestTypeRaw() {
        return (short) (buffer.getByte(offset + QUOTE_REQUEST_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Limit Price.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * The minimum number of seconds from the time of RFQ submission to be elapsed for the RFQ execution to be triggered automatically.
     *
     * @return the value
     */
    public short rfqExecutionDelay() {
        return (short) (buffer.getByte(offset + RFQ_EXECUTION_DELAY_OFFSET) & 0xFF);
    }

    /**
     * The minimum number of market maker quotes to be available for the RFQ execution to be triggered automatically.
     *
     * @return the value
     */
    public short rfqMinQuotes() {
        return (short) (buffer.getByte(offset + RFQ_MIN_QUOTES_OFFSET) & 0xFF);
    }

    /**
     * Clearing Account Type.
     *
     * @return the value, or null when the protocol declares none for {@link #accountTypeRaw()}
     */
    public AccountType accountType() {
        return AccountType.get(accountTypeRaw());
    }

    /**
     * Clearing Account Type.
     *
     * @return the value as it was sent
     */
    public short accountTypeRaw() {
        return (short) (buffer.getByte(offset + ACCOUNT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Capacity of the RFQ.
     *
     * @return the value, or null when the protocol declares none for {@link #orderCapacityRaw()}
     */
    public OrderCapacity orderCapacity() {
        return OrderCapacity.get(orderCapacityRaw());
    }

    /**
     * Capacity of the RFQ.
     *
     * @return the value as it was sent
     */
    public short orderCapacityRaw() {
        return (short) (buffer.getByte(offset + ORDER_CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Instructs the system whether to disclose the side of the request as stated in the Side field to the market makers or not.
     *
     * @return the value, or null when the protocol declares none for {@link #rfqDiscloseSideRaw()}
     */
    public RfqDiscloseSide rfqDiscloseSide() {
        return RfqDiscloseSide.get(rfqDiscloseSideRaw());
    }

    /**
     * Instructs the system whether to disclose the side of the request as stated in the Side field to the market makers or not.
     *
     * @return the value as it was sent
     */
    public short rfqDiscloseSideRaw() {
        return (short) (buffer.getByte(offset + RFQ_DISCLOSE_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Indicates the number of milliseconds to be added to the date or the time the RFQ expires on specified in the ‘Expire Time’ field.
     *
     * @return the value
     */
    public long expireTimeMilliseconds() {
        return Codec.getIntLE(buffer, offset + EXPIRE_TIME_MILLISECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field will include the applicable Auto RFQ Execution Strategy ‘Sub LIS Auction with Order Book Sweep or LIS Winner Takes All’ model.
     *
     * @return the value, or null when the protocol declares none for {@link #autoRfqExecStrategyRaw()}
     */
    public AutoRfqExecStrategy autoRfqExecStrategy() {
        return AutoRfqExecStrategy.get(autoRfqExecStrategyRaw());
    }

    /**
     * This field will include the applicable Auto RFQ Execution Strategy ‘Sub LIS Auction with Order Book Sweep or LIS Winner Takes All’ model.
     *
     * @return the value as it was sent
     */
    public short autoRfqExecStrategyRaw() {
        return (short) (buffer.getByte(offset + AUTO_RFQ_EXEC_STRATEGY_OFFSET) & 0xFF);
    }

    /**
     * The number of competing Respondents (the total number of market maker firms) the quote request has been routed to.
     *
     * @return the value
     */
    public short numOfCompetitors() {
        return (short) (buffer.getByte(offset + NUM_OF_COMPETITORS_OFFSET) & 0xFF);
    }

    /**
     * The rank of the market makers the request should be routed to.
     *
     * @return the value
     */
    public short marketMakerRank() {
        return (short) (buffer.getByte(offset + MARKET_MAKER_RANK_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("partitionId=").append(partitionId());
        builder.append(", sequenceNumber=").append(sequenceNumber());
        builder.append(", quoteReqId=").append(quoteReqId());
        OrderBook orderBook = orderBook();
        if (orderBook == null) {
            builder.append(", orderBook=").append(orderBookRaw());
        }
        else {
            builder.append(", orderBook=").append(orderBook.name());
        }
        PrivateQuote privateQuote = privateQuote();
        if (privateQuote == null) {
            builder.append(", privateQuote=").append(privateQuoteRaw());
        }
        else {
            builder.append(", privateQuote=").append(privateQuote.name());
        }
        builder.append(", instrumentId=").append(instrumentId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", orderQuantity=").append(orderQuantity());
        builder.append(", expireTime=").append(expireTime());
        builder.append(", marketMakers=").append(marketMakers());
        builder.append(", contraTrader=").append(contraTrader());
        builder.append(", contraFirm=").append(contraFirm());
        builder.append(", rfqId=").append(rfqId());
        ClientId clientId = clientId();
        if (clientId == null) {
            builder.append(", clientId=").append(clientIdRaw());
        }
        else {
            builder.append(", clientId=").append(clientId.name());
        }
        InvestmentDecisionMaker investmentDecisionMaker = investmentDecisionMaker();
        if (investmentDecisionMaker == null) {
            builder.append(", investmentDecisionMaker=").append(investmentDecisionMakerRaw());
        }
        else {
            builder.append(", investmentDecisionMaker=").append(investmentDecisionMaker.name());
        }
        ExecutingTrader executingTrader = executingTrader();
        if (executingTrader == null) {
            builder.append(", executingTrader=").append(executingTraderRaw());
        }
        else {
            builder.append(", executingTrader=").append(executingTrader.name());
        }
        builder.append(", miFidFlags=").append(miFidFlags());
        builder.append(", partyRoleQualifiers=").append(partyRoleQualifiers());
        QuoteRequestType quoteRequestType = quoteRequestType();
        if (quoteRequestType == null) {
            builder.append(", quoteRequestType=").append(quoteRequestTypeRaw());
        }
        else {
            builder.append(", quoteRequestType=").append(quoteRequestType.name());
        }
        builder.append(", price=").append(price());
        builder.append(", rfqExecutionDelay=").append(rfqExecutionDelay());
        builder.append(", rfqMinQuotes=").append(rfqMinQuotes());
        AccountType accountType = accountType();
        if (accountType == null) {
            builder.append(", accountType=").append(accountTypeRaw());
        }
        else {
            builder.append(", accountType=").append(accountType.name());
        }
        OrderCapacity orderCapacity = orderCapacity();
        if (orderCapacity == null) {
            builder.append(", orderCapacity=").append(orderCapacityRaw());
        }
        else {
            builder.append(", orderCapacity=").append(orderCapacity.name());
        }
        RfqDiscloseSide rfqDiscloseSide = rfqDiscloseSide();
        if (rfqDiscloseSide == null) {
            builder.append(", rfqDiscloseSide=").append(rfqDiscloseSideRaw());
        }
        else {
            builder.append(", rfqDiscloseSide=").append(rfqDiscloseSide.name());
        }
        builder.append(", expireTimeMilliseconds=").append(expireTimeMilliseconds());
        AutoRfqExecStrategy autoRfqExecStrategy = autoRfqExecStrategy();
        if (autoRfqExecStrategy == null) {
            builder.append(", autoRfqExecStrategy=").append(autoRfqExecStrategyRaw());
        }
        else {
            builder.append(", autoRfqExecStrategy=").append(autoRfqExecStrategy.name());
        }
        builder.append(", numOfCompetitors=").append(numOfCompetitors());
        builder.append(", marketMakerRank=").append(marketMakerRank());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
