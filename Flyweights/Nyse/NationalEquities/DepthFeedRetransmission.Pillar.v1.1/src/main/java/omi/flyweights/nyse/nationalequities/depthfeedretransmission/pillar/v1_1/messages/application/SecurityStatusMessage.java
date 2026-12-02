package omi.flyweights.nyse.nationalequities.depthfeedretransmission.pillar.v1_1.messages.application;

import omi.flyweights.nyse.nationalequities.depthfeedretransmission.pillar.v1_1.enums.HaltCondition;
import omi.flyweights.nyse.nationalequities.depthfeedretransmission.pillar.v1_1.enums.MarketId;
import omi.flyweights.nyse.nationalequities.depthfeedretransmission.pillar.v1_1.enums.MarketState;
import omi.flyweights.nyse.nationalequities.depthfeedretransmission.pillar.v1_1.enums.SecurityStatus;
import omi.flyweights.nyse.nationalequities.depthfeedretransmission.pillar.v1_1.enums.SsrState;
import omi.flyweights.nyse.nationalequities.depthfeedretransmission.pillar.v1_1.enums.SsrTriggeringExchangeId;
import omi.flyweights.nyse.nationalequities.depthfeedretransmission.pillar.v1_1.types.Codec;
import omi.flyweights.nyse.nationalequities.depthfeedretransmission.pillar.v1_1.types.Flyweight;
import omi.flyweights.nyse.nationalequities.depthfeedretransmission.pillar.v1_1.types.Message;

