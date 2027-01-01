package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application;

import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.AlgoFlag;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.Designation;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.MarketMechanism;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.TradeType;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.TradingSessionId;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.TransactionCategory;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Codec;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Flyweight;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Message;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.TextView;

/**
 * Represents the TradeMarketPostTransparencyInformationTopOfBookMessage message from the MarketAndOrder protocol.
 *
 * <p>
 * Used by the server to communicate trade information related to trades resulting from order matching in channels C/D and E/F. It is also used in channels A/B when the trade is the result of order matching at the end of an auction period (where only top-of-book information is shown)
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeMarketPostTransparencyInformationTopOfBookMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Market Post Transparency Information Top Of Book Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 78;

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

    private final TextView marketSegmentIdView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeMarketPostTransparencyInformationTopOfBookMessage() {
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
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
