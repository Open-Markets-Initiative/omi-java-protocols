package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_39.messages.application;

import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_39.enums.SecurityCondition;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_39.types.Codec;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_39.types.Flyweight;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_39.types.Message;

/**
 * Represents the BfInstrumentSuspensionMessage message from the MarketDataGateway protocol.
 *
 * <p>
 * BFInstrumentSuspensionMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BfInstrumentSuspensionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Bf Instrument Suspension Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 22;

    /**
     * Where {@link #mdSeqNumOptional()} starts, from the message's start.
     */
    public static final int MD_SEQ_NUM_OPTIONAL_OFFSET = 0;

    /**
     * Where {@link #rebroadcastIndicator()} starts, from the message's start.
     */
    public static final int REBROADCAST_INDICATOR_OFFSET = 8;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 9;

    /**
     * Where {@link #eventTime()} starts, from the message's start.
     */
    public static final int EVENT_TIME_OFFSET = 13;

    /**
     * Where {@link #securityCondition()} starts, from the message's start.
     */
    public static final int SECURITY_CONDITION_OFFSET = 21;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BfInstrumentSuspensionMessage() {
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
     * mDSeqNum
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long mdSeqNumOptional() {
        return Codec.getLongLE(buffer, offset + MD_SEQ_NUM_OPTIONAL_OFFSET);
    }

    /**
     * rebroadcastIndicator
     *
     * @return the value
     */
    public short rebroadcastIndicator() {
        return (short) (buffer.getByte(offset + REBROADCAST_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * symbolIndex
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * eventTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long eventTime() {
        return Codec.getLongLE(buffer, offset + EVENT_TIME_OFFSET);
    }

    /**
     * securityCondition
     *
     * @return the value, or null when the protocol declares none for {@link #securityConditionRaw()}
     */
    public SecurityCondition securityCondition() {
        return SecurityCondition.get(securityConditionRaw());
    }

    /**
     * securityCondition
     *
     * @return the value as it was sent
     */
    public char securityConditionRaw() {
        return (char) (buffer.getByte(offset + SECURITY_CONDITION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("mdSeqNumOptional=").append(Long.toUnsignedString(mdSeqNumOptional()));
        builder.append(", rebroadcastIndicator=").append(rebroadcastIndicator());
        builder.append(", symbolIndex=").append(symbolIndex());
        builder.append(", eventTime=").append(eventTime());
        SecurityCondition securityCondition = securityCondition();
        if (securityCondition == null) {
            builder.append(", securityCondition=").append(securityConditionRaw());
        }
        else {
            builder.append(", securityCondition=").append(securityCondition.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
