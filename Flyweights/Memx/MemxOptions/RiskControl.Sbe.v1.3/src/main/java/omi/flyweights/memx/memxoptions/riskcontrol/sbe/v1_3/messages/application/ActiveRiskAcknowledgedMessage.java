package omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_3.messages.application;

import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_3.types.Codec;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_3.types.Flyweight;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_3.types.Message;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_3.types.TextView;

/**
 * Represents the ActiveRiskAcknowledgedMessage message from the RiskControl protocol.
 *
 * <p>
 * ActiveRiskAcknowledgedMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ActiveRiskAcknowledgedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Active Risk Acknowledged Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 38;

    /**
     * Where {@link #clordid()} starts, from the message's start.
     */
    public static final int CLORDID_OFFSET = 0;

    /**
     * Where {@link #underlier()} starts, from the message's start.
     */
    public static final int UNDERLIER_OFFSET = 20;

    /**
     * Where {@link #efid()} starts, from the message's start.
     */
    public static final int EFID_OFFSET = 26;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 30;

    /**
     * Where {@link #unAckedQuantity()} starts, from the message's start.
     */
    public static final int UN_ACKED_QUANTITY_OFFSET = 34;

    private final TextView clordidView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView underlierView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView efidView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ActiveRiskAcknowledgedMessage() {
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
     * ClOrdID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clordid() {
        return clordidView.wrap(buffer, offset + CLORDID_OFFSET);
    }

    /**
     * Underlier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlier() {
        return underlierView.wrap(buffer, offset + UNDERLIER_OFFSET);
    }

    /**
     * Underlier
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long underlierRaw() {
        return Codec.getUnsigned6BE(buffer, offset + UNDERLIER_OFFSET);
    }

    /**
     * EFID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView efid() {
        return efidView.wrap(buffer, offset + EFID_OFFSET);
    }

    /**
     * EFID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long efidRaw() {
        return (Codec.getIntBE(buffer, offset + EFID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Quantity
     *
     * @return the value
     */
    public long quantity() {
        return Codec.getIntBE(buffer, offset + QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * UnAckedQuantity
     *
     * @return the value
     */
    public long unAckedQuantity() {
        return Codec.getIntBE(buffer, offset + UN_ACKED_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clordid=").append(clordid());
        builder.append(", underlier=").append(underlier());
        builder.append(", efid=").append(efid());
        builder.append(", quantity=").append(quantity());
        builder.append(", unAckedQuantity=").append(unAckedQuantity());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
