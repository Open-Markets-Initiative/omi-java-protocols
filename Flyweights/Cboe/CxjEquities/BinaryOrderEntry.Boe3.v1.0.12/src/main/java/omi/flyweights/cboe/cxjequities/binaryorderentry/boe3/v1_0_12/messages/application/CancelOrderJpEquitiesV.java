package omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.messages.application;

import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.types.Codec;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.types.Flyweight;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.types.Message;
import omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.types.TextView;

/**
 * Represents the CancelOrderJpEquitiesV message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Request to cancel a single order
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CancelOrderJpEquitiesV extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Cancel Order Jp Equities V";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #tradingFirm()} starts, from the message's start.
     */
    public static final int TRADING_FIRM_OFFSET = 0;

    /**
     * Where {@link #origClOrdId()} starts, from the message's start.
     */
    public static final int ORIG_CL_ORD_ID_OFFSET = 4;

    private final TextView tradingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView origClOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CancelOrderJpEquitiesV() {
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
     * The four-character identifier of the trading firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingFirm() {
        return tradingFirmView.wrap(buffer, offset + TRADING_FIRM_OFFSET);
    }

    /**
     * The four-character identifier of the trading firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tradingFirmRaw() {
        return (Codec.getIntBE(buffer, offset + TRADING_FIRM_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * The ClOrdID of the original order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView origClOrdId() {
        return origClOrdIdView.wrap(buffer, offset + ORIG_CL_ORD_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("tradingFirm=").append(tradingFirm());
        builder.append(", origClOrdId=").append(origClOrdId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
