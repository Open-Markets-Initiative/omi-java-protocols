package omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_3.messages.application;

import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_3.enums.Side;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_3.types.Codec;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_3.types.Flyweight;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_3.types.Message;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_3.types.TextView;

/**
 * Represents the ActiveRiskQuantityUpdateNotificationMessage message from the RiskControl protocol.
 *
 * <p>
 * ActiveRiskQuantityUpdateNotificationMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ActiveRiskQuantityUpdateNotificationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Active Risk Quantity Update Notification Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 67;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 0;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 8;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 16;

    /**
     * Where {@link #trdMatchId()} starts, from the message's start.
     */
    public static final int TRD_MATCH_ID_OFFSET = 24;

    /**
     * Where {@link #efid()} starts, from the message's start.
     */
    public static final int EFID_OFFSET = 32;

    /**
     * Where {@link #underlier()} starts, from the message's start.
     */
    public static final int UNDERLIER_OFFSET = 36;

    /**
     * Where {@link #optionSecurityId()} starts, from the message's start.
     */
    public static final int OPTION_SECURITY_ID_OFFSET = 42;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 50;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 51;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 8;

    /**
     * Where {@link #lastQty()} starts, from the message's start.
     */
    public static final int LAST_QTY_OFFSET = 59;

    /**
     * Where {@link #unAckedQuantity()} starts, from the message's start.
     */
    public static final int UN_ACKED_QUANTITY_OFFSET = 63;

    private final TextView efidView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView underlierView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView optionSecurityIdView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ActiveRiskQuantityUpdateNotificationMessage() {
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
     * SendingTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongBE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * TransactTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongBE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * OrderID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongBE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * TrdMatchID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long trdMatchId() {
        return Codec.getLongBE(buffer, offset + TRD_MATCH_ID_OFFSET);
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
     * OptionSecurityID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView optionSecurityId() {
        return optionSecurityIdView.wrap(buffer, offset + OPTION_SECURITY_ID_OFFSET);
    }

    /**
     * OptionSecurityID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long optionSecurityIdRaw() {
        return Codec.getLongBE(buffer, offset + OPTION_SECURITY_ID_OFFSET);
    }

    /**
     * Side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * LastPx
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     */
    public long lastPx() {
        return Codec.getLongBE(buffer, offset + LAST_PX_OFFSET);
    }

    /**
     * LastQty
     *
     * @return the value
     */
    public long lastQty() {
        return Codec.getIntBE(buffer, offset + LAST_QTY_OFFSET) & 0xFFFFFFFFL;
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
        builder.append("sendingTime=").append(sendingTime());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", trdMatchId=").append(Long.toUnsignedString(trdMatchId()));
        builder.append(", efid=").append(efid());
        builder.append(", underlier=").append(underlier());
        builder.append(", optionSecurityId=").append(optionSecurityId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", lastPx=").append(Long.toUnsignedString(lastPx()));
        builder.append(", lastQty=").append(lastQty());
        builder.append(", unAckedQuantity=").append(unAckedQuantity());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
