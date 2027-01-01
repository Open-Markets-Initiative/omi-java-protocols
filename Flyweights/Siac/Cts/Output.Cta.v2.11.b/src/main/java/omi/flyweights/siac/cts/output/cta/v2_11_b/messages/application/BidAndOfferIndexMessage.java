package omi.flyweights.siac.cts.output.cta.v2_11_b.messages.application;

import omi.flyweights.siac.cts.output.cta.v2_11_b.enums.ParticipantId;
import omi.flyweights.siac.cts.output.cta.v2_11_b.types.Codec;
import omi.flyweights.siac.cts.output.cta.v2_11_b.types.Flyweight;
import omi.flyweights.siac.cts.output.cta.v2_11_b.types.Message;
import omi.flyweights.siac.cts.output.cta.v2_11_b.types.TextView;

/**
 * Represents the BidAndOfferIndexMessage message from the Output protocol.
 *
 * <p>
 * The Bid and Offer Index message contains the index Bid and Offer index values
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BidAndOfferIndexMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Bid And Offer Index Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 49;

    /**
     * Where {@link #participantId()} starts, from the message's start.
     */
    public static final int PARTICIPANT_ID_OFFSET = 0;

    /**
     * Where {@link #seconds()} starts, from the message's start.
     */
    public static final int SECONDS_OFFSET = 1;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 5;

    /**
     * Where {@link #messageId()} starts, from the message's start.
     */
    public static final int MESSAGE_ID_OFFSET = 9;

    /**
     * Where {@link #transactionId()} starts, from the message's start.
     */
    public static final int TRANSACTION_ID_OFFSET = 10;

    /**
     * Where {@link #participantReferenceNumber()} starts, from the message's start.
     */
    public static final int PARTICIPANT_REFERENCE_NUMBER_OFFSET = 14;

    /**
     * Where {@link #indexSymbol()} starts, from the message's start.
     */
    public static final int INDEX_SYMBOL_OFFSET = 22;

    /**
     * Where {@link #bidIndexValue()} starts, from the message's start.
     */
    public static final int BID_INDEX_VALUE_OFFSET = 33;

    /**
     * The decimal places of {@link #bidIndexValue()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_INDEX_VALUE_DECIMALS = 6;

    /**
     * Where {@link #offerIndexValue()} starts, from the message's start.
     */
    public static final int OFFER_INDEX_VALUE_OFFSET = 41;

    /**
     * The decimal places of {@link #offerIndexValue()}: its raw integer is the value times ten to this power.
     */
    public static final int OFFER_INDEX_VALUE_DECIMALS = 6;

    private final TextView indexSymbolView = new TextView(11, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BidAndOfferIndexMessage() {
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
     * Identifies the Participant or Processor that initiated the message
     *
     * @return the value, or null when the protocol declares none for {@link #participantIdRaw()}
     */
    public ParticipantId participantId() {
        return ParticipantId.get(participantIdRaw());
    }

    /**
     * Identifies the Participant or Processor that initiated the message
     *
     * @return the value as it was sent
     */
    public char participantIdRaw() {
        return (char) (buffer.getByte(offset + PARTICIPANT_ID_OFFSET) & 0xFF);
    }

    /**
     * Contains The Number Seconds From Epoch 111970000000 Utc
     *
     * @return the value
     */
    public long seconds() {
        return Codec.getIntBE(buffer, offset + SECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Nanosecond Portion Of The Time Currently Rounded To The Nearest Microsecond
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Message ID identifies the individual message within the block beginning with number one
     *
     * @return the value
     */
    public short messageId() {
        return (short) (buffer.getByte(offset + MESSAGE_ID_OFFSET) & 0xFF);
    }

    /**
     * Identifies the transaction
     *
     * @return the value
     */
    public long transactionId() {
        return Codec.getIntBE(buffer, offset + TRANSACTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Contains the Participant Reference Number
     *
     * @return the value
     */
    public long participantReferenceNumber() {
        return Codec.getLongBE(buffer, offset + PARTICIPANT_REFERENCE_NUMBER_OFFSET);
    }

    /**
     * Contains the Index symbol. Left justified, space-filled
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexSymbol() {
        return indexSymbolView.wrap(buffer, offset + INDEX_SYMBOL_OFFSET);
    }

    /**
     * Represents the value of the index's calculation formula using the current Bid values of the component securities. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of BID_INDEX_VALUE_DECIMALS
     */
    public long bidIndexValue() {
        return Codec.getLongBE(buffer, offset + BID_INDEX_VALUE_OFFSET);
    }

    /**
     * Represents the value of the index calculation formula using the current offer values of the component securities. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of OFFER_INDEX_VALUE_DECIMALS
     */
    public long offerIndexValue() {
        return Codec.getLongBE(buffer, offset + OFFER_INDEX_VALUE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        ParticipantId participantId = participantId();
        if (participantId == null) {
            builder.append("participantId=").append(participantIdRaw());
        }
        else {
            builder.append("participantId=").append(participantId.name());
        }
        builder.append(", seconds=").append(seconds());
        builder.append(", nanoseconds=").append(nanoseconds());
        builder.append(", messageId=").append(messageId());
        builder.append(", transactionId=").append(transactionId());
        builder.append(", participantReferenceNumber=").append(participantReferenceNumber());
        builder.append(", indexSymbol=").append(indexSymbol());
        builder.append(", bidIndexValue=").append(bidIndexValue());
        builder.append(", offerIndexValue=").append(offerIndexValue());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