/**
 * Represents the SecurityStatusMessage message from the DepthFeedRetransmission protocol.
 *
 * <p>
 * This message informs clients of changes in the status of a specific security, such as Trading Halts, Short Sale Restriction state changes, etc.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 42;

    /**
     * Where {@link #sourceTime()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_OFFSET = 0;

    /**
     * Where {@link #sourceTimeNs()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_NS_OFFSET = 4;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 8;

    /**
     * Where {@link #symbolSeqNum()} starts, from the message's start.
     */
    public static final int SYMBOL_SEQ_NUM_OFFSET = 12;

    /**
     * Where {@link #securityStatus()} starts, from the message's start.
     */
    public static final int SECURITY_STATUS_OFFSET = 16;

    /**
     * Where {@link #haltCondition()} starts, from the message's start.
     */
    public static final int HALT_CONDITION_OFFSET = 17;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 18;

    /**
     * Where {@link #price1()} starts, from the message's start.
     */
    public static final int PRICE_1_OFFSET = 22;

    /**
     * Where {@link #price2()} starts, from the message's start.
     */
    public static final int PRICE_2_OFFSET = 26;

    /**
     * Where {@link #ssrTriggeringExchangeId()} starts, from the message's start.
     */
    public static final int SSR_TRIGGERING_EXCHANGE_ID_OFFSET = 30;

    /**
     * Where {@link #ssrTriggeringVolume()} starts, from the message's start.
     */
    public static final int SSR_TRIGGERING_VOLUME_OFFSET = 31;

    /**
     * Where {@link #time()} starts, from the message's start.
     */
    public static final int TIME_OFFSET = 35;

    /**
     * Where {@link #ssrState()} starts, from the message's start.
     */
    public static final int SSR_STATE_OFFSET = 39;

    /**
     * Where {@link #marketState()} starts, from the message's start.
     */
    public static final int MARKET_STATE_OFFSET = 40;

    /**
     * Where {@link #sessionState()} starts, from the message's start.
     */
    public static final int SESSION_STATE_OFFSET = 41;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityStatusMessage() {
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
     * The time when this msg was generated in the order book, in secs since 1/1/1970 00:00:00 UTC
     *
     * @return the value
     */
    public long sourceTime() {
        return Codec.getIntLE(buffer, offset + SOURCE_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The nanosecond offset from the Source Time
     *
     * @return the value
     */
    public long sourceTimeNs() {
        return Codec.getIntLE(buffer, offset + SOURCE_TIME_NS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The ID of the symbol in the Symbol Index msg
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The sequence number of this message in the set of all messages for this symbol
     *
     * @return the value
     */
    public long symbolSeqNum() {
        return Codec.getIntLE(buffer, offset + SYMBOL_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The new status that this security is transitioning to.
     *
     * @return the value, or null when the protocol declares none for {@link #securityStatusRaw()}
     */
    public SecurityStatus securityStatus() {
        return SecurityStatus.get(securityStatusRaw());
    }

    /**
     * The new status that this security is transitioning to.
     *
     * @return the value as it was sent
     */
    public char securityStatusRaw() {
        return (char) (buffer.getByte(offset + SECURITY_STATUS_OFFSET) & 0xFF);
    }

    /**
     * The halt or other condition associated with the security status change.
     *
     * @return the value, or null when the protocol declares none for {@link #haltConditionRaw()}
     */
    public HaltCondition haltCondition() {
        return HaltCondition.get(haltConditionRaw());
    }

    /**
     * The halt or other condition associated with the security status change.
     *
     * @return the value as it was sent
     */
    public char haltConditionRaw() {
        return (char) (buffer.getByte(offset + HALT_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * The ID of the Originating Market.
     *
     * @return the value, or null when the protocol declares none for {@link #marketIdRaw()}
     */
    public MarketId marketId() {
        return MarketId.get(marketIdRaw());
    }

    /**
     * The ID of the Originating Market.
     *
     * @return the value as it was sent
     */
    public int marketIdRaw() {
        return Codec.getShortLE(buffer, offset + MARKET_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Default value is 0. If securityStatus = A and this security is listed on this exchange, then this field is the SSR Triggering Trade Price. If securityStatus = G or I, then this field is the Indication Low Price.
     *
     * @return the value
     */
    public long price1() {
        return Codec.getIntLE(buffer, offset + PRICE_1_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Default value is 0. If securityStatus = G or I, then this field is the Indication High Price.
     *
     * @return the value
     */
    public long price2() {
        return Codec.getIntLE(buffer, offset + PRICE_2_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field is only populated when securityStatus = A and this security is listed on this exchange. Otherwise it is defaulted to 0x20.
     *
     * @return the value, or null when the protocol declares none for {@link #ssrTriggeringExchangeIdRaw()}
     */
    public SsrTriggeringExchangeId ssrTriggeringExchangeId() {
        return SsrTriggeringExchangeId.get(ssrTriggeringExchangeIdRaw());
    }

    /**
     * This field is only populated when securityStatus = A and this security is listed on this exchange. Otherwise it is defaulted to 0x20.
     *
     * @return the value as it was sent
     */
    public char ssrTriggeringExchangeIdRaw() {
        return (char) (buffer.getByte(offset + SSR_TRIGGERING_EXCHANGE_ID_OFFSET) & 0xFF);
    }

    /**
     * Default value is 0. This field is only populated when securityStatus = A and this security is listed on this exchange.
     *
     * @return the value
     */
    public long ssrTriggeringVolume() {
        return Codec.getIntLE(buffer, offset + SSR_TRIGGERING_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Default value is 0. Format: HHMMSSmmm (mmm = milliseconds). If securityStatus = A and this security is listed on this exchange, then this field is the SSR Trigger Time.
     *
     * @return the value
     */
    public long time() {
        return Codec.getIntLE(buffer, offset + TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The current SSR state, which this msg updates if the Security Status field contains an SSR Code.
     *
     * @return the value, or null when the protocol declares none for {@link #ssrStateRaw()}
     */
    public SsrState ssrState() {
        return SsrState.get(ssrStateRaw());
    }

    /**
     * The current SSR state, which this msg updates if the Security Status field contains an SSR Code.
     *
     * @return the value as it was sent
     */
    public char ssrStateRaw() {
        return (char) (buffer.getByte(offset + SSR_STATE_OFFSET) & 0xFF);
    }

    /**
     * The current Market State, which this msg updates if the Security Status field contains a Market State Code.
     *
     * @return the value, or null when the protocol declares none for {@link #marketStateRaw()}
     */
    public MarketState marketState() {
        return MarketState.get(marketStateRaw());
    }

    /**
     * The current Market State, which this msg updates if the Security Status field contains a Market State Code.
     *
     * @return the value as it was sent
     */
    public char marketStateRaw() {
        return (char) (buffer.getByte(offset + MARKET_STATE_OFFSET) & 0xFF);
    }

    /**
     * Unused. Defaulted to 0x00.
     *
     * @return the character
     */
    public char sessionState() {
        return (char) (buffer.getByte(offset + SESSION_STATE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sourceTime=").append(sourceTime());
        builder.append(", sourceTimeNs=").append(sourceTimeNs());
        builder.append(", symbolIndex=").append(symbolIndex());
        builder.append(", symbolSeqNum=").append(symbolSeqNum());
        SecurityStatus securityStatus = securityStatus();
        if (securityStatus == null) {
            builder.append(", securityStatus=").append(securityStatusRaw());
        }
        else {
            builder.append(", securityStatus=").append(securityStatus.name());
        }
        HaltCondition haltCondition = haltCondition();
        if (haltCondition == null) {
            builder.append(", haltCondition=").append(haltConditionRaw());
        }
        else {
            builder.append(", haltCondition=").append(haltCondition.name());
        }
        MarketId marketId = marketId();
        if (marketId == null) {
            builder.append(", marketId=").append(marketIdRaw());
        }
        else {
            builder.append(", marketId=").append(marketId.name());
        }
        builder.append(", price1=").append(price1());
        builder.append(", price2=").append(price2());
        SsrTriggeringExchangeId ssrTriggeringExchangeId = ssrTriggeringExchangeId();
        if (ssrTriggeringExchangeId == null) {
            builder.append(", ssrTriggeringExchangeId=").append(ssrTriggeringExchangeIdRaw());
        }
        else {
            builder.append(", ssrTriggeringExchangeId=").append(ssrTriggeringExchangeId.name());
        }
        builder.append(", ssrTriggeringVolume=").append(ssrTriggeringVolume());
        builder.append(", time=").append(time());
        SsrState ssrState = ssrState();
        if (ssrState == null) {
            builder.append(", ssrState=").append(ssrStateRaw());
        }
        else {
            builder.append(", ssrState=").append(ssrState.name());
        }
        MarketState marketState = marketState();
        if (marketState == null) {
            builder.append(", marketState=").append(marketStateRaw());
        }
        else {
            builder.append(", marketState=").append(marketState.name());
        }
        builder.append(", sessionState=").append(sessionState());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
