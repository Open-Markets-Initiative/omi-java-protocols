package omi.flyweights.nseindia.nsecd.orderentry.nnf.v6_4.messages.application;

import omi.flyweights.nseindia.nsecd.orderentry.nnf.v6_4.types.Codec;
import omi.flyweights.nseindia.nsecd.orderentry.nnf.v6_4.types.Flyweight;
import omi.flyweights.nseindia.nsecd.orderentry.nnf.v6_4.types.Message;
import omi.flyweights.nseindia.nsecd.orderentry.nnf.v6_4.types.TextView;

/**
 * Represents the CtrlMsgToTraderMessage message from the OrderEntry protocol.
 *
 * <p>
 * 5295 MS_TRADER_INT_MSG 290 B, carried in the MS_TRADER_INT_MSG structure
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CtrlMsgToTraderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Ctrl Msg To Trader Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 250;

    /**
     * Where {@link #traderId()} starts, from the message's start.
     */
    public static final int TRADER_ID_OFFSET = 0;

    /**
     * Where {@link #actionCode()} starts, from the message's start.
     */
    public static final int ACTION_CODE_OFFSET = 4;

    /**
     * Where {@link #broadCastMessageLength()} starts, from the message's start.
     */
    public static final int BROAD_CAST_MESSAGE_LENGTH_OFFSET = 8;

    /**
     * Where {@link #broadCastMessage()} starts, from the message's start.
     */
    public static final int BROAD_CAST_MESSAGE_OFFSET = 10;

    private final TextView actionCodeView = new TextView(3, (byte) ' ', false, true);

    private final TextView broadCastMessageView = new TextView(239, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CtrlMsgToTraderMessage() {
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
     * This field should contain the trader ID
     *
     * @return the value
     */
    public int traderId() {
        return Codec.getIntBE(buffer, offset + TRADER_ID_OFFSET);
    }

    /**
     * This field contains the action code which indicates the action taken
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView actionCode() {
        return actionCodeView.wrap(buffer, offset + ACTION_CODE_OFFSET);
    }

    /**
     * This field contains the action code which indicates the action taken
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long actionCodeRaw() {
        return Codec.getUnsigned3BE(buffer, offset + ACTION_CODE_OFFSET);
    }

    /**
     * Message Length
     *
     * @return the value
     */
    public short broadCastMessageLength() {
        return Codec.getShortBE(buffer, offset + BROAD_CAST_MESSAGE_LENGTH_OFFSET);
    }

    /**
     * Message
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView broadCastMessage() {
        return broadCastMessageView.wrap(buffer, offset + BROAD_CAST_MESSAGE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("traderId=").append(traderId());
        builder.append(", actionCode=").append(actionCode());
        builder.append(", broadCastMessageLength=").append(broadCastMessageLength());
        builder.append(", broadCastMessage=").append(broadCastMessage());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
