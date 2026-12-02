package omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.messages.application;

import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.types.Codec;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.types.Flyweight;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.types.Message;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.types.TextView;

/**
 * Represents the SystemTextMessage message from the Mdf protocol.
 *
 * <p>
 * System Text Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SystemTextMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "System Text Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 1008;

    /**
     * Where {@link #textMessage()} starts, from the message's start.
     */
    public static final int TEXT_MESSAGE_OFFSET = 0;

    /**
     * Where {@link #messageDateTime()} starts, from the message's start.
     */
    public static final int MESSAGE_DATE_TIME_OFFSET = 200;

    /**
     * Where {@link #textMessageExtraFld()} starts, from the message's start.
     */
    public static final int TEXT_MESSAGE_EXTRA_FLD_OFFSET = 208;

    private final TextView textMessageView = new TextView(200, (byte) '\u0000', false, true);

    private final TextView textMessageExtraFldView = new TextView(800, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SystemTextMessage() {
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
     * Text Message
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView textMessage() {
        return textMessageView.wrap(buffer, offset + TEXT_MESSAGE_OFFSET);
    }

    /**
     * Date time the trade was investigated
     *
     * @return the value
     */
    public long messageDateTime() {
        return Codec.getLongBE(buffer, offset + MESSAGE_DATE_TIME_OFFSET);
    }

    /**
     * Extra field for text message when TextMessage field is not big enough. This should be appended to TextMessage if it is not empty.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView textMessageExtraFld() {
        return textMessageExtraFldView.wrap(buffer, offset + TEXT_MESSAGE_EXTRA_FLD_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("textMessage=").append(textMessage());
        builder.append(", messageDateTime=").append(messageDateTime());
        builder.append(", textMessageExtraFld=").append(textMessageExtraFld());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
