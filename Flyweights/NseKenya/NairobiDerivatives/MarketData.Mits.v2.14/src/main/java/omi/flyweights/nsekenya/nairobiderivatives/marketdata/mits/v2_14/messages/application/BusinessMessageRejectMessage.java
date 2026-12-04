package omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.messages.application;

import omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.Codec;
import omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.Flyweight;
import omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.Message;
import omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.TextView;

/**
 * Represents the BusinessMessageRejectMessage message from the MarketData protocol.
 *
 * <p>
 * Returned in response to an incoming message to indicate a failure to process this message for some business validation failure.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BusinessMessageRejectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Business Message Reject Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 257;

    /**
     * Where {@link #referenceSequenceNumber()} starts, from the message's start.
     */
    public static final int REFERENCE_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #referenceMessageTypeLengthByte()} starts, from the message's start.
     */
    public static final int REFERENCE_MESSAGE_TYPE_LENGTH_BYTE_OFFSET = 4;

    /**
     * Where {@link #referenceMessageTypeCharacters()} starts, from the message's start.
     */
    public static final int REFERENCE_MESSAGE_TYPE_CHARACTERS_OFFSET = 5;

    /**
     * Where {@link #textP250LengthByte()} starts, from the message's start.
     */
    public static final int TEXT_P250_LENGTH_BYTE_OFFSET = 7;

    /**
     * Where {@link #textP250Characters()} starts, from the message's start.
     */
    public static final int TEXT_P250_CHARACTERS_OFFSET = 8;

    private final TextView referenceMessageTypeCharactersView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView textP250CharactersView = new TextView(249, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BusinessMessageRejectMessage() {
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
     * Indicates the sequence number of the failed message to which this reject is in response to.
     *
     * @return the value
     */
    public int referenceSequenceNumber() {
        return Codec.getIntLE(buffer, offset + REFERENCE_SEQUENCE_NUMBER_OFFSET);
    }

    /**
     * Count of characters in Reference Message Type
     *
     * @return the value
     */
    public short referenceMessageTypeLengthByte() {
        return (short) (buffer.getByte(offset + REFERENCE_MESSAGE_TYPE_LENGTH_BYTE_OFFSET) & 0xFF);
    }

    /**
     * Indicates the message type of the incoming message this reject is in response to.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView referenceMessageTypeCharacters() {
        return referenceMessageTypeCharactersView.wrap(buffer, offset + REFERENCE_MESSAGE_TYPE_CHARACTERS_OFFSET);
    }

    /**
     * Count of characters in Text P 250
     *
     * @return the value
     */
    public short textP250LengthByte() {
        return (short) (buffer.getByte(offset + TEXT_P250_LENGTH_BYTE_OFFSET) & 0xFF);
    }

    /**
     * The text of the rejection message.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView textP250Characters() {
        return textP250CharactersView.wrap(buffer, offset + TEXT_P250_CHARACTERS_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("referenceSequenceNumber=").append(referenceSequenceNumber());
        builder.append(", referenceMessageTypeLengthByte=").append(referenceMessageTypeLengthByte());
        builder.append(", referenceMessageTypeCharacters=").append(referenceMessageTypeCharacters());
        builder.append(", textP250LengthByte=").append(textP250LengthByte());
        builder.append(", textP250Characters=").append(textP250Characters());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
