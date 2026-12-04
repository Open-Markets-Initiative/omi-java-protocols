package omi.flyweights.eurex.t7.eti.fbe.v13_1.messages.application;

import omi.flyweights.eurex.t7.eti.fbe.v13_1.enums.LastFragment;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.types.Message;

/**
 * Represents the InquireMarginBasedRiskLimitResponse message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InquireMarginBasedRiskLimitResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Inquire Margin Based Risk Limit Response";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 66;

    /**
     * Where {@link #requestTime()} starts, from the message's start.
     */
    public static final int REQUEST_TIME_OFFSET = 2;

    /**
     * Where {@link #trdRegTsTimeIn()} starts, from the message's start.
     */
    public static final int TRD_REG_TS_TIME_IN_OFFSET = 10;

    /**
     * Where {@link #trdRegTsTimeOut()} starts, from the message's start.
     */
    public static final int TRD_REG_TS_TIME_OUT_OFFSET = 18;

    /**
     * Where {@link #responseIn()} starts, from the message's start.
     */
    public static final int RESPONSE_IN_OFFSET = 26;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 34;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 42;

    /**
     * Where {@link #lastFragment()} starts, from the message's start.
     */
    public static final int LAST_FRAGMENT_OFFSET = 46;

    /**
     * Where {@link #marginBasedRiskLimitLong()} starts, from the message's start.
     */
    public static final int MARGIN_BASED_RISK_LIMIT_LONG_OFFSET = 50;

    /**
     * The decimal places of {@link #marginBasedRiskLimitLong()}: its raw integer is the value times ten to this power.
     */
    public static final int MARGIN_BASED_RISK_LIMIT_LONG_DECIMALS = 8;

    /**
     * Where {@link #marginBasedRiskLimitShort()} starts, from the message's start.
     */
    public static final int MARGIN_BASED_RISK_LIMIT_SHORT_OFFSET = 58;

    /**
     * The decimal places of {@link #marginBasedRiskLimitShort()}: its raw integer is the value times ten to this power.
     */
    public static final int MARGIN_BASED_RISK_LIMIT_SHORT_DECIMALS = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InquireMarginBasedRiskLimitResponse() {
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
     * Request Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestTime() {
        return Codec.getLongLE(buffer, offset + REQUEST_TIME_OFFSET);
    }

    /**
     * Trd Reg Ts Time In
     *
     * @return nanoseconds since the Unix epoch
     */
    public long trdRegTsTimeIn() {
        return Codec.getLongLE(buffer, offset + TRD_REG_TS_TIME_IN_OFFSET);
    }

    /**
     * Trd Reg Ts Time Out
     *
     * @return nanoseconds since the Unix epoch
     */
    public long trdRegTsTimeOut() {
        return Codec.getLongLE(buffer, offset + TRD_REG_TS_TIME_OUT_OFFSET);
    }

    /**
     * Response In
     *
     * @return nanoseconds since the Unix epoch
     */
    public long responseIn() {
        return Codec.getLongLE(buffer, offset + RESPONSE_IN_OFFSET);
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
     * Msg Seq Num
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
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
     * Margin Based Risk Limit Long
     *
     * @return the raw integer, the value times ten to the power of MARGIN_BASED_RISK_LIMIT_LONG_DECIMALS
     */
    public long marginBasedRiskLimitLong() {
        return Codec.getLongLE(buffer, offset + MARGIN_BASED_RISK_LIMIT_LONG_OFFSET);
    }

    /**
     * Margin Based Risk Limit Short
     *
     * @return the raw integer, the value times ten to the power of MARGIN_BASED_RISK_LIMIT_SHORT_DECIMALS
     */
    public long marginBasedRiskLimitShort() {
        return Codec.getLongLE(buffer, offset + MARGIN_BASED_RISK_LIMIT_SHORT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("requestTime=").append(requestTime());
        builder.append(", trdRegTsTimeIn=").append(trdRegTsTimeIn());
        builder.append(", trdRegTsTimeOut=").append(trdRegTsTimeOut());
        builder.append(", responseIn=").append(responseIn());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        LastFragment lastFragment = lastFragment();
        if (lastFragment == null) {
            builder.append(", lastFragment=").append(lastFragmentRaw());
        }
        else {
            builder.append(", lastFragment=").append(lastFragment.name());
        }
        builder.append(", marginBasedRiskLimitLong=").append(marginBasedRiskLimitLong());
        builder.append(", marginBasedRiskLimitShort=").append(marginBasedRiskLimitShort());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
