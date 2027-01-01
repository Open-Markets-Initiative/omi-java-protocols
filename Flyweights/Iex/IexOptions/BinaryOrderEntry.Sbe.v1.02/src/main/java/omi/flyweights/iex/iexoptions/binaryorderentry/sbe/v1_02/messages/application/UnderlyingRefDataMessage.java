package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.messages.application;

import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.enums.MpvGroup;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.types.Codec;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.types.Flyweight;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.types.Message;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.types.TextView;

/**
 * Represents the UnderlyingRefDataMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * UnderlyingRefDataMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class UnderlyingRefDataMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Underlying Ref Data Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 25;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #underlyingId()} starts, from the message's start.
     */
    public static final int UNDERLYING_ID_OFFSET = 8;

    /**
     * Where {@link #underlyingSymbol()} starts, from the message's start.
     */
    public static final int UNDERLYING_SYMBOL_OFFSET = 12;

    /**
     * Where {@link #mic()} starts, from the message's start.
     */
    public static final int MIC_OFFSET = 20;

    /**
     * Where {@link #mpvGroup()} starts, from the message's start.
     */
    public static final int MPV_GROUP_OFFSET = 24;

    private final TextView underlyingSymbolView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView micView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public UnderlyingRefDataMessage() {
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
     * transactTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * underlyingId
     *
     * @return the value
     */
    public long underlyingId() {
        return Codec.getIntLE(buffer, offset + UNDERLYING_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * underlyingSymbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSymbol() {
        return underlyingSymbolView.wrap(buffer, offset + UNDERLYING_SYMBOL_OFFSET);
    }

    /**
     * underlyingSymbol
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long underlyingSymbolRaw() {
        return Codec.getLongBE(buffer, offset + UNDERLYING_SYMBOL_OFFSET);
    }

    /**
     * mic
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mic() {
        return micView.wrap(buffer, offset + MIC_OFFSET);
    }

    /**
     * mic
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long micRaw() {
        return (Codec.getIntBE(buffer, offset + MIC_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * mpvGroup
     *
     * @return the value, or null when the protocol declares none for {@link #mpvGroupRaw()}
     */
    public MpvGroup mpvGroup() {
        return MpvGroup.get(mpvGroupRaw());
    }

    /**
     * mpvGroup
     *
     * @return the value as it was sent
     */
    public byte mpvGroupRaw() {
        return buffer.getByte(offset + MPV_GROUP_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        builder.append(", underlyingId=").append(underlyingId());
        builder.append(", underlyingSymbol=").append(underlyingSymbol());
        builder.append(", mic=").append(mic());
        MpvGroup mpvGroup = mpvGroup();
        if (mpvGroup == null) {
            builder.append(", mpvGroup=").append(mpvGroupRaw());
        }
        else {
            builder.append(", mpvGroup=").append(mpvGroup.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
