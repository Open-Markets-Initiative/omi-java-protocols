package omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application;

import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.Codec;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.Flyweight;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.Message;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.TextView;

/**
 * Represents the GlobalIndicesMessage message from the OrderEntry protocol.
 *
 * <p>
 * Carries the values of a global index
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class GlobalIndicesMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Global Indices Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 98;

    /**
     * Where {@link #token()} starts, from the message's start.
     */
    public static final int TOKEN_OFFSET = 0;

    /**
     * Where {@link #nameField()} starts, from the message's start.
     */
    public static final int NAME_OFFSET = 4;

    /**
     * Where {@link #open()} starts, from the message's start.
     */
    public static final int OPEN_OFFSET = 54;

    /**
     * Where {@link #high()} starts, from the message's start.
     */
    public static final int HIGH_OFFSET = 58;

    /**
     * Where {@link #low()} starts, from the message's start.
     */
    public static final int LOW_OFFSET = 62;

    /**
     * Where {@link #last()} starts, from the message's start.
     */
    public static final int LAST_OFFSET = 66;

    /**
     * Where {@link #close()} starts, from the message's start.
     */
    public static final int CLOSE_OFFSET = 70;

    /**
     * Where {@link #prevClose()} starts, from the message's start.
     */
    public static final int PREV_CLOSE_OFFSET = 74;

    /**
     * Where {@link #lifeHigh()} starts, from the message's start.
     */
    public static final int LIFE_HIGH_OFFSET = 78;

    /**
     * Where {@link #lifeLow()} starts, from the message's start.
     */
    public static final int LIFE_LOW_OFFSET = 82;

    private final TextView nameFieldView = new TextView(50, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public GlobalIndicesMessage() {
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
     * Token number of the contract
     *
     * @return the value
     */
    public int token() {
        return Codec.getIntBE(buffer, offset + TOKEN_OFFSET);
    }

    /**
     * Name of the index
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView nameField() {
        return nameFieldView.wrap(buffer, offset + NAME_OFFSET);
    }

    /**
     * Opening value
     *
     * @return the value
     */
    public int open() {
        return Codec.getIntBE(buffer, offset + OPEN_OFFSET);
    }

    /**
     * Highest index
     *
     * @return the value
     */
    public int high() {
        return Codec.getIntBE(buffer, offset + HIGH_OFFSET);
    }

    /**
     * Lowest index
     *
     * @return the value
     */
    public int low() {
        return Codec.getIntBE(buffer, offset + LOW_OFFSET);
    }

    /**
     * Last value
     *
     * @return the value
     */
    public int last() {
        return Codec.getIntBE(buffer, offset + LAST_OFFSET);
    }

    /**
     * Closing value
     *
     * @return the value
     */
    public int close() {
        return Codec.getIntBE(buffer, offset + CLOSE_OFFSET);
    }

    /**
     * Previous closing value
     *
     * @return the value
     */
    public int prevClose() {
        return Codec.getIntBE(buffer, offset + PREV_CLOSE_OFFSET);
    }

    /**
     * Highest value on record
     *
     * @return the value
     */
    public int lifeHigh() {
        return Codec.getIntBE(buffer, offset + LIFE_HIGH_OFFSET);
    }

    /**
     * Lowest value on record
     *
     * @return the value
     */
    public int lifeLow() {
        return Codec.getIntBE(buffer, offset + LIFE_LOW_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("token=").append(token());
        builder.append(", nameField=").append(nameField());
        builder.append(", open=").append(open());
        builder.append(", high=").append(high());
        builder.append(", low=").append(low());
        builder.append(", last=").append(last());
        builder.append(", close=").append(close());
        builder.append(", prevClose=").append(prevClose());
        builder.append(", lifeHigh=").append(lifeHigh());
        builder.append(", lifeLow=").append(lifeLow());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
