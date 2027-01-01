package omi.flyweights.eurex.t7.eti.fbe.v5_0.messages.application;

import omi.flyweights.eurex.t7.eti.fbe.v5_0.enums.ExerciseStyle;
import omi.flyweights.eurex.t7.eti.fbe.v5_0.enums.LastFragment;
import omi.flyweights.eurex.t7.eti.fbe.v5_0.enums.ProductComplex;
import omi.flyweights.eurex.t7.eti.fbe.v5_0.enums.PutOrCall;
import omi.flyweights.eurex.t7.eti.fbe.v5_0.enums.SettlMethod;
import omi.flyweights.eurex.t7.eti.fbe.v5_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v5_0.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v5_0.types.Message;
import omi.flyweights.eurex.t7.eti.fbe.v5_0.types.TextView;

/**
 * Represents the AddFlexibleInstrumentResponse message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AddFlexibleInstrumentResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Add Flexible Instrument Response";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 106;

    /**
     * Where {@link #requestTime()} starts, from the message's start.
     */
    public static final int REQUEST_TIME_OFFSET = 2;

    /**
     * Where {@link #requestOut()} starts, from the message's start.
     */
    public static final int REQUEST_OUT_OFFSET = 10;

    /**
     * Where {@link #trdRegTsTimeIn()} starts, from the message's start.
     */
    public static final int TRD_REG_TS_TIME_IN_OFFSET = 18;

    /**
     * Where {@link #trdRegTsTimeOut()} starts, from the message's start.
     */
    public static final int TRD_REG_TS_TIME_OUT_OFFSET = 26;

    /**
     * Where {@link #responseIn()} starts, from the message's start.
     */
    public static final int RESPONSE_IN_OFFSET = 34;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 42;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 50;

    /**
     * Where {@link #lastFragment()} starts, from the message's start.
     */
    public static final int LAST_FRAGMENT_OFFSET = 54;

    /**
     * Where {@link #securityResponseId()} starts, from the message's start.
     */
    public static final int SECURITY_RESPONSE_ID_OFFSET = 58;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 66;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 74;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 8;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 82;

    /**
     * Where {@link #maturityDate()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OFFSET = 86;

    /**
     * Where {@link #productComplex()} starts, from the message's start.
     */
    public static final int PRODUCT_COMPLEX_OFFSET = 90;

    /**
     * Where {@link #settlMethod()} starts, from the message's start.
     */
    public static final int SETTL_METHOD_OFFSET = 91;

    /**
     * Where {@link #optAttribute()} starts, from the message's start.
     */
    public static final int OPT_ATTRIBUTE_OFFSET = 92;

    /**
     * Where {@link #putOrCall()} starts, from the message's start.
     */
    public static final int PUT_OR_CALL_OFFSET = 93;

    /**
     * Where {@link #exerciseStyle()} starts, from the message's start.
     */
    public static final int EXERCISE_STYLE_OFFSET = 94;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 95;

    private final TextView symbolView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AddFlexibleInstrumentResponse() {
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
     * Request Out
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestOut() {
        return Codec.getLongLE(buffer, offset + REQUEST_OUT_OFFSET);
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
     * Security Response Id
     *
     * @return nanoseconds since the Unix epoch
     */
    public long securityResponseId() {
        return Codec.getLongLE(buffer, offset + SECURITY_RESPONSE_ID_OFFSET);
    }

    /**
     * Security Id
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Strike Price
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public long strikePrice() {
        return Codec.getLongLE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * Market Segment Id
     *
     * @return the value
     */
    public int marketSegmentId() {
        return Codec.getIntLE(buffer, offset + MARKET_SEGMENT_ID_OFFSET);
    }

    /**
     * Maturity Date
     *
     * @return the value
     */
    public long maturityDate() {
        return Codec.getIntLE(buffer, offset + MATURITY_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Product Complex
     *
     * @return the value, or null when the protocol declares none for {@link #productComplexRaw()}
     */
    public ProductComplex productComplex() {
        return ProductComplex.get(productComplexRaw());
    }

    /**
     * Product Complex
     *
     * @return the value as it was sent
     */
    public short productComplexRaw() {
        return (short) (buffer.getByte(offset + PRODUCT_COMPLEX_OFFSET) & 0xFF);
    }

    /**
     * Settl Method
     *
     * @return the value, or null when the protocol declares none for {@link #settlMethodRaw()}
     */
    public SettlMethod settlMethod() {
        return SettlMethod.get(settlMethodRaw());
    }

    /**
     * Settl Method
     *
     * @return the value as it was sent
     */
    public char settlMethodRaw() {
        return (char) (buffer.getByte(offset + SETTL_METHOD_OFFSET) & 0xFF);
    }

    /**
     * Opt Attribute
     *
     * @return the value
     */
    public short optAttribute() {
        return (short) (buffer.getByte(offset + OPT_ATTRIBUTE_OFFSET) & 0xFF);
    }

    /**
     * Put Or Call
     *
     * @return the value, or null when the protocol declares none for {@link #putOrCallRaw()}
     */
    public PutOrCall putOrCall() {
        return PutOrCall.get(putOrCallRaw());
    }

    /**
     * Put Or Call
     *
     * @return the value as it was sent
     */
    public short putOrCallRaw() {
        return (short) (buffer.getByte(offset + PUT_OR_CALL_OFFSET) & 0xFF);
    }

    /**
     * Exercise Style
     *
     * @return the value, or null when the protocol declares none for {@link #exerciseStyleRaw()}
     */
    public ExerciseStyle exerciseStyle() {
        return ExerciseStyle.get(exerciseStyleRaw());
    }

    /**
     * Exercise Style
     *
     * @return the value as it was sent
     */
    public short exerciseStyleRaw() {
        return (short) (buffer.getByte(offset + EXERCISE_STYLE_OFFSET) & 0xFF);
    }

    /**
     * Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Symbol
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return (Codec.getIntBE(buffer, offset + SYMBOL_OFFSET) & 0xFFFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("requestTime=").append(requestTime());
        builder.append(", requestOut=").append(requestOut());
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
        builder.append(", securityResponseId=").append(securityResponseId());
        builder.append(", securityId=").append(securityId());
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", maturityDate=").append(maturityDate());
        ProductComplex productComplex = productComplex();
        if (productComplex == null) {
            builder.append(", productComplex=").append(productComplexRaw());
        }
        else {
            builder.append(", productComplex=").append(productComplex.name());
        }
        SettlMethod settlMethod = settlMethod();
        if (settlMethod == null) {
            builder.append(", settlMethod=").append(settlMethodRaw());
        }
        else {
            builder.append(", settlMethod=").append(settlMethod.name());
        }
        builder.append(", optAttribute=").append(optAttribute());
        PutOrCall putOrCall = putOrCall();
        if (putOrCall == null) {
            builder.append(", putOrCall=").append(putOrCallRaw());
        }
        else {
            builder.append(", putOrCall=").append(putOrCall.name());
        }
        ExerciseStyle exerciseStyle = exerciseStyle();
        if (exerciseStyle == null) {
            builder.append(", exerciseStyle=").append(exerciseStyleRaw());
        }
        else {
            builder.append(", exerciseStyle=").append(exerciseStyle.name());
        }
        builder.append(", symbol=").append(symbol());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
