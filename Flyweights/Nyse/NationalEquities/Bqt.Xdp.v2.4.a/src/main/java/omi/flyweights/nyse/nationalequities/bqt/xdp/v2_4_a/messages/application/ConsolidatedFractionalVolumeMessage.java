package omi.flyweights.nyse.nationalequities.bqt.xdp.v2_4_a.messages.application;

import omi.flyweights.nyse.nationalequities.bqt.xdp.v2_4_a.enums.Complete;
import omi.flyweights.nyse.nationalequities.bqt.xdp.v2_4_a.enums.Reason;
import omi.flyweights.nyse.nationalequities.bqt.xdp.v2_4_a.types.Codec;
import omi.flyweights.nyse.nationalequities.bqt.xdp.v2_4_a.types.Flyweight;
import omi.flyweights.nyse.nationalequities.bqt.xdp.v2_4_a.types.Message;

/**
 * Represents the ConsolidatedFractionalVolumeMessage message from the Bqt protocol.
 *
 * <p>
 * Consolidated Fractional Volume Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ConsolidatedFractionalVolumeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Consolidated Fractional Volume Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 18;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 0;

    /**
     * Where {@link #symbolSeqNumber()} starts, from the message's start.
     */
    public static final int SYMBOL_SEQ_NUMBER_OFFSET = 4;

    /**
     * Where {@link #fractionalConsolidatedVolume()} starts, from the message's start.
     */
    public static final int FRACTIONAL_CONSOLIDATED_VOLUME_OFFSET = 8;

    /**
     * Where {@link #reason()} starts, from the message's start.
     */
    public static final int REASON_OFFSET = 16;

    /**
     * Where {@link #complete()} starts, from the message's start.
     */
    public static final int COMPLETE_OFFSET = 17;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ConsolidatedFractionalVolumeMessage() {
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
     * The unique ID of the symbol in the Symbol Index msg
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The unique ID of this message in the sequence of messages published for this specific symbol.
     *
     * @return the value
     */
    public long symbolSeqNumber() {
        return Codec.getIntLE(buffer, offset + SYMBOL_SEQ_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The cumulative volume for the stock throughout the day, inclusive of any fractional quantity. Implied scale is 6.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long fractionalConsolidatedVolume() {
        return Codec.getLongLE(buffer, offset + FRACTIONAL_CONSOLIDATED_VOLUME_OFFSET);
    }

    /**
     * Reason for this update
     *
     * @return the value, or null when the protocol declares none for {@link #reasonRaw()}
     */
    public Reason reason() {
        return Reason.get(reasonRaw());
    }

    /**
     * Reason for this update
     *
     * @return the value as it was sent
     */
    public short reasonRaw() {
        return (short) (buffer.getByte(offset + REASON_OFFSET) & 0xFF);
    }

    /**
     * Data completeness indicator.
     *
     * @return the value, or null when the protocol declares none for {@link #completeRaw()}
     */
    public Complete complete() {
        return Complete.get(completeRaw());
    }

    /**
     * Data completeness indicator.
     *
     * @return the value as it was sent
     */
    public short completeRaw() {
        return (short) (buffer.getByte(offset + COMPLETE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolIndex=").append(symbolIndex());
        builder.append(", symbolSeqNumber=").append(symbolSeqNumber());
        builder.append(", fractionalConsolidatedVolume=").append(Long.toUnsignedString(fractionalConsolidatedVolume()));
        Reason reason = reason();
        if (reason == null) {
            builder.append(", reason=").append(reasonRaw());
        }
        else {
            builder.append(", reason=").append(reason.name());
        }
        Complete complete = complete();
        if (complete == null) {
            builder.append(", complete=").append(completeRaw());
        }
        else {
            builder.append(", complete=").append(complete.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
