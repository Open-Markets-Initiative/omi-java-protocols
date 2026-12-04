package omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.messages.application;

import omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.enums.ExecutionInstruction;
import omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.enums.ExecutionType;
import omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.enums.IsMarketOpsRequest;
import omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.enums.MultiLegReportingType;
import omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.enums.OrderBook;
import omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.enums.OrderStatus;
import omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.enums.Side;
import omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.enums.WorkingIndicator;
import omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.types.Codec;
import omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.types.Flyweight;
import omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.types.Message;
import omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.types.TextView;

/**
 * Represents the ExecutionReportMessage message from the EnhancedNativeTradingRecovery protocol.
 *
 * <p>
 * Indicates the status of an order.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExecutionReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Execution Report Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 152;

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
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 26;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 46;

    /**
     * Where {@link #executionType()} starts, from the message's start.
     */
    public static final int EXECUTION_TYPE_OFFSET = 58;

    /**
     * Where {@link #orderStatus()} starts, from the message's start.
     */
    public static final int ORDER_STATUS_OFFSET = 59;

    /**
     * Where {@link #rejectCode()} starts, from the message's start.
     */
    public static final int REJECT_CODE_OFFSET = 60;

    /**
     * Where {@link #executedPrice()} starts, from the message's start.
     */
    public static final int EXECUTED_PRICE_OFFSET = 64;

    /**
     * The decimal places of {@link #executedPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EXECUTED_PRICE_DECIMALS = 8;

    /**
     * Where {@link #executedQuantity()} starts, from the message's start.
     */
    public static final int EXECUTED_QUANTITY_OFFSET = 72;

    /**
     * Where {@link #leavesQuantity()} starts, from the message's start.
     */
    public static final int LEAVES_QUANTITY_OFFSET = 76;

    /**
     * Where {@link #workingIndicator()} starts, from the message's start.
     */
    public static final int WORKING_INDICATOR_OFFSET = 80;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 81;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 85;

    /**
     * Where {@link #traderMnemonic()} starts, from the message's start.
     */
    public static final int TRADER_MNEMONIC_OFFSET = 86;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 103;

    /**
     * Where {@link #isMarketOpsRequest()} starts, from the message's start.
     */
    public static final int IS_MARKET_OPS_REQUEST_OFFSET = 113;

    /**
     * Where {@link #transactTimeSeconds()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_SECONDS_OFFSET = 114;

    /**
     * Where {@link #transactTimeNanoseconds()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_NANOSECONDS_OFFSET = 118;

    /**
     * Where {@link #orderBook()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_OFFSET = 122;

    /**
     * Where {@link #executionInstruction()} starts, from the message's start.
     */
    public static final int EXECUTION_INSTRUCTION_OFFSET = 123;

    /**
     * Where {@link #multiLegReportingType()} starts, from the message's start.
     */
    public static final int MULTI_LEG_REPORTING_TYPE_OFFSET = 124;

    /**
     * Where {@link #lastOptPx()} starts, from the message's start.
     */
    public static final int LAST_OPT_PX_OFFSET = 125;

    /**
     * The decimal places of {@link #lastOptPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_OPT_PX_DECIMALS = 8;

    /**
     * Where {@link #volatility()} starts, from the message's start.
     */
    public static final int VOLATILITY_OFFSET = 133;

    /**
     * The decimal places of {@link #volatility()}: its raw integer is the value times ten to this power.
     */
    public static final int VOLATILITY_DECIMALS = 8;

    /**
     * Where {@link #secondaryTradeReportId()} starts, from the message's start.
     */
    public static final int SECONDARY_TRADE_REPORT_ID_OFFSET = 141;

    /**
     * Where {@link #indicatorFlags()} starts, from the message's start.
     */
    public static final int INDICATOR_FLAGS_OFFSET = 151;

    private final TextView executionIdView = new TextView(21, (byte) '\u0000', false, true);

    private final TextView clientOrderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView orderIdView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView traderMnemonicView = new TextView(17, (byte) '\u0000', false, true);

    private final TextView accountView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView secondaryTradeReportIdView = new TextView(10, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExecutionReportMessage() {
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
     * Identity of the matching partition the request relates to
     *
     * @return the value
     */
    public short partitionId() {
        return (short) (buffer.getByte(offset + PARTITION_ID_OFFSET) & 0xFF);
    }

    /**
     * Sequence number immediately after that of the last message received from the partition
     *
     * @return the value
     */
    public int sequenceNumber() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_NUMBER_OFFSET);
    }

    /**
     * Unique Identifier of the Execution Report
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView executionId() {
        return executionIdView.wrap(buffer, offset + EXECUTION_ID_OFFSET);
    }

    /**
     * Client specified identifier of the rejected message if it is available
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientOrderId() {
        return clientOrderIdView.wrap(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * Server specified identifier of the order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderId() {
        return orderIdView.wrap(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Execution Type of the order
     *
     * @return the value, or null when the protocol declares none for {@link #executionTypeRaw()}
     */
    public ExecutionType executionType() {
        return ExecutionType.get(executionTypeRaw());
    }

    /**
     * Execution Type of the order
     *
     * @return the value as it was sent
     */
    public char executionTypeRaw() {
        return (char) (buffer.getByte(offset + EXECUTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Status of the order
     *
     * @return the value, or null when the protocol declares none for {@link #orderStatusRaw()}
     */
    public OrderStatus orderStatus() {
        return OrderStatus.get(orderStatusRaw());
    }

    /**
     * Status of the order
     *
     * @return the value as it was sent
     */
    public short orderStatusRaw() {
        return (short) (buffer.getByte(offset + ORDER_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Will be zero or three if login is accepted
     *
     * @return the value
     */
    public int rejectCode() {
        return Codec.getIntLE(buffer, offset + REJECT_CODE_OFFSET);
    }

    /**
     * Executed price of the trade in Zac
     *
     * @return the raw integer, the value times ten to the power of EXECUTED_PRICE_DECIMALS
     */
    public long executedPrice() {
        return Codec.getLongLE(buffer, offset + EXECUTED_PRICE_OFFSET);
    }

    /**
     * Executed quantity
     *
     * @return the value
     */
    public int executedQuantity() {
        return Codec.getIntLE(buffer, offset + EXECUTED_QUANTITY_OFFSET);
    }

    /**
     * Quantity available for further execution
     *
     * @return the value
     */
    public int leavesQuantity() {
        return Codec.getIntLE(buffer, offset + LEAVES_QUANTITY_OFFSET);
    }

    /**
     * Whether the order is currently being worked on
     *
     * @return the value, or null when the protocol declares none for {@link #workingIndicatorRaw()}
     */
    public WorkingIndicator workingIndicator() {
        return WorkingIndicator.get(workingIndicatorRaw());
    }

    /**
     * Whether the order is currently being worked on
     *
     * @return the value as it was sent
     */
    public short workingIndicatorRaw() {
        return (short) (buffer.getByte(offset + WORKING_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Identifier of the instrument the Execution Report is sent for
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getIntLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Side of the order
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of the order
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Concatenated identifier of the Trader Group and the JSE Trader ID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView traderMnemonic() {
        return traderMnemonicView.wrap(buffer, offset + TRADER_MNEMONIC_OFFSET);
    }

    /**
     * Client Account information
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView account() {
        return accountView.wrap(buffer, offset + ACCOUNT_OFFSET);
    }

    /**
     * Whether the request was submitted by Market Operations
     *
     * @return the value, or null when the protocol declares none for {@link #isMarketOpsRequestRaw()}
     */
    public IsMarketOpsRequest isMarketOpsRequest() {
        return IsMarketOpsRequest.get(isMarketOpsRequestRaw());
    }

    /**
     * Whether the request was submitted by Market Operations
     *
     * @return the value as it was sent
     */
    public short isMarketOpsRequestRaw() {
        return (short) (buffer.getByte(offset + IS_MARKET_OPS_REQUEST_OFFSET) & 0xFF);
    }

    /**
     * Seconds elapsed since midnight UTC of 1 January 1970, the first four bytes of Transact Time
     *
     * @return the value
     */
    public long transactTimeSeconds() {
        return Codec.getIntLE(buffer, offset + TRANSACT_TIME_SECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Nanoseconds elapsed since the second, the last four bytes of Transact Time. The document names them microseconds and states accuracy up to nanoseconds, the last three digits being zero
     *
     * @return the value
     */
    public long transactTimeNanoseconds() {
        return Codec.getIntLE(buffer, offset + TRANSACT_TIME_NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order book the order belongs to
     *
     * @return the value, or null when the protocol declares none for {@link #orderBookRaw()}
     */
    public OrderBook orderBook() {
        return OrderBook.get(orderBookRaw());
    }

    /**
     * Order book the order belongs to
     *
     * @return the value as it was sent
     */
    public short orderBookRaw() {
        return (short) (buffer.getByte(offset + ORDER_BOOK_OFFSET) & 0xFF);
    }

    /**
     * Whether hidden limit orders are excluded
     *
     * @return the value, or null when the protocol declares none for {@link #executionInstructionRaw()}
     */
    public ExecutionInstruction executionInstruction() {
        return ExecutionInstruction.get(executionInstructionRaw());
    }

    /**
     * Whether hidden limit orders are excluded
     *
     * @return the value as it was sent
     */
    public byte executionInstructionRaw() {
        return buffer.getByte(offset + EXECUTION_INSTRUCTION_OFFSET);
    }

    /**
     * Type of trade
     *
     * @return the value, or null when the protocol declares none for {@link #multiLegReportingTypeRaw()}
     */
    public MultiLegReportingType multiLegReportingType() {
        return MultiLegReportingType.get(multiLegReportingTypeRaw());
    }

    /**
     * Type of trade
     *
     * @return the value as it was sent
     */
    public short multiLegReportingTypeRaw() {
        return (short) (buffer.getByte(offset + MULTI_LEG_REPORTING_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Price or Converted volatility of the executed options instrument
     *
     * @return the raw integer, the value times ten to the power of LAST_OPT_PX_DECIMALS
     */
    public long lastOptPx() {
        return Codec.getLongLE(buffer, offset + LAST_OPT_PX_OFFSET);
    }

    /**
     * Volatility or Converted Volatility of the executed price of the options instrument
     *
     * @return the raw integer, the value times ten to the power of VOLATILITY_DECIMALS
     */
    public long volatility() {
        return Codec.getLongLE(buffer, offset + VOLATILITY_OFFSET);
    }

    /**
     * Client specified additional order identifier of the new order or order cancel replace request
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView secondaryTradeReportId() {
        return secondaryTradeReportIdView.wrap(buffer, offset + SECONDARY_TRADE_REPORT_ID_OFFSET);
    }

    /**
     * Aggressor or passive side of the trade
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte indicatorFlags() {
        return buffer.getByte(offset + INDICATOR_FLAGS_OFFSET);
    }

    /**
     * Whether the order initiator is the aggressor
     *
     * @return bit 0 of {@link #indicatorFlags()}
     */
    public boolean indicatorFlagsAggressorIndicator() {
        return (indicatorFlags() & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 1 through 7 of {@link #indicatorFlags()}
     */
    public int indicatorFlagsReserved() {
        return (int) ((indicatorFlags() >>> 1) & 0x7FL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("partitionId=").append(partitionId());
        builder.append(", sequenceNumber=").append(sequenceNumber());
        builder.append(", executionId=").append(executionId());
        builder.append(", clientOrderId=").append(clientOrderId());
        builder.append(", orderId=").append(orderId());
        ExecutionType executionType = executionType();
        if (executionType == null) {
            builder.append(", executionType=").append(executionTypeRaw());
        }
        else {
            builder.append(", executionType=").append(executionType.name());
        }
        OrderStatus orderStatus = orderStatus();
        if (orderStatus == null) {
            builder.append(", orderStatus=").append(orderStatusRaw());
        }
        else {
            builder.append(", orderStatus=").append(orderStatus.name());
        }
        builder.append(", rejectCode=").append(rejectCode());
        builder.append(", executedPrice=").append(executedPrice());
        builder.append(", executedQuantity=").append(executedQuantity());
        builder.append(", leavesQuantity=").append(leavesQuantity());
        WorkingIndicator workingIndicator = workingIndicator();
        if (workingIndicator == null) {
            builder.append(", workingIndicator=").append(workingIndicatorRaw());
        }
        else {
            builder.append(", workingIndicator=").append(workingIndicator.name());
        }
        builder.append(", securityId=").append(securityId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", traderMnemonic=").append(traderMnemonic());
        builder.append(", account=").append(account());
        IsMarketOpsRequest isMarketOpsRequest = isMarketOpsRequest();
        if (isMarketOpsRequest == null) {
            builder.append(", isMarketOpsRequest=").append(isMarketOpsRequestRaw());
        }
        else {
            builder.append(", isMarketOpsRequest=").append(isMarketOpsRequest.name());
        }
        builder.append(", transactTimeSeconds=").append(transactTimeSeconds());
        builder.append(", transactTimeNanoseconds=").append(transactTimeNanoseconds());
        OrderBook orderBook = orderBook();
        if (orderBook == null) {
            builder.append(", orderBook=").append(orderBookRaw());
        }
        else {
            builder.append(", orderBook=").append(orderBook.name());
        }
        ExecutionInstruction executionInstruction = executionInstruction();
        if (executionInstruction == null) {
            builder.append(", executionInstruction=").append(executionInstructionRaw());
        }
        else {
            builder.append(", executionInstruction=").append(executionInstruction.name());
        }
        MultiLegReportingType multiLegReportingType = multiLegReportingType();
        if (multiLegReportingType == null) {
            builder.append(", multiLegReportingType=").append(multiLegReportingTypeRaw());
        }
        else {
            builder.append(", multiLegReportingType=").append(multiLegReportingType.name());
        }
        builder.append(", lastOptPx=").append(lastOptPx());
        builder.append(", volatility=").append(volatility());
        builder.append(", secondaryTradeReportId=").append(secondaryTradeReportId());
        builder.append(", indicatorFlags=").append(indicatorFlags());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
