package omi.flyweights.imperative.intelligentcross.depthofbook.aspen.v1_13.messages.application;

import omi.flyweights.imperative.intelligentcross.depthofbook.aspen.v1_13.enums.State;
import omi.flyweights.imperative.intelligentcross.depthofbook.aspen.v1_13.types.Codec;
import omi.flyweights.imperative.intelligentcross.depthofbook.aspen.v1_13.types.Flyweight;
import omi.flyweights.imperative.intelligentcross.depthofbook.aspen.v1_13.types.Message;
import omi.flyweights.imperative.intelligentcross.depthofbook.aspen.v1_13.types.TextView;

/**
 * Represents the SymbolStateMessage message from the DepthOfBook protocol.
 *
 * <p>
 * Symbol State
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SymbolStateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Symbol State Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 27;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 0;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 10;

    /**
     * Where {@link #state()} starts, from the message's start.
     */
    public static final int STATE_OFFSET = 21;

    /**
     * Where {@link #reserved()} starts, from the message's start.
     */
    public static final int RESERVED_OFFSET = 22;

    /**
     * Where {@link #info()} starts, from the message's start.
     */
    public static final int INFO_OFFSET = 23;

    private final TextView symbolView = new TextView(11, (byte) ' ', false, true);

    private final TextView infoView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SymbolStateMessage() {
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
     * Symbol Index
     *
     * @return the value
     */
    public int symbolId() {
        return Codec.getShortLE(buffer, offset + SYMBOL_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Nanoseconds Since Epoch (UTC)
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Stock Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * State Values
     *
     * @return the value, or null when the protocol declares none for {@link #stateRaw()}
     */
    public State state() {
        return State.get(stateRaw());
    }

    /**
     * State Values
     *
     * @return the value as it was sent
     */
    public char stateRaw() {
        return (char) (buffer.getByte(offset + STATE_OFFSET) & 0xFF);
    }

    /**
     * Reserved for future use
     *
     * @return the character
     */
    public char reserved() {
        return (char) (buffer.getByte(offset + RESERVED_OFFSET) & 0xFF);
    }

    /**
     * optional text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView info() {
        return infoView.wrap(buffer, offset + INFO_OFFSET);
    }

    /**
     * optional text
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long infoRaw() {
        return (Codec.getIntBE(buffer, offset + INFO_OFFSET) & 0xFFFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolId=").append(symbolId());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", symbol=").append(symbol());
        State state = state();
        if (state == null) {
            builder.append(", state=").append(stateRaw());
        }
        else {
            builder.append(", state=").append(state.name());
        }
        builder.append(", reserved=").append(reserved());
        builder.append(", info=").append(info());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
