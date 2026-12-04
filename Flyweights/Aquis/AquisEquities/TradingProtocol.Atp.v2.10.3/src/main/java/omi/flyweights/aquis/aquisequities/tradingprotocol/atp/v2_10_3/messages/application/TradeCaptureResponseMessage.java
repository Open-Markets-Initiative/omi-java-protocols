package omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v2_10_3.messages.application;

import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v2_10_3.types.Codec;
import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v2_10_3.types.Flyweight;
import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v2_10_3.types.Message;

/**
 * Represents the TradeCaptureResponseMessage message from the TradingProtocol protocol.
 *
 * <p>
 * Aquis sends a Trade Capture Response Message to accept or reject a Trade Capture Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeCaptureResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Capture Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 17;

    /**
     * Where {@link #status()} starts, from the message's start.
     */
    public static final int STATUS_OFFSET = 0;

    /**
     * Where {@link #tradeRef()} starts, from the message's start.
     */
    public static final int TRADE_REF_OFFSET = 1;

    /**
     * Where {@link #requestRef()} starts, from the message's start.
     */
    public static final int REQUEST_REF_OFFSET = 5;

    /**
     * Where {@link #userTag()} starts, from the message's start.
     */
    public static final int USER_TAG_OFFSET = 9;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeCaptureResponseMessage() {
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
     * Status of order and reject or cancel code
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte status() {
        return buffer.getByte(offset + STATUS_OFFSET);
    }

    /**
     * Reason code if rejected or cancelled; otherwise zero
     *
     * @return bits 0 through 4 of {@link #status()}
     */
    public int statusReasonCode() {
        return (int) (status() & 0x1FL);
    }

    /**
     * Order status
     *
     * @return bits 5 through 7 of {@link #status()}
     */
    public int statusOrderStatus() {
        return (int) ((status() >>> 5) & 0x7L);
    }

    /**
     * Trade reference number. Corresponds to the TVTIC (RTS 24 Art.12 &amp; RTS 22 Field 3 Table 2).
     *
     * @return the value
     */
    public long tradeRef() {
        return Codec.getIntLE(buffer, offset + TRADE_REF_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sequence number (msgSeqNo) of the trading Member's request message
     *
     * @return the value
     */
    public long requestRef() {
        return Codec.getIntLE(buffer, offset + REQUEST_REF_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Free form tag assigned by trading Member
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long userTag() {
        return Codec.getLongLE(buffer, offset + USER_TAG_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("status=").append(status());
        builder.append(", tradeRef=").append(tradeRef());
        builder.append(", requestRef=").append(requestRef());
        builder.append(", userTag=").append(Long.toUnsignedString(userTag()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
