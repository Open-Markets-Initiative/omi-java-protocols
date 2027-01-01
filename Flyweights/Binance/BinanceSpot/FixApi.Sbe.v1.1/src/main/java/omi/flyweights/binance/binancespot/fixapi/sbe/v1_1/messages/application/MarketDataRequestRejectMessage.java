package omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.messages.application;

import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.enums.MdReqRejReason;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.Codec;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.DecodeException;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.Flyweight;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.Message;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.TextView;

/**
 * Represents the MarketDataRequestRejectMessage message from the FixApi protocol.
 *
 * <p>
 * MarketDataRequestRejectMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketDataRequestRejectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Data Request Reject Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 8;

    /**
     * Where {@link #mdReqRejReason()} starts, from the message's start.
     */
    public static final int MD_REQ_REJ_REASON_OFFSET = 0;

    /**
     * Where {@link #errorCodeOptional()} starts, from the message's start.
     */
    public static final int ERROR_CODE_OPTIONAL_OFFSET = 1;

    /**
     * Where {@link #mdReqIdMdReqIdLength()} starts, from the message's start.
     */
    public static final int MD_REQ_ID_MD_REQ_ID_LENGTH_OFFSET = 5;

    /**
     * Where {@link #mdReqIdData()} starts, from the message's start.
     */
    public static final int MD_REQ_ID_DATA_OFFSET = 6;

    private final TextView mdReqIdDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView textDataView = new TextView(0, (byte) ' ', false, false);

    private int mdReqIdDataStart;

    private int mdReqIdDataEnd;

    private int textDataStart;

    private int textDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketDataRequestRejectMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire and the entries of each of its groups, each group found
     * where the one before it ends. Wrapping the message finds them, so its getters read each where it lies.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when a group counts its entries below zero or states them narrower than this library reads,
     *     or a field states a width below zero
     */
    @Override
    public int byteLength() {
        long at;
        long count;
        long stride;

        at = MD_REQ_ID_DATA_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = mdReqIdMdReqIdLength();
        if (count < 0) {
            throw new DecodeException("Market Data Request Reject Message states a Md Req Id Data of " + count + " bytes");
        }
        mdReqIdDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        mdReqIdDataEnd = (int) at;

        at = mdReqIdDataEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = textTextLength();
        if (count < 0) {
            throw new DecodeException("Market Data Request Reject Message states a Text Data of " + count + " bytes");
        }
        textDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        textDataEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * MDReqRejReason
     *
     * @return the value, or null when the protocol declares none for {@link #mdReqRejReasonRaw()}
     */
    public MdReqRejReason mdReqRejReason() {
        return MdReqRejReason.get(mdReqRejReasonRaw());
    }

    /**
     * MDReqRejReason
     *
     * @return the value as it was sent
     */
    public char mdReqRejReasonRaw() {
        return (char) (buffer.getByte(offset + MD_REQ_REJ_REASON_OFFSET) & 0xFF);
    }

    /**
     * ErrorCode
     *
     * @return the value
     */
    public int errorCodeOptional() {
        return Codec.getIntLE(buffer, offset + ERROR_CODE_OPTIONAL_OFFSET);
    }

    /**
     * Md Req Id Length
     *
     * @return the value
     */
    public short mdReqIdMdReqIdLength() {
        return (short) (buffer.getByte(offset + MD_REQ_ID_MD_REQ_ID_LENGTH_OFFSET) & 0xFF);
    }

    /**
     * Md Req Id Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView mdReqIdData() {
        return mdReqIdDataView.wrap(buffer, offset + MD_REQ_ID_DATA_OFFSET, mdReqIdDataEnd - mdReqIdDataStart);
    }

    /**
     * Text Length
     *
     * @return the value
     */
    public int textTextLength() {
        return Codec.getShortLE(buffer, offset + offsetOfTextTextLength()) & 0xFFFF;
    }

    private int offsetOfTextTextLength() {
        return mdReqIdDataEnd;
    }

    /**
     * Text Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView textData() {
        return textDataView.wrap(buffer, offset + offsetOfTextData(), textDataEnd - textDataStart);
    }

    private int offsetOfTextData() {
        return mdReqIdDataEnd + 2;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        MdReqRejReason mdReqRejReason = mdReqRejReason();
        if (mdReqRejReason == null) {
            builder.append("mdReqRejReason=").append(mdReqRejReasonRaw());
        }
        else {
            builder.append("mdReqRejReason=").append(mdReqRejReason.name());
        }
        builder.append(", errorCodeOptional=").append(errorCodeOptional());
        builder.append(", mdReqIdMdReqIdLength=").append(mdReqIdMdReqIdLength());
        builder.append(", mdReqIdData=").append(mdReqIdData());
        builder.append(", textTextLength=").append(textTextLength());
        builder.append(", textData=").append(textData());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
