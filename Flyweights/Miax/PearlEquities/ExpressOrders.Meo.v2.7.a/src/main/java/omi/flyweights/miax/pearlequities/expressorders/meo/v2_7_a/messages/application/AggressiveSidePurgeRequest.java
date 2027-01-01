package omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_a.messages.application;

import omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_a.types.Codec;
import omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_a.types.Flyweight;
import omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_a.types.Message;
import omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_a.types.TextView;

/**
 * Represents the AggressiveSidePurgeRequest message from the ExpressOrders protocol.
 *
 * <p>
 * Firms can use this message format to request the atomic cancellation of orders for an MPID, symbol, side and price range
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AggressiveSidePurgeRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Aggressive Side Purge Request";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 55;

    /**
     * Where {@link #mpid()} starts, from the message's start.
     */
    public static final int MPID_OFFSET = 8;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 12;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 32;

    /**
     * Where {@link #purgeInstructions()} starts, from the message's start.
     */
    public static final int PURGE_INSTRUCTIONS_OFFSET = 36;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 37;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    private final TextView mpidView = new TextView(4, (byte) ' ', false, true);

    private final TextView clientOrderIdView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AggressiveSidePurgeRequest() {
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
     * Four character NSCC MPID of the Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpid() {
        return mpidView.wrap(buffer, offset + MPID_OFFSET);
    }

    /**
     * Four character NSCC MPID of the Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mpidRaw() {
        return (Codec.getIntBE(buffer, offset + MPID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Firm specified unique order Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientOrderId() {
        return clientOrderIdView.wrap(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * Symbol ID mapped to a given symbol
     *
     * @return the value
     */
    public long symbolId() {
        return Codec.getIntLE(buffer, offset + SYMBOL_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Asp flags
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte purgeInstructions() {
        return buffer.getByte(offset + PURGE_INSTRUCTIONS_OFFSET);
    }

    /**
     * Side
     *
     * @return bit 0 of {@link #purgeInstructions()}
     */
    public boolean purgeInstructionsSide() {
        return (purgeInstructions() & 1L) != 0L;
    }

    /**
     * Reserved for future use
     *
     * @return bits 1 through 7 of {@link #purgeInstructions()}
     */
    public int purgeInstructionsUnused() {
        return (int) ((purgeInstructions() >>> 1) & 0x7FL);
    }

    /**
     * Limit price of the order
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("mpid=").append(mpid());
        builder.append(", clientOrderId=").append(clientOrderId());
        builder.append(", symbolId=").append(symbolId());
        builder.append(", purgeInstructions=").append(purgeInstructions());
        builder.append(", price=").append(Long.toUnsignedString(price()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
