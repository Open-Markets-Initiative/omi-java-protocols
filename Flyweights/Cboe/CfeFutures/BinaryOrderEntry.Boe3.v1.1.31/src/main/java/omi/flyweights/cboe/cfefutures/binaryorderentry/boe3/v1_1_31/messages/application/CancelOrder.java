package omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.messages.application;

import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.enums.ManualOrderIndicator;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.types.Codec;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.types.Flyweight;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.types.Message;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.types.TextView;

/**
 * Represents the CancelOrder message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Request to cancel a single order or quote
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CancelOrder extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Cancel Order";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 43;

    /**
     * Where {@link #origClOrdId()} starts, from the message's start.
     */
    public static final int ORIG_CL_ORD_ID_OFFSET = 0;

    /**
     * Where {@link #clearingFirm()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_OFFSET = 20;

    /**
     * Where {@link #manualOrderIndicator()} starts, from the message's start.
     */
    public static final int MANUAL_ORDER_INDICATOR_OFFSET = 24;

    /**
     * Where {@link #oeoId()} starts, from the message's start.
     */
    public static final int OEO_ID_OFFSET = 25;

    private final TextView origClOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView oeoIdView = new TextView(18, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CancelOrder() {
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
     * The ClOrdId of the original order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView origClOrdId() {
        return origClOrdIdView.wrap(buffer, offset + ORIG_CL_ORD_ID_OFFSET);
    }

    /**
     * EFID that will clear the trade
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingFirm() {
        return clearingFirmView.wrap(buffer, offset + CLEARING_FIRM_OFFSET);
    }

    /**
     * EFID that will clear the trade
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingFirmRaw() {
        return (Codec.getIntBE(buffer, offset + CLEARING_FIRM_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Y=Manual order entry N =Automated order entry
     *
     * @return the value, or null when the protocol declares none for {@link #manualOrderIndicatorRaw()}
     */
    public ManualOrderIndicator manualOrderIndicator() {
        return ManualOrderIndicator.get(manualOrderIndicatorRaw());
    }

    /**
     * Y=Manual order entry N =Automated order entry
     *
     * @return the value as it was sent
     */
    public char manualOrderIndicatorRaw() {
        return (char) (buffer.getByte(offset + MANUAL_ORDER_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Identifies the Order Entry Operator responsible for this message
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView oeoId() {
        return oeoIdView.wrap(buffer, offset + OEO_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("origClOrdId=").append(origClOrdId());
        builder.append(", clearingFirm=").append(clearingFirm());
        ManualOrderIndicator manualOrderIndicator = manualOrderIndicator();
        if (manualOrderIndicator == null) {
            builder.append(", manualOrderIndicator=").append(manualOrderIndicatorRaw());
        }
        else {
            builder.append(", manualOrderIndicator=").append(manualOrderIndicator.name());
        }
        builder.append(", oeoId=").append(oeoId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
