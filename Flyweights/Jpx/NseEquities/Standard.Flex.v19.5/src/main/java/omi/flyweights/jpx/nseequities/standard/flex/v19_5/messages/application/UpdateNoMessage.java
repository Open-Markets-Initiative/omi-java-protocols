package omi.flyweights.jpx.nseequities.standard.flex.v19_5.messages.application;

import omi.flyweights.jpx.nseequities.standard.flex.v19_5.types.Codec;
import omi.flyweights.jpx.nseequities.standard.flex.v19_5.types.Flyweight;
import omi.flyweights.jpx.nseequities.standard.flex.v19_5.types.Message;
import omi.flyweights.jpx.nseequities.standard.flex.v19_5.types.TextView;

/**
 * Represents the UpdateNoMessage message from the Standard protocol.
 *
 * <p>
 * In this tag, Update Number for each issue is set. This tag appears as part of realtime data.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class UpdateNoMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Update No Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #updateNo()} starts, from the message's start.
     */
    public static final int UPDATE_NO_OFFSET = 0;

    private final TextView updateNoView = new TextView(8, (byte) ' ', true, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public UpdateNoMessage() {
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
     * Indicates the update number. Larger update number indicates newer data.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView updateNo() {
        return updateNoView.wrap(buffer, offset + UPDATE_NO_OFFSET);
    }

    /**
     * Indicates the update number. Larger update number indicates newer data.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long updateNoRaw() {
        return Codec.getLongBE(buffer, offset + UPDATE_NO_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("updateNo=").append(updateNo());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
