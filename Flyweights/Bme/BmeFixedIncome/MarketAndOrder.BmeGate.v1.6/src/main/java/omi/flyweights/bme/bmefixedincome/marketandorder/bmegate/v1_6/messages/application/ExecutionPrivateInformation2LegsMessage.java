package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application;

import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.AggressorIndicator;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.AggressorIndicator2;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.AlgoFlag;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.CcpCode;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.CcpCode2;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.Designation;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.MarketMechanism;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.OrdStatus;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.OrdStatus2;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.TradeType;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.TradingSessionId;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.TransactionCategory;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Codec;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Flyweight;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Message;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.TextView;

/**
 * Represents the ExecutionPrivateInformation2LegsMessage message from the MarketAndOrder protocol.
 *
 * <p>
 * Sent by the server to inform about a trade where two orders of the user are involved both as Buyer and Seller
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExecutionPrivateInformation2LegsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Execution Private Information 2 Legs Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 184;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #securityCode()} starts, from the message's start.
     */
    public static final int SECURITY_CODE_OFFSET = 4;

    /**
     * Where {@link #transactionDateAndTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_DATE_AND_TIME_OFFSET = 8;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 16;

    /**
     * Where {@link #tradingSessionId()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_ID_OFFSET = 20;

    /**
     * Where {@link #trdMatchId()} starts, from the message's start.
     */
    public static final int TRD_MATCH_ID_OFFSET = 21;

    /**
     * Where {@link #tradeType()} starts, from the message's start.
     */
    public static final int TRADE_TYPE_OFFSET = 25;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 26;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 6;

    /**
     * Where {@link #lastQty()} starts, from the message's start.
     */
    public static final int LAST_QTY_OFFSET = 34;

    /**
     * Where {@link #grossTradeAmt()} starts, from the message's start.
     */
    public static final int GROSS_TRADE_AMT_OFFSET = 38;

    /**
     * The decimal places of {@link #grossTradeAmt()}: its raw integer is the value times ten to this power.
     */
    public static final int GROSS_TRADE_AMT_DECIMALS = 4;

    /**
     * Where {@link #designation()} starts, from the message's start.
     */
    public static final int DESIGNATION_OFFSET = 46;

    /**
     * Where {@link #marketMechanism()} starts, from the message's start.
     */
    public static final int MARKET_MECHANISM_OFFSET = 47;

    /**
     * Where {@link #algoFlag()} starts, from the message's start.
     */
    public static final int ALGO_FLAG_OFFSET = 48;

    /**
     * Where {@link #altLastPx()} starts, from the message's start.
     */
    public static final int ALT_LAST_PX_OFFSET = 49;

    /**
     * The decimal places of {@link #altLastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int ALT_LAST_PX_DECIMALS = 6;

    /**
     * Where {@link #accruedInterestAmt()} starts, from the message's start.
     */
    public static final int ACCRUED_INTEREST_AMT_OFFSET = 57;

    /**
     * The decimal places of {@link #accruedInterestAmt()}: its raw integer is the value times ten to this power.
     */
    public static final int ACCRUED_INTEREST_AMT_DECIMALS = 4;

    /**
     * Where {@link #accruedInterestRateP()} starts, from the message's start.
     */
    public static final int ACCRUED_INTEREST_RATE_P_OFFSET = 65;

    /**
     * The decimal places of {@link #accruedInterestRateP()}: its raw integer is the value times ten to this power.
     */
    public static final int ACCRUED_INTEREST_RATE_P_DECIMALS = 6;

    /**
     * Where {@link #settlDate()} starts, from the message's start.
     */
    public static final int SETTL_DATE_OFFSET = 73;

    /**
     * Where {@link #transactionCategory()} starts, from the message's start.
     */
    public static final int TRANSACTION_CATEGORY_OFFSET = 77;

    /**
     * Where {@link #secondaryOrderId()} starts, from the message's start.
     */
    public static final int SECONDARY_ORDER_ID_OFFSET = 78;

    /**
     * Where {@link #entryDate()} starts, from the message's start.
     */
    public static final int ENTRY_DATE_OFFSET = 82;

    /**
     * Where {@link #priority()} starts, from the message's start.
     */
    public static final int PRIORITY_OFFSET = 86;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 90;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    /**
     * Where {@link #displayQty()} starts, from the message's start.
     */
    public static final int DISPLAY_QTY_OFFSET = 98;

    /**
     * Where {@link #altPrice()} starts, from the message's start.
     */
    public static final int ALT_PRICE_OFFSET = 102;

    /**
     * The decimal places of {@link #altPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ALT_PRICE_DECIMALS = 6;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 110;

    /**
     * Where {@link #secondaryExecId()} starts, from the message's start.
     */
    public static final int SECONDARY_EXEC_ID_OFFSET = 114;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 118;

    /**
     * Where {@link #ordStatus()} starts, from the message's start.
     */
    public static final int ORD_STATUS_OFFSET = 122;

    /**
     * Where {@link #ccpCode()} starts, from the message's start.
     */
    public static final int CCP_CODE_OFFSET = 123;

    /**
     * Where {@link #aggressorIndicator()} starts, from the message's start.
     */
    public static final int AGGRESSOR_INDICATOR_OFFSET = 124;

    /**
     * Where {@link #requestId()} starts, from the message's start.
     */
    public static final int REQUEST_ID_OFFSET = 125;

    /**
     * Where {@link #clientDataId()} starts, from the message's start.
     */
    public static final int CLIENT_DATA_ID_OFFSET = 129;

    /**
     * Where {@link #secondaryOrderId2()} starts, from the message's start.
     */
    public static final int SECONDARY_ORDER_ID_2_OFFSET = 131;

    /**
     * Where {@link #entryDate2()} starts, from the message's start.
     */
    public static final int ENTRY_DATE_2_OFFSET = 135;

    /**
     * Where {@link #priority2()} starts, from the message's start.
     */
    public static final int PRIORITY_2_OFFSET = 139;

    /**
     * Where {@link #price2()} starts, from the message's start.
     */
    public static final int PRICE_2_OFFSET = 143;

    /**
     * The decimal places of {@link #price2()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_2_DECIMALS = 6;

    /**
     * Where {@link #displayQty2()} starts, from the message's start.
     */
    public static final int DISPLAY_QTY_2_OFFSET = 151;

    /**
     * Where {@link #altPrice2()} starts, from the message's start.
     */
    public static final int ALT_PRICE_2_OFFSET = 155;

    /**
     * The decimal places of {@link #altPrice2()}: its raw integer is the value times ten to this power.
     */
    public static final int ALT_PRICE_2_DECIMALS = 6;

    /**
     * Where {@link #orderId2()} starts, from the message's start.
     */
    public static final int ORDER_ID_2_OFFSET = 163;

    /**
     * Where {@link #secondaryExecId2()} starts, from the message's start.
     */
    public static final int SECONDARY_EXEC_ID_2_OFFSET = 167;

    /**
     * Where {@link #orderQty2()} starts, from the message's start.
     */
    public static final int ORDER_QTY_2_OFFSET = 171;

    /**
     * Where {@link #ordStatus2()} starts, from the message's start.
     */
    public static final int ORD_STATUS_2_OFFSET = 175;

    /**
     * Where {@link #ccpCode2()} starts, from the message's start.
     */
    public static final int CCP_CODE_2_OFFSET = 176;

    /**
     * Where {@link #aggressorIndicator2()} starts, from the message's start.
     */
    public static final int AGGRESSOR_INDICATOR_2_OFFSET = 177;

    /**
     * Where {@link #requestId2()} starts, from the message's start.
     */
    public static final int REQUEST_ID_2_OFFSET = 178;

    /**
     * Where {@link #clientDataId2()} starts, from the message's start.
     */
    public static final int CLIENT_DATA_ID_2_OFFSET = 182;

    private final TextView marketSegmentIdView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExecutionPrivateInformation2LegsMessage() {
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
     * Message sequence number
     *
     * @return the value
     */
    public long sequenceNumber() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Instrument (or Book) code
     *
     * @return the value
     */
    public long securityCode() {
        return Codec.getIntLE(buffer, offset + SECURITY_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Transaction Date and Time in nanoseconds since 1-jan-1970 UTC
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionDateAndTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_DATE_AND_TIME_OFFSET);
    }

    /**
     * Segment MIC Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketSegmentId() {
        return marketSegmentIdView.wrap(buffer, offset + MARKET_SEGMENT_ID_OFFSET);
    }

    /**
     * Segment MIC Code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketSegmentIdRaw() {
        return (Codec.getIntBE(buffer, offset + MARKET_SEGMENT_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Trading mode
     *
     * @return the value, or null when the protocol declares none for {@link #tradingSessionIdRaw()}
     */
    public TradingSessionId tradingSessionId() {
        return TradingSessionId.get(tradingSessionIdRaw());
    }

    /**
     * Trading mode
     *
     * @return the value as it was sent
     */
    public short tradingSessionIdRaw() {
        return (short) (buffer.getByte(offset + TRADING_SESSION_ID_OFFSET) & 0xFF);
    }

    /**
     * System Trade Number
     *
     * @return the value
     */
    public long trdMatchId() {
        return Codec.getIntLE(buffer, offset + TRD_MATCH_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade type
     *
     * @return the value, or null when the protocol declares none for {@link #tradeTypeRaw()}
     */
    public TradeType tradeType() {
        return TradeType.get(tradeTypeRaw());
    }

    /**
     * Trade type
     *
     * @return the value as it was sent
     */
    public char tradeTypeRaw() {
        return (char) (buffer.getByte(offset + TRADE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Trade price
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     */
    public long lastPx() {
        return Codec.getLongLE(buffer, offset + LAST_PX_OFFSET);
    }

    /**
     * Current trade volume
     *
     * @return the value
     */
    public long lastQty() {
        return Codec.getIntLE(buffer, offset + LAST_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Premium / Trade amount
     *
     * @return the raw integer, the value times ten to the power of GROSS_TRADE_AMT_DECIMALS
     */
    public long grossTradeAmt() {
        return Codec.getLongLE(buffer, offset + GROSS_TRADE_AMT_OFFSET);
    }

    /**
     * Trade situation
     *
     * @return the value, or null when the protocol declares none for {@link #designationRaw()}
     */
    public Designation designation() {
        return Designation.get(designationRaw());
    }

    /**
     * Trade situation
     *
     * @return the value as it was sent
     */
    public char designationRaw() {
        return (char) (buffer.getByte(offset + DESIGNATION_OFFSET) & 0xFF);
    }

    /**
     * Market Mechanism
     *
     * @return the value, or null when the protocol declares none for {@link #marketMechanismRaw()}
     */
    public MarketMechanism marketMechanism() {
        return MarketMechanism.get(marketMechanismRaw());
    }

    /**
     * Market Mechanism
     *
     * @return the value as it was sent
     */
    public char marketMechanismRaw() {
        return (char) (buffer.getByte(offset + MARKET_MECHANISM_OFFSET) & 0xFF);
    }

    /**
     * Algorithmic flag indicator
     *
     * @return the value, or null when the protocol declares none for {@link #algoFlagRaw()}
     */
    public AlgoFlag algoFlag() {
        return AlgoFlag.get(algoFlagRaw());
    }

    /**
     * Algorithmic flag indicator
     *
     * @return the value as it was sent
     */
    public short algoFlagRaw() {
        return (short) (buffer.getByte(offset + ALGO_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Trade yield or percent of par
     *
     * @return the raw integer, the value times ten to the power of ALT_LAST_PX_DECIMALS
     */
    public long altLastPx() {
        return Codec.getLongLE(buffer, offset + ALT_LAST_PX_OFFSET);
    }

    /**
     * Accrued Interest amount
     *
     * @return the raw integer, the value times ten to the power of ACCRUED_INTEREST_AMT_DECIMALS
     */
    public long accruedInterestAmt() {
        return Codec.getLongLE(buffer, offset + ACCRUED_INTEREST_AMT_OFFSET);
    }

    /**
     * Interest rate of coupon
     *
     * @return the raw integer, the value times ten to the power of ACCRUED_INTEREST_RATE_P_DECIMALS
     */
    public long accruedInterestRateP() {
        return Codec.getLongLE(buffer, offset + ACCRUED_INTEREST_RATE_P_OFFSET);
    }

    /**
     * Settlement date
     *
     * @return the value
     */
    public int settlDate() {
        return Codec.getIntLE(buffer, offset + SETTL_DATE_OFFSET);
    }

    /**
     * Transaction Category
     *
     * @return the value, or null when the protocol declares none for {@link #transactionCategoryRaw()}
     */
    public TransactionCategory transactionCategory() {
        return TransactionCategory.get(transactionCategoryRaw());
    }

    /**
     * Transaction Category
     *
     * @return the value as it was sent
     */
    public char transactionCategoryRaw() {
        return (char) (buffer.getByte(offset + TRANSACTION_CATEGORY_OFFSET) & 0xFF);
    }

    /**
     * System Order Number
     *
     * @return the value
     */
    public long secondaryOrderId() {
        return Codec.getIntLE(buffer, offset + SECONDARY_ORDER_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * System order entry date (when System Order Number was assigned)
     *
     * @return the value
     */
    public int entryDate() {
        return Codec.getIntLE(buffer, offset + ENTRY_DATE_OFFSET);
    }

    /**
     * Priority
     *
     * @return the value
     */
    public long priority() {
        return Codec.getIntLE(buffer, offset + PRIORITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Limit price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Visible pending volume
     *
     * @return the value
     */
    public long displayQty() {
        return Codec.getIntLE(buffer, offset + DISPLAY_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Yield or percent of par
     *
     * @return the raw integer, the value times ten to the power of ALT_PRICE_DECIMALS
     */
    public long altPrice() {
        return Codec.getLongLE(buffer, offset + ALT_PRICE_OFFSET);
    }

    /**
     * Application Order ID (unique at security level)
     *
     * @return the value
     */
    public long orderId() {
        return Codec.getIntLE(buffer, offset + ORDER_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * History number
     *
     * @return the value
     */
    public long secondaryExecId() {
        return Codec.getIntLE(buffer, offset + SECONDARY_EXEC_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total order volume
     *
     * @return the value
     */
    public long orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order Status
     *
     * @return the value, or null when the protocol declares none for {@link #ordStatusRaw()}
     */
    public OrdStatus ordStatus() {
        return OrdStatus.get(ordStatusRaw());
    }

    /**
     * Order Status
     *
     * @return the value as it was sent
     */
    public char ordStatusRaw() {
        return (char) (buffer.getByte(offset + ORD_STATUS_OFFSET) & 0xFF);
    }

    /**
     * CCP Code
     *
     * @return the value, or null when the protocol declares none for {@link #ccpCodeRaw()}
     */
    public CcpCode ccpCode() {
        return CcpCode.get(ccpCodeRaw());
    }

    /**
     * CCP Code
     *
     * @return the value as it was sent
     */
    public char ccpCodeRaw() {
        return (char) (buffer.getByte(offset + CCP_CODE_OFFSET) & 0xFF);
    }

    /**
     * Passive or aggressive indicator
     *
     * @return the value, or null when the protocol declares none for {@link #aggressorIndicatorRaw()}
     */
    public AggressorIndicator aggressorIndicator() {
        return AggressorIndicator.get(aggressorIndicatorRaw());
    }

    /**
     * Passive or aggressive indicator
     *
     * @return the value as it was sent
     */
    public char aggressorIndicatorRaw() {
        return (char) (buffer.getByte(offset + AGGRESSOR_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Request ID (for application feedback)
     *
     * @return the value
     */
    public long requestId() {
        return Codec.getIntLE(buffer, offset + REQUEST_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Client Data ID (to be used as a shortcode in orders and quotes). Valid values: 1-65535 (in response messages, 0 means no ClientDataID used)
     *
     * @return the value
     */
    public int clientDataId() {
        return Codec.getShortLE(buffer, offset + CLIENT_DATA_ID_OFFSET) & 0xFFFF;
    }

    /**
     * System Order Number
     *
     * @return the value
     */
    public long secondaryOrderId2() {
        return Codec.getIntLE(buffer, offset + SECONDARY_ORDER_ID_2_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * System order entry date (when System Order Number was assigned)
     *
     * @return the value
     */
    public int entryDate2() {
        return Codec.getIntLE(buffer, offset + ENTRY_DATE_2_OFFSET);
    }

    /**
     * Priority
     *
     * @return the value
     */
    public long priority2() {
        return Codec.getIntLE(buffer, offset + PRIORITY_2_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Limit price
     *
     * @return the raw integer, the value times ten to the power of PRICE_2_DECIMALS
     */
    public long price2() {
        return Codec.getLongLE(buffer, offset + PRICE_2_OFFSET);
    }

    /**
     * Visible pending volume
     *
     * @return the value
     */
    public long displayQty2() {
        return Codec.getIntLE(buffer, offset + DISPLAY_QTY_2_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Yield or percent of par
     *
     * @return the raw integer, the value times ten to the power of ALT_PRICE_2_DECIMALS
     */
    public long altPrice2() {
        return Codec.getLongLE(buffer, offset + ALT_PRICE_2_OFFSET);
    }

    /**
     * Application Order ID (unique at security level)
     *
     * @return the value
     */
    public long orderId2() {
        return Codec.getIntLE(buffer, offset + ORDER_ID_2_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * History number
     *
     * @return the value
     */
    public long secondaryExecId2() {
        return Codec.getIntLE(buffer, offset + SECONDARY_EXEC_ID_2_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total order volume
     *
     * @return the value
     */
    public long orderQty2() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_2_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order Status
     *
     * @return the value, or null when the protocol declares none for {@link #ordStatus2Raw()}
     */
    public OrdStatus2 ordStatus2() {
        return OrdStatus2.get(ordStatus2Raw());
    }

    /**
     * Order Status
     *
     * @return the value as it was sent
     */
    public char ordStatus2Raw() {
        return (char) (buffer.getByte(offset + ORD_STATUS_2_OFFSET) & 0xFF);
    }

    /**
     * CCP Code
     *
     * @return the value, or null when the protocol declares none for {@link #ccpCode2Raw()}
     */
    public CcpCode2 ccpCode2() {
        return CcpCode2.get(ccpCode2Raw());
    }

    /**
     * CCP Code
     *
     * @return the value as it was sent
     */
    public char ccpCode2Raw() {
        return (char) (buffer.getByte(offset + CCP_CODE_2_OFFSET) & 0xFF);
    }

    /**
     * Passive or aggressive indicator
     *
     * @return the value, or null when the protocol declares none for {@link #aggressorIndicator2Raw()}
     */
    public AggressorIndicator2 aggressorIndicator2() {
        return AggressorIndicator2.get(aggressorIndicator2Raw());
    }

    /**
     * Passive or aggressive indicator
     *
     * @return the value as it was sent
     */
    public char aggressorIndicator2Raw() {
        return (char) (buffer.getByte(offset + AGGRESSOR_INDICATOR_2_OFFSET) & 0xFF);
    }

    /**
     * Request ID (for application feedback)
     *
     * @return the value
     */
    public long requestId2() {
        return Codec.getIntLE(buffer, offset + REQUEST_ID_2_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Client Data ID (to be used as a shortcode in orders and quotes). Valid values: 1-65535 (in response messages, 0 means no ClientDataID used)
     *
     * @return the value
     */
    public int clientDataId2() {
        return Codec.getShortLE(buffer, offset + CLIENT_DATA_ID_2_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequenceNumber=").append(sequenceNumber());
        builder.append(", securityCode=").append(securityCode());
        builder.append(", transactionDateAndTime=").append(transactionDateAndTime());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        TradingSessionId tradingSessionId = tradingSessionId();
        if (tradingSessionId == null) {
            builder.append(", tradingSessionId=").append(tradingSessionIdRaw());
        }
        else {
            builder.append(", tradingSessionId=").append(tradingSessionId.name());
        }
        builder.append(", trdMatchId=").append(trdMatchId());
        TradeType tradeType = tradeType();
        if (tradeType == null) {
            builder.append(", tradeType=").append(tradeTypeRaw());
        }
        else {
            builder.append(", tradeType=").append(tradeType.name());
        }
        builder.append(", lastPx=").append(lastPx());
        builder.append(", lastQty=").append(lastQty());
        builder.append(", grossTradeAmt=").append(grossTradeAmt());
        Designation designation = designation();
        if (designation == null) {
            builder.append(", designation=").append(designationRaw());
        }
        else {
            builder.append(", designation=").append(designation.name());
        }
        MarketMechanism marketMechanism = marketMechanism();
        if (marketMechanism == null) {
            builder.append(", marketMechanism=").append(marketMechanismRaw());
        }
        else {
            builder.append(", marketMechanism=").append(marketMechanism.name());
        }
        AlgoFlag algoFlag = algoFlag();
        if (algoFlag == null) {
            builder.append(", algoFlag=").append(algoFlagRaw());
        }
        else {
            builder.append(", algoFlag=").append(algoFlag.name());
        }
        builder.append(", altLastPx=").append(altLastPx());
        builder.append(", accruedInterestAmt=").append(accruedInterestAmt());
        builder.append(", accruedInterestRateP=").append(accruedInterestRateP());
        builder.append(", settlDate=").append(settlDate());
        TransactionCategory transactionCategory = transactionCategory();
        if (transactionCategory == null) {
            builder.append(", transactionCategory=").append(transactionCategoryRaw());
        }
        else {
            builder.append(", transactionCategory=").append(transactionCategory.name());
        }
        builder.append(", secondaryOrderId=").append(secondaryOrderId());
        builder.append(", entryDate=").append(entryDate());
        builder.append(", priority=").append(priority());
        builder.append(", price=").append(price());
        builder.append(", displayQty=").append(displayQty());
        builder.append(", altPrice=").append(altPrice());
        builder.append(", orderId=").append(orderId());
        builder.append(", secondaryExecId=").append(secondaryExecId());
        builder.append(", orderQty=").append(orderQty());
        OrdStatus ordStatus = ordStatus();
        if (ordStatus == null) {
            builder.append(", ordStatus=").append(ordStatusRaw());
        }
        else {
            builder.append(", ordStatus=").append(ordStatus.name());
        }
        CcpCode ccpCode = ccpCode();
        if (ccpCode == null) {
            builder.append(", ccpCode=").append(ccpCodeRaw());
        }
        else {
            builder.append(", ccpCode=").append(ccpCode.name());
        }
        AggressorIndicator aggressorIndicator = aggressorIndicator();
        if (aggressorIndicator == null) {
            builder.append(", aggressorIndicator=").append(aggressorIndicatorRaw());
        }
        else {
            builder.append(", aggressorIndicator=").append(aggressorIndicator.name());
        }
        builder.append(", requestId=").append(requestId());
        builder.append(", clientDataId=").append(clientDataId());
        builder.append(", secondaryOrderId2=").append(secondaryOrderId2());
        builder.append(", entryDate2=").append(entryDate2());
        builder.append(", priority2=").append(priority2());
        builder.append(", price2=").append(price2());
        builder.append(", displayQty2=").append(displayQty2());
        builder.append(", altPrice2=").append(altPrice2());
        builder.append(", orderId2=").append(orderId2());
        builder.append(", secondaryExecId2=").append(secondaryExecId2());
        builder.append(", orderQty2=").append(orderQty2());
        OrdStatus2 ordStatus2 = ordStatus2();
        if (ordStatus2 == null) {
            builder.append(", ordStatus2=").append(ordStatus2Raw());
        }
        else {
            builder.append(", ordStatus2=").append(ordStatus2.name());
        }
        CcpCode2 ccpCode2 = ccpCode2();
        if (ccpCode2 == null) {
            builder.append(", ccpCode2=").append(ccpCode2Raw());
        }
        else {
            builder.append(", ccpCode2=").append(ccpCode2.name());
        }
        AggressorIndicator2 aggressorIndicator2 = aggressorIndicator2();
        if (aggressorIndicator2 == null) {
            builder.append(", aggressorIndicator2=").append(aggressorIndicator2Raw());
        }
        else {
            builder.append(", aggressorIndicator2=").append(aggressorIndicator2.name());
        }
        builder.append(", requestId2=").append(requestId2());
        builder.append(", clientDataId2=").append(clientDataId2());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
