package omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.messages.application;

import omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.types.Codec;
import omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.types.Flyweight;
import omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.types.Message;
import omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.types.TextView;

/**
 * Represents the DeleteGiveUp message from the SolaTradeReporting protocol.
 *
 * <p>
 * The guide states this message as having the same structure as message type 44, whose fields are written out here.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DeleteGiveUp extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Delete Give Up";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 25;

    /**
     * Where {@link #referenceTransactionId()} starts, from the message's start.
     */
    public static final int REFERENCE_TRANSACTION_ID_OFFSET = 0;

    /**
     * Where {@link #referenceTradeNumber()} starts, from the message's start.
     */
    public static final int REFERENCE_TRADE_NUMBER_OFFSET = 10;

    private final TextView referenceTradeNumberView = new TextView(15, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DeleteGiveUp() {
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
     * For Message Type 42 – New Allocation Identifies the Unique Transaction ID of the parent Trade under which the Allocation is to be created. For Message Type 43 – Modify Allocation Identifies the Unique Transaction ID of the original Allocation which is to be modified. For Message Type 52 – New Give-Up Identifies the Unique Transaction ID of the parent Trade under which the Give-Up is to be created. For Message Type 53 – Modify Give-Up Identifies the Unique Transaction ID of the original Give- Up which is to be modified.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long referenceTransactionId() {
        return Codec.getDigits(buffer, offset + REFERENCE_TRANSACTION_ID_OFFSET, 10);
    }

    /**
     * Identification of the Trade received from the Message Type 30 - Trade This refers to the Trade Number under which a New Allocation (or Give-Up) is to be created or under which an existing Allocation (or Give-Up) is to be modified.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView referenceTradeNumber() {
        return referenceTradeNumberView.wrap(buffer, offset + REFERENCE_TRADE_NUMBER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("referenceTransactionId=");
        Codec.appendText(builder, buffer, offset + REFERENCE_TRANSACTION_ID_OFFSET, 10);
        builder.append(", referenceTradeNumber=").append(referenceTradeNumber());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
