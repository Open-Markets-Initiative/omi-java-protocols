package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application;

import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.AlgoFlag;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.AmendedTradeType;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.BencRfptFlag;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.DeferralWaiver;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.Designation;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.LastChangeFlag;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.MarketMechanism;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.PostDeferralPublicationType;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.PreTradeTransparencyWaiver;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.TradePriceCondition;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.TradeType;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.TradingSessionId;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.TransactionCategory;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Codec;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Flyweight;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Message;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.TextView;

/**
 * Represents the TradeTradeAmendmentOrCancellationMessage message from the MarketAndOrder protocol.
 *
 * <p>
 * Sent by the server to inform about a trade produced due to any reason other than order matching, also to inform about trades produced due to order matching in a Dark pool. In this message, all fields with the suffix 2 refer to the sell order, and the ones without the suffix refer either to both legs or the buy order
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeTradeAmendmentOrCancellationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Trade Amendment Or Cancellation Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 125;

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
     * Where {@link #lastChangeFlag()} starts, from the message's start.
     */
    public static final int LAST_CHANGE_FLAG_OFFSET = 78;

    /**
     * Where {@link #bencRfptFlag()} starts, from the message's start.
     */
    public static final int BENC_RFPT_FLAG_OFFSET = 79;

    /**
     * Where {@link #tradePriceCondition()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_CONDITION_OFFSET = 80;

    /**
     * Where {@link #preTradeTransparencyWaiver()} starts, from the message's start.
     */
    public static final int PRE_TRADE_TRANSPARENCY_WAIVER_OFFSET = 81;

    /**
     * Where {@link #deferralWaiver()} starts, from the message's start.
     */
    public static final int DEFERRAL_WAIVER_OFFSET = 82;

    /**
     * Where {@link #postDeferralPublicationType()} starts, from the message's start.
     */
    public static final int POST_DEFERRAL_PUBLICATION_TYPE_OFFSET = 83;

    /**
     * Where {@link #publishDateAndTime()} starts, from the message's start.
     */
    public static final int PUBLISH_DATE_AND_TIME_OFFSET = 84;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 92;

    /**
     * Where {@link #tradeSessionDate()} starts, from the message's start.
     */
    public static final int TRADE_SESSION_DATE_OFFSET = 100;

    /**
     * Where {@link #settlDate2()} starts, from the message's start.
     */
    public static final int SETTL_DATE_2_OFFSET = 104;

    /**
     * Where {@link #endCash()} starts, from the message's start.
     */
    public static final int END_CASH_OFFSET = 108;

    /**
     * The decimal places of {@link #endCash()}: its raw integer is the value times ten to this power.
     */
    public static final int END_CASH_DECIMALS = 4;

    /**
     * Where {@link #amendedTradeType()} starts, from the message's start.
     */
    public static final int AMENDED_TRADE_TYPE_OFFSET = 116;

    /**
     * Where {@link #execRefId()} starts, from the message's start.
     */
    public static final int EXEC_REF_ID_OFFSET = 117;

    /**
     * Where {@link #amendedTradeDate()} starts, from the message's start.
     */
    public static final int AMENDED_TRADE_DATE_OFFSET = 121;

    private final TextView marketSegmentIdView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeTradeAmendmentOrCancellationMessage() {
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
     * Indicates if this trade changes the instrument Last price
     *
     * @return the value, or null when the protocol declares none for {@link #lastChangeFlagRaw()}
     */
    public LastChangeFlag lastChangeFlag() {
        return LastChangeFlag.get(lastChangeFlagRaw());
    }

    /**
     * Indicates if this trade changes the instrument Last price
     *
     * @return the value as it was sent
     */
    public short lastChangeFlagRaw() {
        return (short) (buffer.getByte(offset + LAST_CHANGE_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Benchmark or Reference Price Indicator MMT
     *
     * @return the value, or null when the protocol declares none for {@link #bencRfptFlagRaw()}
     */
    public BencRfptFlag bencRfptFlag() {
        return BencRfptFlag.get(bencRfptFlagRaw());
    }

    /**
     * Benchmark or Reference Price Indicator MMT
     *
     * @return the value as it was sent
     */
    public char bencRfptFlagRaw() {
        return (char) (buffer.getByte(offset + BENC_RFPT_FLAG_OFFSET) & 0xFF);
    }

    /**
     * MMT 3.8
     *
     * @return the value, or null when the protocol declares none for {@link #tradePriceConditionRaw()}
     */
    public TradePriceCondition tradePriceCondition() {
        return TradePriceCondition.get(tradePriceConditionRaw());
    }

    /**
     * MMT 3.8
     *
     * @return the value as it was sent
     */
    public char tradePriceConditionRaw() {
        return (char) (buffer.getByte(offset + TRADE_PRICE_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * Pre-trade transparency waiver
     *
     * @return the value, or null when the protocol declares none for {@link #preTradeTransparencyWaiverRaw()}
     */
    public PreTradeTransparencyWaiver preTradeTransparencyWaiver() {
        return PreTradeTransparencyWaiver.get(preTradeTransparencyWaiverRaw());
    }

    /**
     * Pre-trade transparency waiver
     *
     * @return the value as it was sent
     */
    public char preTradeTransparencyWaiverRaw() {
        return (char) (buffer.getByte(offset + PRE_TRADE_TRANSPARENCY_WAIVER_OFFSET) & 0xFF);
    }

    /**
     * Deferral Waiver
     *
     * @return the value, or null when the protocol declares none for {@link #deferralWaiverRaw()}
     */
    public DeferralWaiver deferralWaiver() {
        return DeferralWaiver.get(deferralWaiverRaw());
    }

    /**
     * Deferral Waiver
     *
     * @return the value as it was sent
     */
    public char deferralWaiverRaw() {
        return (char) (buffer.getByte(offset + DEFERRAL_WAIVER_OFFSET) & 0xFF);
    }

    /**
     * Post-deferral publication type
     *
     * @return the value, or null when the protocol declares none for {@link #postDeferralPublicationTypeRaw()}
     */
    public PostDeferralPublicationType postDeferralPublicationType() {
        return PostDeferralPublicationType.get(postDeferralPublicationTypeRaw());
    }

    /**
     * Post-deferral publication type
     *
     * @return the value as it was sent
     */
    public char postDeferralPublicationTypeRaw() {
        return (char) (buffer.getByte(offset + POST_DEFERRAL_PUBLICATION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Publication Date and Time in nanoseconds since 1-jan-1970 UTC
     *
     * @return nanoseconds since the Unix epoch
     */
    public long publishDateAndTime() {
        return Codec.getLongLE(buffer, offset + PUBLISH_DATE_AND_TIME_OFFSET);
    }

    /**
     * Trade date and time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long tradeDate() {
        return Codec.getLongLE(buffer, offset + TRADE_DATE_OFFSET);
    }

    /**
     * Trade Session Date
     *
     * @return the value
     */
    public int tradeSessionDate() {
        return Codec.getIntLE(buffer, offset + TRADE_SESSION_DATE_OFFSET);
    }

    /**
     * Settlement date of the second leg
     *
     * @return the value
     */
    public int settlDate2() {
        return Codec.getIntLE(buffer, offset + SETTL_DATE_2_OFFSET);
    }

    /**
     * Amount to be settled at the end of the Repo Trade
     *
     * @return the raw integer, the value times ten to the power of END_CASH_DECIMALS
     */
    public long endCash() {
        return Codec.getLongLE(buffer, offset + END_CASH_OFFSET);
    }

    /**
     * Trade type of the amended/cancelled trade
     *
     * @return the value, or null when the protocol declares none for {@link #amendedTradeTypeRaw()}
     */
    public AmendedTradeType amendedTradeType() {
        return AmendedTradeType.get(amendedTradeTypeRaw());
    }

    /**
     * Trade type of the amended/cancelled trade
     *
     * @return the value as it was sent
     */
    public char amendedTradeTypeRaw() {
        return (char) (buffer.getByte(offset + AMENDED_TRADE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * System Trade Number of the amended/cancelled trade
     *
     * @return the value
     */
    public long execRefId() {
        return Codec.getIntLE(buffer, offset + EXEC_REF_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Date of the amended/cancelled trade
     *
     * @return the value
     */
    public int amendedTradeDate() {
        return Codec.getIntLE(buffer, offset + AMENDED_TRADE_DATE_OFFSET);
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
        LastChangeFlag lastChangeFlag = lastChangeFlag();
        if (lastChangeFlag == null) {
            builder.append(", lastChangeFlag=").append(lastChangeFlagRaw());
        }
        else {
            builder.append(", lastChangeFlag=").append(lastChangeFlag.name());
        }
        BencRfptFlag bencRfptFlag = bencRfptFlag();
        if (bencRfptFlag == null) {
            builder.append(", bencRfptFlag=").append(bencRfptFlagRaw());
        }
        else {
            builder.append(", bencRfptFlag=").append(bencRfptFlag.name());
        }
        TradePriceCondition tradePriceCondition = tradePriceCondition();
        if (tradePriceCondition == null) {
            builder.append(", tradePriceCondition=").append(tradePriceConditionRaw());
        }
        else {
            builder.append(", tradePriceCondition=").append(tradePriceCondition.name());
        }
        PreTradeTransparencyWaiver preTradeTransparencyWaiver = preTradeTransparencyWaiver();
        if (preTradeTransparencyWaiver == null) {
            builder.append(", preTradeTransparencyWaiver=").append(preTradeTransparencyWaiverRaw());
        }
        else {
            builder.append(", preTradeTransparencyWaiver=").append(preTradeTransparencyWaiver.name());
        }
        DeferralWaiver deferralWaiver = deferralWaiver();
        if (deferralWaiver == null) {
            builder.append(", deferralWaiver=").append(deferralWaiverRaw());
        }
        else {
            builder.append(", deferralWaiver=").append(deferralWaiver.name());
        }
        PostDeferralPublicationType postDeferralPublicationType = postDeferralPublicationType();
        if (postDeferralPublicationType == null) {
            builder.append(", postDeferralPublicationType=").append(postDeferralPublicationTypeRaw());
        }
        else {
            builder.append(", postDeferralPublicationType=").append(postDeferralPublicationType.name());
        }
        builder.append(", publishDateAndTime=").append(publishDateAndTime());
        builder.append(", tradeDate=").append(tradeDate());
        builder.append(", tradeSessionDate=").append(tradeSessionDate());
        builder.append(", settlDate2=").append(settlDate2());
        builder.append(", endCash=").append(endCash());
        AmendedTradeType amendedTradeType = amendedTradeType();
        if (amendedTradeType == null) {
            builder.append(", amendedTradeType=").append(amendedTradeTypeRaw());
        }
        else {
            builder.append(", amendedTradeType=").append(amendedTradeType.name());
        }
        builder.append(", execRefId=").append(execRefId());
        builder.append(", amendedTradeDate=").append(amendedTradeDate());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
