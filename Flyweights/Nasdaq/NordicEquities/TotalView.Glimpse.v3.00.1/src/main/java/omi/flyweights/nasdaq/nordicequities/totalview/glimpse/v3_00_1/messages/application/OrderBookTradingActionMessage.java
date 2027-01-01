package omi.flyweights.nasdaq.nordicequities.totalview.glimpse.v3_00_1.messages.application;

import omi.flyweights.nasdaq.nordicequities.totalview.glimpse.v3_00_1.enums.Extension;
import omi.flyweights.nasdaq.nordicequities.totalview.glimpse.v3_00_1.enums.SymbolState;
import omi.flyweights.nasdaq.nordicequities.totalview.glimpse.v3_00_1.types.Codec;
import omi.flyweights.nasdaq.nordicequities.totalview.glimpse.v3_00_1.types.Flyweight;
import omi.flyweights.nasdaq.nordicequities.totalview.glimpse.v3_00_1.types.Message;
import omi.flyweights.nasdaq.nordicequities.totalview.glimpse.v3_00_1.types.TextView;

/**
 * Represents the OrderBookTradingActionMessage message from the TotalView protocol.
 *
 * <p>
 * Indicates the current trading status of a security
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderBookTradingActionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Book Trading Action Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 8;

    /**
     * Where {@link #orderBook()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_OFFSET = 10;

    /**
     * Where {@link #symbolState()} starts, from the message's start.
     */
    public static final int SYMBOL_STATE_OFFSET = 14;

    /**
     * Where {@link #extension()} starts, from the message's start.
     */
    public static final int EXTENSION_OFFSET = 15;

    /**
     * Where {@link #reason()} starts, from the message's start.
     */
    public static final int REASON_OFFSET = 16;

    private final TextView reasonView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderBookTradingActionMessage() {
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
     * Nanoseconds since midnight
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Nasdaq Nordic internal tracking number
     *
     * @return the value
     */
    public int trackingNumber() {
        return Codec.getShortBE(buffer, offset + TRACKING_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Order book id
     *
     * @return the value
     */
    public long orderBook() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trading state of the order book
     *
     * @return the value, or null when the protocol declares none for {@link #symbolStateRaw()}
     */
    public SymbolState symbolState() {
        return SymbolState.get(symbolStateRaw());
    }

    /**
     * Trading state of the order book
     *
     * @return the value as it was sent
     */
    public char symbolStateRaw() {
        return (char) (buffer.getByte(offset + SYMBOL_STATE_OFFSET) & 0xFF);
    }

    /**
     * Whether the cross has been extended
     *
     * @return the value, or null when the protocol declares none for {@link #extensionRaw()}
     */
    public Extension extension() {
        return Extension.get(extensionRaw());
    }

    /**
     * Whether the cross has been extended
     *
     * @return the value as it was sent
     */
    public char extensionRaw() {
        return (char) (buffer.getByte(offset + EXTENSION_OFFSET) & 0xFF);
    }

    /**
     * Halt reason code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reason() {
        return reasonView.wrap(buffer, offset + REASON_OFFSET);
    }

    /**
     * Halt reason code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long reasonRaw() {
        return (Codec.getIntBE(buffer, offset + REASON_OFFSET) & 0xFFFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", trackingNumber=").append(trackingNumber());
        builder.append(", orderBook=").append(orderBook());
        SymbolState symbolState = symbolState();
        if (symbolState == null) {
            builder.append(", symbolState=").append(symbolStateRaw());
        }
        else {
            builder.append(", symbolState=").append(symbolState.name());
        }
        Extension extension = extension();
        if (extension == null) {
            builder.append(", extension=").append(extensionRaw());
        }
        else {
            builder.append(", extension=").append(extension.name());
        }
        builder.append(", reason=").append(reason());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
