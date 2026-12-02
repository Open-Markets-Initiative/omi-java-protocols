package omi.flyweights.nyse.amexequities.openbook.ultra.v2_1_k.messages.application;

import omi.flyweights.nyse.amexequities.openbook.ultra.v2_1_k.types.Codec;
import omi.flyweights.nyse.amexequities.openbook.ultra.v2_1_k.types.Flyweight;
import omi.flyweights.nyse.amexequities.openbook.ultra.v2_1_k.types.Message;
import omi.flyweights.nyse.amexequities.openbook.ultra.v2_1_k.types.TextView;

/**
 * Represents the ExtendedBookRefreshRequestMessage message from the OpenBook protocol.
 *
 * <p>
 * The Extended Book Refresh Request message allows the client to request a refresh by symbol index as opposed to symbol, and to request a refresh of all symbols in a channel.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExtendedBookRefreshRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Extended Book Refresh Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 26;

    /**
     * Where {@link #sourceId()} starts, from the message's start.
     */
    public static final int SOURCE_ID_OFFSET = 0;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 20;

    /**
     * Where {@link #msgType()} starts, from the message's start.
     */
    public static final int MSG_TYPE_OFFSET = 24;

    private final TextView sourceIdView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExtendedBookRefreshRequestMessage() {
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
     * The ID of the client that sent the request, left justified and null padded.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sourceId() {
        return sourceIdView.wrap(buffer, offset + SOURCE_ID_OFFSET);
    }

    /**
     * The ID (from the last Full Refresh Update) of the symbol for which information is requested. 0 = Requesting all symbols in this channel.
     *
     * @return the value
     */
    public int symbolIndex() {
        return Codec.getIntBE(buffer, offset + SYMBOL_INDEX_OFFSET);
    }

    /**
     * Unused. Any content will be ignored.
     *
     * @return the value
     */
    public short msgType() {
        return Codec.getShortBE(buffer, offset + MSG_TYPE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sourceId=").append(sourceId());
        builder.append(", symbolIndex=").append(symbolIndex());
        builder.append(", msgType=").append(msgType());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
