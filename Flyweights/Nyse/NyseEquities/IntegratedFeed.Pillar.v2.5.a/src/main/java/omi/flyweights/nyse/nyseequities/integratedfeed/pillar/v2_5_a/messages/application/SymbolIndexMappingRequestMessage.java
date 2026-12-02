package omi.flyweights.nyse.nyseequities.integratedfeed.pillar.v2_5_a.messages.application;

import omi.flyweights.nyse.nyseequities.integratedfeed.pillar.v2_5_a.enums.RetransmitMethod;
import omi.flyweights.nyse.nyseequities.integratedfeed.pillar.v2_5_a.types.Codec;
import omi.flyweights.nyse.nyseequities.integratedfeed.pillar.v2_5_a.types.Flyweight;
import omi.flyweights.nyse.nyseequities.integratedfeed.pillar.v2_5_a.types.Message;
import omi.flyweights.nyse.nyseequities.integratedfeed.pillar.v2_5_a.types.TextView;

/**
 * Represents the SymbolIndexMappingRequestMessage message from the IntegratedFeed protocol.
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
     * The unique ID of this symbol for all products within this market. This ID cannot be used to cross reference a security between markets.
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The ID of the client requesting this retransmission . This field is up to 9 characters, null terminated.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sourceId() {
        return sourceIdView.wrap(buffer, offset + SOURCE_ID_OFFSET);
    }

    /**
     * The unique ID for this NYSE feed listed in the feed’s client specification.
     *
     * @return the value
     */
    public short productId() {
        return (short) (buffer.getByte(offset + PRODUCT_ID_OFFSET) & 0xFF);
    }

    /**
     * The ID of the multicast channel over which the packet was sent.
     *
     * @return the value
     */
    public short channelId() {
        return (short) (buffer.getByte(offset + CHANNEL_ID_OFFSET) & 0xFF);
    }

    /**
     * The delivery method for the requested symbol index mapping information.
     *
     * @return the value, or null when the protocol declares none for {@link #retransmitMethodRaw()}
     */
    public RetransmitMethod retransmitMethod() {
        return RetransmitMethod.get(retransmitMethodRaw());
    }

    /**
     * The delivery method for the requested symbol index mapping information.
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
