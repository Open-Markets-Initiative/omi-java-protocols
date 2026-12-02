package omi.flyweights.nyse.nationalequities.integratedfeedrequest.pillar.v2_5_g.messages.application;

import omi.flyweights.nyse.nationalequities.integratedfeedrequest.pillar.v2_5_g.enums.RetransmitMethod;
import omi.flyweights.nyse.nationalequities.integratedfeedrequest.pillar.v2_5_g.types.Codec;
import omi.flyweights.nyse.nationalequities.integratedfeedrequest.pillar.v2_5_g.types.Flyweight;
import omi.flyweights.nyse.nationalequities.integratedfeedrequest.pillar.v2_5_g.types.Message;
import omi.flyweights.nyse.nationalequities.integratedfeedrequest.pillar.v2_5_g.types.TextView;

/**
 * Represents the SymbolIndexMappingRequestMessage message from the IntegratedFeedRequest protocol.
 *
 * <p>
 * This message is sent by clients via TCP/IP requesting the Symbol Index Mapping messages for one or all symbols in a specified channel.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SymbolIndexMappingRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Symbol Index Mapping Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 17;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 0;

    /**
     * Where {@link #sourceId()} starts, from the message's start.
     */
    public static final int SOURCE_ID_OFFSET = 4;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 14;

    /**
     * Where {@link #channelId()} starts, from the message's start.
     */
    public static final int CHANNEL_ID_OFFSET = 15;

    /**
     * Where {@link #retransmitMethod()} starts, from the message's start.
     */
    public static final int RETRANSMIT_METHOD_OFFSET = 16;

    private final TextView sourceIdView = new TextView(10, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SymbolIndexMappingRequestMessage() {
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
     * The ID (from the Symbol Index msg) of the symbol for which a refresh is requested. To request a refresh for all symbols in the specified channel, set this field to 0.
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The ID of the client requesting this retransmission. All trailing characters should be NULL.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sourceId() {
        return sourceIdView.wrap(buffer, offset + SOURCE_ID_OFFSET);
    }

    /**
     * The unique ID of the feed for which a retransmission is requested (listed in the feed's client specification).
     *
     * @return the value
     */
    public short productId() {
        return (short) (buffer.getByte(offset + PRODUCT_ID_OFFSET) & 0xFF);
    }

    /**
     * The ID of the multicast channel on which the gap occurred.
     *
     * @return the value
     */
    public short channelId() {
        return (short) (buffer.getByte(offset + CHANNEL_ID_OFFSET) & 0xFF);
    }

    /**
     * The delivery method for the requested symbol index mapping information. Valid values: 0 - deliver via UDP.
     *
     * @return the value, or null when the protocol declares none for {@link #retransmitMethodRaw()}
     */
    public RetransmitMethod retransmitMethod() {
        return RetransmitMethod.get(retransmitMethodRaw());
    }

    /**
     * The delivery method for the requested symbol index mapping information. Valid values: 0 - deliver via UDP.
     *
     * @return the value as it was sent
     */
    public short retransmitMethodRaw() {
        return (short) (buffer.getByte(offset + RETRANSMIT_METHOD_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolIndex=").append(symbolIndex());
        builder.append(", sourceId=").append(sourceId());
        builder.append(", productId=").append(productId());
        builder.append(", channelId=").append(channelId());
        RetransmitMethod retransmitMethod = retransmitMethod();
        if (retransmitMethod == null) {
            builder.append(", retransmitMethod=").append(retransmitMethodRaw());
        }
        else {
            builder.append(", retransmitMethod=").append(retransmitMethod.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
