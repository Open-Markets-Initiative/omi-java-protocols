package omi.flyweights.aquis.aquisstockexchange.realtime.amd.v1_2_3.messages.application;

import omi.flyweights.aquis.aquisstockexchange.realtime.amd.v1_2_3.types.Codec;
import omi.flyweights.aquis.aquisstockexchange.realtime.amd.v1_2_3.types.Flyweight;
import omi.flyweights.aquis.aquisstockexchange.realtime.amd.v1_2_3.types.Message;
import omi.flyweights.aquis.aquisstockexchange.realtime.amd.v1_2_3.types.TextView;

/**
 * Represents the TraderDefinitionMessage message from the RealTime protocol.
 *
 * <p>
 * A series of Trader Definition messages are published pre-market to identify the quote originators.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TraderDefinitionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trader Definition Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 18;

    /**
     * Where {@link #traderId()} starts, from the message's start.
     */
    public static final int TRADER_ID_OFFSET = 0;

    /**
     * Where {@link #senderId()} starts, from the message's start.
     */
    public static final int SENDER_ID_OFFSET = 2;

    private final TextView senderIdView = new TextView(16, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TraderDefinitionMessage() {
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
     * Numeric identifier of the market maker quoting
     *
     * @return the value
     */
    public int traderId() {
        return Codec.getShortLE(buffer, offset + TRADER_ID_OFFSET) & 0xFFFF;
    }

    /**
     * SenderID of the trader
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView senderId() {
        return senderIdView.wrap(buffer, offset + SENDER_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("traderId=").append(traderId());
        builder.append(", senderId=").append(senderId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
