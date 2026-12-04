package omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.messages.application;

import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.enums.Capacity;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.enums.ClearingAccount;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.enums.ContraOrderBook;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.enums.ExecutionType;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.enums.LastMarket;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.enums.RfqExecutionReportOrderStatus;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.enums.Side;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.types.Codec;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.types.Flyweight;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.types.Message;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.types.TextView;

/**
 * Represents the RfqExecutionReportMessage message from the NativeTradingGatewayRecovery protocol.
 *
 * <p>
 * Allows the system to notify the Requester and the Market Maker about a trade or the status of the quote.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RfqExecutionReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Rfq Execution Report Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 153;

    /**
     * Where {@link #partitionId()} starts, from the message's start.
     */
    public static final int PARTITION_ID_OFFSET = 0;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 1;

    /**
     * Where {@link #executionId()} starts, from the message's start.
     */
    public static final int EXECUTION_ID_OFFSET = 5;

    /**
     * Where {@link #rfqId()} starts, from the message's start.
     */
    public static final int RFQ_ID_OFFSET = 17;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 27;

    /**
     * Where {@link #executionType()} starts, from the message's start.
     */
    public static final int EXECUTION_TYPE_OFFSET = 39;

    /**
     * Where {@link #tradeMatchId()} starts, from the message's start.
     */
    public static final int TRADE_MATCH_ID_OFFSET = 40;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 48;

    /**
     * Where {@link #executedQuantity()} starts, from the message's start.
     */
    public static final int EXECUTED_QUANTITY_OFFSET = 49;

    /**
     * Where {@link #executedPrice()} starts, from the message's start.
     */
    public static final int EXECUTED_PRICE_OFFSET = 53;

    /**
     * The decimal places of {@link #executedPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EXECUTED_PRICE_DECIMALS = 8;

    /**
     * Where {@link #seconds()} starts, from the message's start.
     */
    public static final int SECONDS_OFFSET = 61;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 65;

    /**
     * Where {@link #rfqExecutionReportOrderStatus()} starts, from the message's start.
     */
    public static final int RFQ_EXECUTION_REPORT_ORDER_STATUS_OFFSET = 85;

    /**
     * Where {@link #leavesQuantity()} starts, from the message's start.
     */
    public static final int LEAVES_QUANTITY_OFFSET = 86;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 90;

    /**
     * Where {@link #contraFirm()} starts, from the message's start.
     */
    public static final int CONTRA_FIRM_OFFSET = 110;

    /**
     * Where {@link #capacity()} starts, from the message's start.
     */
    public static final int CAPACITY_OFFSET = 121;

    /**
     * Where {@link #clearingAccount()} starts, from the message's start.
     */
    public static final int CLEARING_ACCOUNT_OFFSET = 122;

    /**
     * Where {@link #waiverFlags()} starts, from the message's start.
     */
    public static final int WAIVER_FLAGS_OFFSET = 123;

    /**
     * Where {@link #executionReportRefId()} starts, from the message's start.
     */
    public static final int EXECUTION_REPORT_REF_ID_OFFSET = 124;

    /**
     * Where {@link #contraOrderBook()} starts, from the message's start.
     */
    public static final int CONTRA_ORDER_BOOK_OFFSET = 136;

    /**
     * Where {@link #avgPx()} starts, from the message's start.
     */
    public static final int AVG_PX_OFFSET = 137;

    /**
     * The decimal places of {@link #avgPx()}: its raw integer is the value times ten to this power.
     */
    public static final int AVG_PX_DECIMALS = 8;

    /**
     * Where {@link #lastMarket()} starts, from the message's start.
     */
    public static final int LAST_MARKET_OFFSET = 145;

    private final TextView executionIdView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView rfqIdView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView orderIdView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView contraFirmView = new TextView(11, (byte) '\u0000', false, true);

    private final TextView executionReportRefIdView = new TextView(12, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RfqExecutionReportMessage() {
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
     * Unique ID of the Execution Report.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView executionId() {
        return executionIdView.wrap(buffer, offset + EXECUTION_ID_OFFSET);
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
     * Unique identifier of the order assigned by the matching system.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderId() {
        return orderIdView.wrap(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Execution Type
     *
     * @return the value, or null when the protocol declares none for {@link #executionTypeRaw()}
     */
    public ExecutionType executionType() {
        return ExecutionType.get(executionTypeRaw());
    }

    /**
     * Execution Type
     *
     * @return the value as it was sent
     */
    public char executionTypeRaw() {
        return (char) (buffer.getByte(offset + EXECUTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Identifier of the trade.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeMatchId() {
        return Codec.getLongLE(buffer, offset + TRADE_MATCH_ID_OFFSET);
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
     * Quantity executed.
     *
     * @return the value
     */
    public int executedQuantity() {
        return Codec.getIntLE(buffer, offset + EXECUTED_QUANTITY_OFFSET);
    }

    /**
     * Value of this fill.
     *
     * @return the raw integer, the value times ten to the power of EXECUTED_PRICE_DECIMALS
     */
    public long executedPrice() {
        return Codec.getLongLE(buffer, offset + EXECUTED_PRICE_OFFSET);
    }

    /**
     * Seconds elapsed since midnight 1 January 1970 UTC, not counting leap seconds
     *
     * @return the value
     */
    public long seconds() {
        return Codec.getIntLE(buffer, offset + SECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Nanosecond portion of the Transact Time
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntLE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Rfq Execution Report Order Status
     *
     * @return the value, or null when the protocol declares none for {@link #rfqExecutionReportOrderStatusRaw()}
     */
    public RfqExecutionReportOrderStatus rfqExecutionReportOrderStatus() {
        return RfqExecutionReportOrderStatus.get(rfqExecutionReportOrderStatusRaw());
    }

    /**
     * Rfq Execution Report Order Status
     *
     * @return the value as it was sent
     */
    public short rfqExecutionReportOrderStatusRaw() {
        return (short) (buffer.getByte(offset + RFQ_EXECUTION_REPORT_ORDER_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Remaining quantity of the quote.
     *
     * @return the value
     */
    public int leavesQuantity() {
        return Codec.getIntLE(buffer, offset + LEAVES_QUANTITY_OFFSET);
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
     * Capacity of the order.
     *
     * @return the value, or null when the protocol declares none for {@link #capacityRaw()}
     */
    public Capacity capacity() {
        return Capacity.get(capacityRaw());
    }

    /**
     * Capacity of the order.
     *
     * @return the value as it was sent
     */
    public short capacityRaw() {
        return (short) (buffer.getByte(offset + CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Clearing Account Type.
     *
     * @return the value, or null when the protocol declares none for {@link #clearingAccountRaw()}
     */
    public ClearingAccount clearingAccount() {
        return ClearingAccount.get(clearingAccountRaw());
    }

    /**
     * Clearing Account Type.
     *
     * @return the value as it was sent
     */
    public short clearingAccountRaw() {
        return (short) (buffer.getByte(offset + CLEARING_ACCOUNT_OFFSET) & 0xFF);
    }

    /**
     * Pre-trade waiver flags
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte waiverFlags() {
        return buffer.getByte(offset + WAIVER_FLAGS_OFFSET);
    }

    /**
     * Reserved for future use
     *
     * @return bits 0 through 2 of {@link #waiverFlags()}
     */
    public int waiverFlagsReserved02() {
        return (int) (waiverFlags() & 0x7L);
    }

    /**
     * Waiver flag: illiquid instrument
     *
     * @return bit 3 of {@link #waiverFlags()}
     */
    public boolean waiverFlagsIlqd() {
        return ((waiverFlags() >>> 3) & 1L) != 0L;
    }

    /**
     * Reserved for future use
     *
     * @return bits 4 through 7 of {@link #waiverFlags()}
     */
    public int waiverFlagsReserved47() {
        return (int) ((waiverFlags() >>> 4) & 0xFL);
    }

    /**
     * Reference to the trade being cancelled or corrected.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView executionReportRefId() {
        return executionReportRefIdView.wrap(buffer, offset + EXECUTION_REPORT_REF_ID_OFFSET);
    }

    /**
     * Identifier of the order book of the contra party of an RFQ execution.
     *
     * @return the value, or null when the protocol declares none for {@link #contraOrderBookRaw()}
     */
    public ContraOrderBook contraOrderBook() {
        return ContraOrderBook.get(contraOrderBookRaw());
    }

    /**
     * Identifier of the order book of the contra party of an RFQ execution.
     *
     * @return the value as it was sent
     */
    public short contraOrderBookRaw() {
        return (short) (buffer.getByte(offset + CONTRA_ORDER_BOOK_OFFSET) & 0xFF);
    }

    /**
     * Volume Weighted Average Price of all the executions reported so far for an RFQ on the requestor side and it will be the executed price on the quote side.
     *
     * @return the raw integer, the value times ten to the power of AVG_PX_DECIMALS
     */
    public long avgPx() {
        return Codec.getLongLE(buffer, offset + AVG_PX_OFFSET);
    }

    /**
     * Market (Segment MIC) where execution took place.
     *
     * @return the value, or null when the protocol declares none for {@link #lastMarketRaw()}
     */
    public LastMarket lastMarket() {
        return LastMarket.get(lastMarketRaw());
    }

    /**
     * Market (Segment MIC) where execution took place.
     *
     * @return the value as it was sent
     */
    public short lastMarketRaw() {
        return (short) (buffer.getByte(offset + LAST_MARKET_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("partitionId=").append(partitionId());
        builder.append(", sequenceNumber=").append(sequenceNumber());
        builder.append(", executionId=").append(executionId());
        builder.append(", rfqId=").append(rfqId());
        builder.append(", orderId=").append(orderId());
        ExecutionType executionType = executionType();
        if (executionType == null) {
            builder.append(", executionType=").append(executionTypeRaw());
        }
        else {
            builder.append(", executionType=").append(executionType.name());
        }
        builder.append(", tradeMatchId=").append(Long.toUnsignedString(tradeMatchId()));
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", executedQuantity=").append(executedQuantity());
        builder.append(", executedPrice=").append(executedPrice());
        builder.append(", seconds=").append(seconds());
        builder.append(", nanoseconds=").append(nanoseconds());
        RfqExecutionReportOrderStatus rfqExecutionReportOrderStatus = rfqExecutionReportOrderStatus();
        if (rfqExecutionReportOrderStatus == null) {
            builder.append(", rfqExecutionReportOrderStatus=").append(rfqExecutionReportOrderStatusRaw());
        }
        else {
            builder.append(", rfqExecutionReportOrderStatus=").append(rfqExecutionReportOrderStatus.name());
        }
        builder.append(", leavesQuantity=").append(leavesQuantity());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", contraFirm=").append(contraFirm());
        Capacity capacity = capacity();
        if (capacity == null) {
            builder.append(", capacity=").append(capacityRaw());
        }
        else {
            builder.append(", capacity=").append(capacity.name());
        }
        ClearingAccount clearingAccount = clearingAccount();
        if (clearingAccount == null) {
            builder.append(", clearingAccount=").append(clearingAccountRaw());
        }
        else {
            builder.append(", clearingAccount=").append(clearingAccount.name());
        }
        builder.append(", waiverFlags=").append(waiverFlags());
        builder.append(", executionReportRefId=").append(executionReportRefId());
        ContraOrderBook contraOrderBook = contraOrderBook();
        if (contraOrderBook == null) {
            builder.append(", contraOrderBook=").append(contraOrderBookRaw());
        }
        else {
            builder.append(", contraOrderBook=").append(contraOrderBook.name());
        }
        builder.append(", avgPx=").append(avgPx());
        LastMarket lastMarket = lastMarket();
        if (lastMarket == null) {
            builder.append(", lastMarket=").append(lastMarketRaw());
        }
        else {
            builder.append(", lastMarket=").append(lastMarket.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
