package omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v1_0.messages.application;

import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v1_0.enums.Display;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v1_0.enums.Side;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v1_0.types.Codec;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v1_0.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v1_0.types.Message;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v1_0.types.TextView;

/**
 * Represents the AddOrderMessage message from the TotalView protocol.
 *
 * <p>
 * An Add Order Message indicates that a new order has been accepted by the NASDAQ system and added onto the book. It includes a session-unique Order Reference Number assigned by NASDAQ to the order, all other fields were specified by the party who entered the order. You will not receive an Add Order Message when a non-displayed order is added to the book.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AddOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Add Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 46;

    /**
     * Where {@link #orderReferenceNumber()} starts, from the message's start.
     */
    public static final int ORDER_REFERENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 9;

    /**
     * Where {@link #shares()} starts, from the message's start.
     */
    public static final int SHARES_OFFSET = 10;

    /**
     * Where {@link #stock()} starts, from the message's start.
     */
    public static final int STOCK_OFFSET = 19;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 25;

    /**
     * Where {@link #display()} starts, from the message's start.
     */
    public static final int DISPLAY_OFFSET = 45;

    private final TextView stockView = new TextView(6, (byte) ' ', false, true);

    private final TextView priceView = new TextView(20, (byte) ' ', true, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AddOrderMessage() {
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
     * The unique reference number assigned to this new order. Increasing, but not necessarily sequential.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long orderReferenceNumber() {
        return Codec.getDigits(buffer, offset + ORDER_REFERENCE_NUMBER_OFFSET, 9);
    }

    /**
     * "B" = buy order. "S" = sell order.
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * "B" = buy order. "S" = sell order.
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Total number of shares being added to the book (may be less than the number of shares entered).
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long shares() {
        return Codec.getDigits(buffer, offset + SHARES_OFFSET, 9);
    }

    /**
     * Stock symbol right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stock() {
        return stockView.wrap(buffer, offset + STOCK_OFFSET);
    }

    /**
     * Stock symbol right padded with spaces.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long stockRaw() {
        return Codec.getUnsigned6BE(buffer, offset + STOCK_OFFSET);
    }

    /**
     * The limit price of the order. 9 whole number places, a decimal point, and 10 decimal digits.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView price() {
        return priceView.wrap(buffer, offset + PRICE_OFFSET);
    }

    /**
     * "Y" = displayed in NASDAQ. The "S" value is no longer supported as of the NASDAQ/INET merger.
     *
     * @return the value, or null when the protocol declares none for {@link #displayRaw()}
     */
    public Display display() {
        return Display.get(displayRaw());
    }

    /**
     * "Y" = displayed in NASDAQ. The "S" value is no longer supported as of the NASDAQ/INET merger.
     *
     * @return the value as it was sent
     */
    public char displayRaw() {
        return (char) (buffer.getByte(offset + DISPLAY_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderReferenceNumber=");
        Codec.appendText(builder, buffer, offset + ORDER_REFERENCE_NUMBER_OFFSET, 9);
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", shares=");
        Codec.appendText(builder, buffer, offset + SHARES_OFFSET, 9);
        builder.append(", stock=").append(stock());
        builder.append(", price=").append(price());
        Display display = display();
        if (display == null) {
            builder.append(", display=").append(displayRaw());
        }
        else {
            builder.append(", display=").append(display.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
