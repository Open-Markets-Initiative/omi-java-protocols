package omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.messages.application;

import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.types.Codec;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.types.Flyweight;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.types.Message;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.types.TextView;

/**
 * Represents the OrderCancelRequestMessage message from the Memo protocol.
 *
 * <p>
 * Cancels all remaining size on an order; naming the exchange Order Id cancels an order entered on another account or through the Memo Fix ports; Fix message type F
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderCancelRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Cancel Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 52;

    /**
     * Where {@link #origclordidOptional()} starts, from the message's start.
     */
    public static final int ORIGCLORDID_OPTIONAL_OFFSET = 0;

    /**
     * Where {@link #orderIdOptional()} starts, from the message's start.
     */
    public static final int ORDER_ID_OPTIONAL_OFFSET = 16;

    /**
     * Where {@link #clordid()} starts, from the message's start.
     */
    public static final int CLORDID_OFFSET = 24;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 40;

    /**
     * Where {@link #symbolSfx()} starts, from the message's start.
     */
    public static final int SYMBOL_SFX_OFFSET = 46;

    private final TextView origclordidOptionalView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView clordidView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView symbolSfxView = new TextView(6, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderCancelRequestMessage() {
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
     * The ClOrdID of the previous order, not the initial order of the day
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView origclordidOptional() {
        return origclordidOptionalView.wrap(buffer, offset + ORIGCLORDID_OPTIONAL_OFFSET);
    }

    /**
     * Order Id as assigned by the exchange
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderIdOptional() {
        return Codec.getLongBE(buffer, offset + ORDER_ID_OPTIONAL_OFFSET);
    }

    /**
     * Unique identifier of the order as assigned by the client, unique within a single trading day
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clordid() {
        return clordidView.wrap(buffer, offset + CLORDID_OFFSET);
    }

    /**
     * Cms symbol tradable instrument
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Cms symbol tradable instrument
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Cms symbol suffix, additional information about the security such as preferred or warrants
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolSfx() {
        return symbolSfxView.wrap(buffer, offset + SYMBOL_SFX_OFFSET);
    }

    /**
     * Cms symbol suffix, additional information about the security such as preferred or warrants
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolSfxRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SYMBOL_SFX_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("origclordidOptional=").append(origclordidOptional());
        builder.append(", orderIdOptional=").append(Long.toUnsignedString(orderIdOptional()));
        builder.append(", clordid=").append(clordid());
        builder.append(", symbol=").append(symbol());
        builder.append(", symbolSfx=").append(symbolSfx());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
