package omi.flyweights.eurex.t7.xti.fbe.v12_0.messages.application;

import omi.flyweights.eurex.t7.xti.fbe.v12_0.enums.ApplId;
import omi.flyweights.eurex.t7.xti.fbe.v12_0.enums.ApplResendFlag;
import omi.flyweights.eurex.t7.xti.fbe.v12_0.enums.LastFragment;
import omi.flyweights.eurex.t7.xti.fbe.v12_0.enums.QuoteCancelReason;
import omi.flyweights.eurex.t7.xti.fbe.v12_0.enums.QuoteEventReason;
import omi.flyweights.eurex.t7.xti.fbe.v12_0.enums.QuotingFrequency;
import omi.flyweights.eurex.t7.xti.fbe.v12_0.enums.QuotingStatus;
import omi.flyweights.eurex.t7.xti.fbe.v12_0.enums.TradingCapacity;
import omi.flyweights.eurex.t7.xti.fbe.v12_0.types.Codec;
import omi.flyweights.eurex.t7.xti.fbe.v12_0.types.Flyweight;
import omi.flyweights.eurex.t7.xti.fbe.v12_0.types.Message;
import omi.flyweights.eurex.t7.xti.fbe.v12_0.types.TextView;

/**
 * Represents the XetraEnLightQuoteNotification message from the Xti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class XetraEnLightQuoteNotification extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Xetra En Light Quote Notification";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 186;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 2;

    /**
     * Where {@link #applSeqNum()} starts, from the message's start.
     */
    public static final int APPL_SEQ_NUM_OFFSET = 10;

    /**
     * Where {@link #applSubId()} starts, from the message's start.
     */
    public static final int APPL_SUB_ID_OFFSET = 18;

    /**
     * Where {@link #partitionId()} starts, from the message's start.
     */
    public static final int PARTITION_ID_OFFSET = 22;

    /**
     * Where {@link #applResendFlag()} starts, from the message's start.
     */
    public static final int APPL_RESEND_FLAG_OFFSET = 24;

    /**
     * Where {@link #applId()} starts, from the message's start.
     */
    public static final int APPL_ID_OFFSET = 25;

    /**
     * Where {@link #lastFragment()} starts, from the message's start.
     */
    public static final int LAST_FRAGMENT_OFFSET = 26;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 34;

    /**
     * Where {@link #quoteId()} starts, from the message's start.
     */
    public static final int QUOTE_ID_OFFSET = 42;

    /**
     * Where {@link #secondaryQuoteId()} starts, from the message's start.
     */
    public static final int SECONDARY_QUOTE_ID_OFFSET = 50;

    /**
     * Where {@link #bidPx()} starts, from the message's start.
     */
    public static final int BID_PX_OFFSET = 58;

    /**
     * The decimal places of {@link #bidPx()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PX_DECIMALS = 8;

    /**
     * Where {@link #bidSize()} starts, from the message's start.
     */
    public static final int BID_SIZE_OFFSET = 66;

    /**
     * The decimal places of {@link #bidSize()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_SIZE_DECIMALS = 4;

    /**
     * Where {@link #offerPx()} starts, from the message's start.
     */
    public static final int OFFER_PX_OFFSET = 74;

    /**
     * The decimal places of {@link #offerPx()}: its raw integer is the value times ten to this power.
     */
    public static final int OFFER_PX_DECIMALS = 8;

    /**
     * Where {@link #offerSize()} starts, from the message's start.
     */
    public static final int OFFER_SIZE_OFFSET = 82;

    /**
     * The decimal places of {@link #offerSize()}: its raw integer is the value times ten to this power.
     */
    public static final int OFFER_SIZE_DECIMALS = 4;

    /**
     * Where {@link #expireTime()} starts, from the message's start.
     */
    public static final int EXPIRE_TIME_OFFSET = 90;

    /**
     * Where {@link #negotiationId()} starts, from the message's start.
     */
    public static final int NEGOTIATION_ID_OFFSET = 98;

    /**
     * Where {@link #tradingCapacity()} starts, from the message's start.
     */
    public static final int TRADING_CAPACITY_OFFSET = 102;

    /**
     * Where {@link #quotingStatus()} starts, from the message's start.
     */
    public static final int QUOTING_STATUS_OFFSET = 103;

    /**
     * Where {@link #quoteEventReason()} starts, from the message's start.
     */
    public static final int QUOTE_EVENT_REASON_OFFSET = 104;

    /**
     * Where {@link #quoteCancelReason()} starts, from the message's start.
     */
    public static final int QUOTE_CANCEL_REASON_OFFSET = 105;

    /**
     * Where {@link #quotingFrequency()} starts, from the message's start.
     */
    public static final int QUOTING_FREQUENCY_OFFSET = 106;

    /**
     * Where {@link #partyExecutingFirm()} starts, from the message's start.
     */
    public static final int PARTY_EXECUTING_FIRM_OFFSET = 107;

    /**
     * Where {@link #partyExecutingTrader()} starts, from the message's start.
     */
    public static final int PARTY_EXECUTING_TRADER_OFFSET = 112;

    /**
     * Where {@link #partyEnteringTrader()} starts, from the message's start.
     */
    public static final int PARTY_ENTERING_TRADER_OFFSET = 118;

    /**
     * Where {@link #quoteReqId()} starts, from the message's start.
     */
    public static final int QUOTE_REQ_ID_OFFSET = 124;

    /**
     * Where {@link #freeText1()} starts, from the message's start.
     */
    public static final int FREE_TEXT_1_OFFSET = 144;

    /**
     * Where {@link #freeText2()} starts, from the message's start.
     */
    public static final int FREE_TEXT_2_OFFSET = 156;

    /**
     * Where {@link #freeText4()} starts, from the message's start.
     */
    public static final int FREE_TEXT_4_OFFSET = 168;

    private final TextView partyExecutingFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView partyExecutingTraderView = new TextView(6, (byte) ' ', false, true);

    private final TextView partyEnteringTraderView = new TextView(6, (byte) ' ', false, true);

    private final TextView quoteReqIdView = new TextView(20, (byte) ' ', false, true);

    private final TextView freeText1View = new TextView(12, (byte) ' ', false, true);

    private final TextView freeText2View = new TextView(12, (byte) ' ', false, true);

    private final TextView freeText4View = new TextView(16, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public XetraEnLightQuoteNotification() {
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
     * Sending Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * Appl Seq Num
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long applSeqNum() {
        return Codec.getLongLE(buffer, offset + APPL_SEQ_NUM_OFFSET);
    }

    /**
     * Appl Sub Id
     *
     * @return the value
     */
    public long applSubId() {
        return Codec.getIntLE(buffer, offset + APPL_SUB_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Partition Id
     *
     * @return the value
     */
    public int partitionId() {
        return Codec.getShortLE(buffer, offset + PARTITION_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Appl Resend Flag
     *
     * @return the value, or null when the protocol declares none for {@link #applResendFlagRaw()}
     */
    public ApplResendFlag applResendFlag() {
        return ApplResendFlag.get(applResendFlagRaw());
    }

    /**
     * Appl Resend Flag
     *
     * @return the value as it was sent
     */
    public short applResendFlagRaw() {
        return (short) (buffer.getByte(offset + APPL_RESEND_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Appl Id
     *
     * @return the value, or null when the protocol declares none for {@link #applIdRaw()}
     */
    public ApplId applId() {
        return ApplId.get(applIdRaw());
    }

    /**
     * Appl Id
     *
     * @return the value as it was sent
     */
    public short applIdRaw() {
        return (short) (buffer.getByte(offset + APPL_ID_OFFSET) & 0xFF);
    }

    /**
     * Last Fragment
     *
     * @return the value, or null when the protocol declares none for {@link #lastFragmentRaw()}
     */
    public LastFragment lastFragment() {
        return LastFragment.get(lastFragmentRaw());
    }

    /**
     * Last Fragment
     *
     * @return the value as it was sent
     */
    public short lastFragmentRaw() {
        return (short) (buffer.getByte(offset + LAST_FRAGMENT_OFFSET) & 0xFF);
    }

    /**
     * Transact Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Quote Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quoteId() {
        return Codec.getLongLE(buffer, offset + QUOTE_ID_OFFSET);
    }

    /**
     * Secondary Quote Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long secondaryQuoteId() {
        return Codec.getLongLE(buffer, offset + SECONDARY_QUOTE_ID_OFFSET);
    }

    /**
     * Bid Px
     *
     * @return the raw integer, the value times ten to the power of BID_PX_DECIMALS
     */
    public long bidPx() {
        return Codec.getLongLE(buffer, offset + BID_PX_OFFSET);
    }

    /**
     * Bid Size
     *
     * @return the raw integer, the value times ten to the power of BID_SIZE_DECIMALS
     */
    public long bidSize() {
        return Codec.getLongLE(buffer, offset + BID_SIZE_OFFSET);
    }

    /**
     * Offer Px
     *
     * @return the raw integer, the value times ten to the power of OFFER_PX_DECIMALS
     */
    public long offerPx() {
        return Codec.getLongLE(buffer, offset + OFFER_PX_OFFSET);
    }

    /**
     * Offer Size
     *
     * @return the raw integer, the value times ten to the power of OFFER_SIZE_DECIMALS
     */
    public long offerSize() {
        return Codec.getLongLE(buffer, offset + OFFER_SIZE_OFFSET);
    }

    /**
     * Expire Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long expireTime() {
        return Codec.getLongLE(buffer, offset + EXPIRE_TIME_OFFSET);
    }

    /**
     * Negotiation Id
     *
     * @return the value
     */
    public long negotiationId() {
        return Codec.getIntLE(buffer, offset + NEGOTIATION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trading Capacity
     *
     * @return the value, or null when the protocol declares none for {@link #tradingCapacityRaw()}
     */
    public TradingCapacity tradingCapacity() {
        return TradingCapacity.get(tradingCapacityRaw());
    }

    /**
     * Trading Capacity
     *
     * @return the value as it was sent
     */
    public short tradingCapacityRaw() {
        return (short) (buffer.getByte(offset + TRADING_CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Quoting Status
     *
     * @return the value, or null when the protocol declares none for {@link #quotingStatusRaw()}
     */
    public QuotingStatus quotingStatus() {
        return QuotingStatus.get(quotingStatusRaw());
    }

    /**
     * Quoting Status
     *
     * @return the value as it was sent
     */
    public short quotingStatusRaw() {
        return (short) (buffer.getByte(offset + QUOTING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Quote Event Reason
     *
     * @return the value, or null when the protocol declares none for {@link #quoteEventReasonRaw()}
     */
    public QuoteEventReason quoteEventReason() {
        return QuoteEventReason.get(quoteEventReasonRaw());
    }

    /**
     * Quote Event Reason
     *
     * @return the value as it was sent
     */
    public short quoteEventReasonRaw() {
        return (short) (buffer.getByte(offset + QUOTE_EVENT_REASON_OFFSET) & 0xFF);
    }

    /**
     * Quote Cancel Reason
     *
     * @return the value, or null when the protocol declares none for {@link #quoteCancelReasonRaw()}
     */
    public QuoteCancelReason quoteCancelReason() {
        return QuoteCancelReason.get(quoteCancelReasonRaw());
    }

    /**
     * Quote Cancel Reason
     *
     * @return the value as it was sent
     */
    public short quoteCancelReasonRaw() {
        return (short) (buffer.getByte(offset + QUOTE_CANCEL_REASON_OFFSET) & 0xFF);
    }

    /**
     * Quoting Frequency
     *
     * @return the value, or null when the protocol declares none for {@link #quotingFrequencyRaw()}
     */
    public QuotingFrequency quotingFrequency() {
        return QuotingFrequency.get(quotingFrequencyRaw());
    }

    /**
     * Quoting Frequency
     *
     * @return the value as it was sent
     */
    public short quotingFrequencyRaw() {
        return (short) (buffer.getByte(offset + QUOTING_FREQUENCY_OFFSET) & 0xFF);
    }

    /**
     * Party Executing Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyExecutingFirm() {
        return partyExecutingFirmView.wrap(buffer, offset + PARTY_EXECUTING_FIRM_OFFSET);
    }

    /**
     * Party Executing Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long partyExecutingFirmRaw() {
        return Codec.getUnsigned5BE(buffer, offset + PARTY_EXECUTING_FIRM_OFFSET);
    }

    /**
     * Party Executing Trader
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyExecutingTrader() {
        return partyExecutingTraderView.wrap(buffer, offset + PARTY_EXECUTING_TRADER_OFFSET);
    }

    /**
     * Party Executing Trader
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long partyExecutingTraderRaw() {
        return Codec.getUnsigned6BE(buffer, offset + PARTY_EXECUTING_TRADER_OFFSET);
    }

    /**
     * Party Entering Trader
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyEnteringTrader() {
        return partyEnteringTraderView.wrap(buffer, offset + PARTY_ENTERING_TRADER_OFFSET);
    }

    /**
     * Party Entering Trader
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long partyEnteringTraderRaw() {
        return Codec.getUnsigned6BE(buffer, offset + PARTY_ENTERING_TRADER_OFFSET);
    }

    /**
     * Quote Req Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quoteReqId() {
        return quoteReqIdView.wrap(buffer, offset + QUOTE_REQ_ID_OFFSET);
    }

    /**
     * Free Text 1
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView freeText1() {
        return freeText1View.wrap(buffer, offset + FREE_TEXT_1_OFFSET);
    }

    /**
     * Free Text 2
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView freeText2() {
        return freeText2View.wrap(buffer, offset + FREE_TEXT_2_OFFSET);
    }

    /**
     * Free Text 4
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView freeText4() {
        return freeText4View.wrap(buffer, offset + FREE_TEXT_4_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sendingTime=").append(sendingTime());
        builder.append(", applSeqNum=").append(Long.toUnsignedString(applSeqNum()));
        builder.append(", applSubId=").append(applSubId());
        builder.append(", partitionId=").append(partitionId());
        ApplResendFlag applResendFlag = applResendFlag();
        if (applResendFlag == null) {
            builder.append(", applResendFlag=").append(applResendFlagRaw());
        }
        else {
            builder.append(", applResendFlag=").append(applResendFlag.name());
        }
        ApplId applId = applId();
        if (applId == null) {
            builder.append(", applId=").append(applIdRaw());
        }
        else {
            builder.append(", applId=").append(applId.name());
        }
        LastFragment lastFragment = lastFragment();
        if (lastFragment == null) {
            builder.append(", lastFragment=").append(lastFragmentRaw());
        }
        else {
            builder.append(", lastFragment=").append(lastFragment.name());
        }
        builder.append(", transactTime=").append(transactTime());
        builder.append(", quoteId=").append(Long.toUnsignedString(quoteId()));
        builder.append(", secondaryQuoteId=").append(Long.toUnsignedString(secondaryQuoteId()));
        builder.append(", bidPx=").append(bidPx());
        builder.append(", bidSize=").append(bidSize());
        builder.append(", offerPx=").append(offerPx());
        builder.append(", offerSize=").append(offerSize());
        builder.append(", expireTime=").append(expireTime());
        builder.append(", negotiationId=").append(negotiationId());
        TradingCapacity tradingCapacity = tradingCapacity();
        if (tradingCapacity == null) {
            builder.append(", tradingCapacity=").append(tradingCapacityRaw());
        }
        else {
            builder.append(", tradingCapacity=").append(tradingCapacity.name());
        }
        QuotingStatus quotingStatus = quotingStatus();
        if (quotingStatus == null) {
            builder.append(", quotingStatus=").append(quotingStatusRaw());
        }
        else {
            builder.append(", quotingStatus=").append(quotingStatus.name());
        }
        QuoteEventReason quoteEventReason = quoteEventReason();
        if (quoteEventReason == null) {
            builder.append(", quoteEventReason=").append(quoteEventReasonRaw());
        }
        else {
            builder.append(", quoteEventReason=").append(quoteEventReason.name());
        }
        QuoteCancelReason quoteCancelReason = quoteCancelReason();
        if (quoteCancelReason == null) {
            builder.append(", quoteCancelReason=").append(quoteCancelReasonRaw());
        }
        else {
            builder.append(", quoteCancelReason=").append(quoteCancelReason.name());
        }
        QuotingFrequency quotingFrequency = quotingFrequency();
        if (quotingFrequency == null) {
            builder.append(", quotingFrequency=").append(quotingFrequencyRaw());
        }
        else {
            builder.append(", quotingFrequency=").append(quotingFrequency.name());
        }
        builder.append(", partyExecutingFirm=").append(partyExecutingFirm());
        builder.append(", partyExecutingTrader=").append(partyExecutingTrader());
        builder.append(", partyEnteringTrader=").append(partyEnteringTrader());
        builder.append(", quoteReqId=").append(quoteReqId());
        builder.append(", freeText1=").append(freeText1());
        builder.append(", freeText2=").append(freeText2());
        builder.append(", freeText4=").append(freeText4());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
