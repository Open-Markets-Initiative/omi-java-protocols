package omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application;

import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.types.Flyweight;
import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.types.Message;
import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.types.TextView;

/**
 * Represents the NltOrderMessageToTraderMessage message from the OrderEntry protocol.
 *
 * <p>
 * Tells the counter member's corporate manager of a negotiated large trade order placed against it
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NltOrderMessageToTraderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Nlt Order Message To Trader Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 276;

    /**
     * Where {@link #messageBuffer()} starts, from the message's start.
     */
    public static final int MESSAGE_BUFFER_OFFSET = 0;

    private final TextView messageBufferView = new TextView(276, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NltOrderMessageToTraderMessage() {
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
     * Text including the price, volume and counter member Id of the counter order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView messageBuffer() {
        return messageBufferView.wrap(buffer, offset + MESSAGE_BUFFER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("messageBuffer=").append(messageBuffer());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
