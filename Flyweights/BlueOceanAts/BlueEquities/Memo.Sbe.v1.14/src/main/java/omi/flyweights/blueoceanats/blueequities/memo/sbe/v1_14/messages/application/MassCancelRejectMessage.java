package omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.messages.application;

import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.enums.MassCancelRejectReason;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.enums.SideOptional;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.types.Codec;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.types.Flyweight;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.types.Message;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.types.TextView;

/**
 * Represents the MassCancelRejectMessage message from the Memo protocol.
 *
 * <p>
 * A mass cancel request cannot be honored as sent
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassCancelRejectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Cancel Reject Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 56;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 0;

    /**
     * Where {@link #clordid()} starts, from the message's start.
     */
    public static final int CLORDID_OFFSET = 8;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 24;

    /**
     * Where {@link #symbolSfx()} starts, from the message's start.
     */
    public static final int SYMBOL_SFX_OFFSET = 30;

    /**
     * Where {@link #sideOptional()} starts, from the message's start.
     */
    public static final int SIDE_OPTIONAL_OFFSET = 36;

    /**
     * Where {@link #lowerThanPrice()} starts, from the message's start.
     */
    public static final int LOWER_THAN_PRICE_OFFSET = 37;

    /**
     * The decimal places of {@link #lowerThanPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LOWER_THAN_PRICE_DECIMALS = 6;

    /**
     * Where {@link #higherThanPrice()} starts, from the message's start.
     */
    public static final int HIGHER_THAN_PRICE_OFFSET = 45;

    /**
     * The decimal places of {@link #higherThanPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGHER_THAN_PRICE_DECIMALS = 6;

    /**
     * Where {@link #cancelGroupId()} starts, from the message's start.
     */
    public static final int CANCEL_GROUP_ID_OFFSET = 53;

    /**
     * Where {@link #massCancelRejectReason()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_REJECT_REASON_OFFSET = 55;

    private final TextView clordidView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView symbolSfxView = new TextView(6, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassCancelRejectMessage() {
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
     * The time the message was sent, nanoseconds since the unix epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongBE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * Unique identifier of the order as assigned by the client, unique within a single trading day
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clordid() {
        return clordidView.wrap(buffer, offset + CLORDID_OFFSET);
    }

    /**
     * Cms symbol tradable instrument
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Cms symbol tradable instrument
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Cms symbol suffix, additional information about the security such as preferred or warrants
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolSfx() {
        return symbolSfxView.wrap(buffer, offset + SYMBOL_SFX_OFFSET);
    }

    /**
     * Cms symbol suffix, additional information about the security such as preferred or warrants
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolSfxRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SYMBOL_SFX_OFFSET);
    }

    /**
     * Side of order; null when side is not used as a cancel filter
     *
     * @return the value, or null when the protocol declares none for {@link #sideOptionalRaw()}
     */
    public SideOptional sideOptional() {
        return SideOptional.get(sideOptionalRaw());
    }

    /**
     * Side of order; null when side is not used as a cancel filter
     *
     * @return the value as it was sent
     */
    public char sideOptionalRaw() {
        return (char) (buffer.getByte(offset + SIDE_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * Mass cancel filter including any order with a lower or equal limit price; usable only with a specific symbol
     *
     * @return the raw integer, the value times ten to the power of LOWER_THAN_PRICE_DECIMALS
     */
    public long lowerThanPrice() {
        return Codec.getLongBE(buffer, offset + LOWER_THAN_PRICE_OFFSET);
    }

    /**
     * Mass cancel filter including any order with a higher or equal limit price; usable only with a specific symbol
     *
     * @return the raw integer, the value times ten to the power of HIGHER_THAN_PRICE_DECIMALS
     */
    public long higherThanPrice() {
        return Codec.getLongBE(buffer, offset + HIGHER_THAN_PRICE_OFFSET);
    }

    /**
     * Unique identifier of a custom cancel group
     *
     * @return the value
     */
    public int cancelGroupId() {
        return Codec.getShortBE(buffer, offset + CANCEL_GROUP_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Code identifying the reason a mass cancellation request was rejected
     *
     * @return the value, or null when the protocol declares none for {@link #massCancelRejectReasonRaw()}
     */
    public MassCancelRejectReason massCancelRejectReason() {
        return MassCancelRejectReason.get(massCancelRejectReasonRaw());
    }

    /**
     * Code identifying the reason a mass cancellation request was rejected
     *
     * @return the value as it was sent
     */
    public short massCancelRejectReasonRaw() {
        return (short) (buffer.getByte(offset + MASS_CANCEL_REJECT_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sendingTime=").append(sendingTime());
        builder.append(", clordid=").append(clordid());
        builder.append(", symbol=").append(symbol());
        builder.append(", symbolSfx=").append(symbolSfx());
        SideOptional sideOptional = sideOptional();
        if (sideOptional == null) {
            builder.append(", sideOptional=").append(sideOptionalRaw());
        }
        else {
            builder.append(", sideOptional=").append(sideOptional.name());
        }
        builder.append(", lowerThanPrice=").append(lowerThanPrice());
        builder.append(", higherThanPrice=").append(higherThanPrice());
        builder.append(", cancelGroupId=").append(cancelGroupId());
        MassCancelRejectReason massCancelRejectReason = massCancelRejectReason();
        if (massCancelRejectReason == null) {
            builder.append(", massCancelRejectReason=").append(massCancelRejectReasonRaw());
        }
        else {
            builder.append(", massCancelRejectReason=").append(massCancelRejectReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
