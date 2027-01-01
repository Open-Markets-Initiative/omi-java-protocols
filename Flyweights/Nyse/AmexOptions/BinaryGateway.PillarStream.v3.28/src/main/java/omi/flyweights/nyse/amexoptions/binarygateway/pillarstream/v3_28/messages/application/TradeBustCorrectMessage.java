package omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.application;

import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.enums.BustCorrectIndicator;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.enums.ReasonCode;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.types.Codec;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.types.Flyweight;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.types.Message;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.types.TextView;

/**
 * Represents the TradeBustCorrectMessage message from the BinaryGateway protocol.
 *
 * <p>
 * Trade Bust/Correct Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeBustCorrectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Bust Correct Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 81;

    /**
     * Where {@link #transactTimeTimestamp()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 8;

    /**
     * Where {@link #mpid()} starts, from the message's start.
     */
    public static final int MPID_OFFSET = 12;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 16;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 24;

    /**
     * Where {@link #sess()} starts, from the message's start.
     */
    public static final int SESS_OFFSET = 32;

    /**
     * Where {@link #value()} starts, from the message's start.
     */
    public static final int VALUE_OFFSET = 36;

    /**
     * Where {@link #seq()} starts, from the message's start.
     */
    public static final int SEQ_OFFSET = 40;

    /**
     * Where {@link #dealId()} starts, from the message's start.
     */
    public static final int DEAL_ID_OFFSET = 48;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 56;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 8;

    /**
     * Where {@link #lastQty()} starts, from the message's start.
     */
    public static final int LAST_QTY_OFFSET = 64;

    /**
     * Where {@link #reasonCode()} starts, from the message's start.
     */
    public static final int REASON_CODE_OFFSET = 68;

    /**
     * Where {@link #userData()} starts, from the message's start.
     */
    public static final int USER_DATA_OFFSET = 70;

    /**
     * Where {@link #bustCorrectIndicator()} starts, from the message's start.
     */
    public static final int BUST_CORRECT_INDICATOR_OFFSET = 80;

    private final TextView mpidView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView userDataView = new TextView(10, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeBustCorrectMessage() {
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
     * Exchange application time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTimeTimestamp() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_TIMESTAMP_OFFSET);
    }

    /**
     * Identifier of the security; both sides of a cross must match
     *
     * @return the value
     */
    public long symbolId() {
        return Codec.getIntLE(buffer, offset + SYMBOL_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Firm identifier; must match original order on cancel/replace
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpid() {
        return mpidView.wrap(buffer, offset + MPID_OFFSET);
    }

    /**
     * Firm identifier; must match original order on cancel/replace
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mpidRaw() {
        return (Codec.getIntBE(buffer, offset + MPID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Exchange-assigned identifier of the most recent order
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Client order identifier unique per Username and MPID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * 32 bit session id (env_id[31:24], sess_num[23:0])
     *
     * @return the value
     */
    public long sess() {
        return Codec.getIntLE(buffer, offset + SESS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Stream identifier value (stream_type[31:24], user_id[23:8], sub_id[7:0])
     *
     * @return the value
     */
    public long value() {
        return Codec.getIntLE(buffer, offset + VALUE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sequence number, starting from 1
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long seq() {
        return Codec.getLongLE(buffer, offset + SEQ_OFFSET);
    }

    /**
     * Exchange-assigned transaction identifier for both sides of a trade
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long dealId() {
        return Codec.getLongLE(buffer, offset + DEAL_ID_OFFSET);
    }

    /**
     * Price of the current fill or partial fill
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     */
    public long lastPx() {
        return Codec.getLongLE(buffer, offset + LAST_PX_OFFSET);
    }

    /**
     * Quantity executed in this execution event
     *
     * @return the value
     */
    public long lastQty() {
        return Codec.getIntLE(buffer, offset + LAST_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Matching engine reason code qualifying the event
     *
     * @return the value, or null when the protocol declares none for {@link #reasonCodeRaw()}
     */
    public ReasonCode reasonCode() {
        return ReasonCode.get(reasonCodeRaw());
    }

    /**
     * Matching engine reason code qualifying the event
     *
     * @return the value as it was sent
     */
    public int reasonCodeRaw() {
        return Codec.getShortLE(buffer, offset + REASON_CODE_OFFSET) & 0xFFFF;
    }

    /**
     * Customer-defined free text with restricted ASCII characters
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView userData() {
        return userDataView.wrap(buffer, offset + USER_DATA_OFFSET);
    }

    /**
     * BustCorrectIndicator enum
     *
     * @return the value, or null when the protocol declares none for {@link #bustCorrectIndicatorRaw()}
     */
    public BustCorrectIndicator bustCorrectIndicator() {
        return BustCorrectIndicator.get(bustCorrectIndicatorRaw());
    }

    /**
     * BustCorrectIndicator enum
     *
     * @return the value as it was sent
     */
    public short bustCorrectIndicatorRaw() {
        return (short) (buffer.getByte(offset + BUST_CORRECT_INDICATOR_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTimeTimestamp=").append(transactTimeTimestamp());
        builder.append(", symbolId=").append(symbolId());
        builder.append(", mpid=").append(mpid());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
        builder.append(", sess=").append(sess());
        builder.append(", value=").append(value());
        builder.append(", seq=").append(Long.toUnsignedString(seq()));
        builder.append(", dealId=").append(Long.toUnsignedString(dealId()));
        builder.append(", lastPx=").append(lastPx());
        builder.append(", lastQty=").append(lastQty());
        ReasonCode reasonCode = reasonCode();
        if (reasonCode == null) {
            builder.append(", reasonCode=").append(reasonCodeRaw());
        }
        else {
            builder.append(", reasonCode=").append(reasonCode.name());
        }
        builder.append(", userData=").append(userData());
        BustCorrectIndicator bustCorrectIndicator = bustCorrectIndicator();
        if (bustCorrectIndicator == null) {
            builder.append(", bustCorrectIndicator=").append(bustCorrectIndicatorRaw());
        }
        else {
            builder.append(", bustCorrectIndicator=").append(bustCorrectIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
