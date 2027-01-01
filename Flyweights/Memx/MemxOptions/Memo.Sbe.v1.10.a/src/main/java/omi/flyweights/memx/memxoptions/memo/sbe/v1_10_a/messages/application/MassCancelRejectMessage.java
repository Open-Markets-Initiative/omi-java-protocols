package omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.messages.application;

import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums.MassCancelRejectReason;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums.UnderlyingOrSeriesOptional;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.types.Codec;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.types.Flyweight;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.types.Message;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.types.TextView;

/**
 * Represents the MassCancelRejectMessage message from the Memo protocol.
 *
 * <p>
 * MassCancelRejectMessage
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
    public static final int BYTE_LENGTH = 52;

    /**
     * Where {@link #clordid()} starts, from the message's start.
     */
    public static final int CLORDID_OFFSET = 0;

    /**
     * Where {@link #massCancelRejectReason()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_REJECT_REASON_OFFSET = 20;

    /**
     * Where {@link #efidOptional()} starts, from the message's start.
     */
    public static final int EFID_OPTIONAL_OFFSET = 22;

    /**
     * Where {@link #underlyingOrSeriesOptional()} starts, from the message's start.
     */
    public static final int UNDERLYING_OR_SERIES_OPTIONAL_OFFSET = 26;

    /**
     * Where {@link #underlierOptional()} starts, from the message's start.
     */
    public static final int UNDERLIER_OPTIONAL_OFFSET = 27;

    /**
     * Where {@link #optionsSecurityIdOptional()} starts, from the message's start.
     */
    public static final int OPTIONS_SECURITY_ID_OPTIONAL_OFFSET = 33;

    /**
     * Where {@link #cancelGroupId()} starts, from the message's start.
     */
    public static final int CANCEL_GROUP_ID_OFFSET = 41;

    /**
     * Where {@link #massCancelInst()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_INST_OFFSET = 43;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 44;

    private final TextView clordidView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView efidOptionalView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView underlierOptionalView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView optionsSecurityIdOptionalView = new TextView(8, (byte) '\u0000', false, true);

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
     * Unique identifier of the order as assigned by the client.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clordid() {
        return clordidView.wrap(buffer, offset + CLORDID_OFFSET);
    }

    /**
     * Reason code for order rejection.
     *
     * @return the value, or null when the protocol declares none for {@link #massCancelRejectReasonRaw()}
     */
    public MassCancelRejectReason massCancelRejectReason() {
        return MassCancelRejectReason.get(massCancelRejectReasonRaw());
    }

    /**
     * Reason code for order rejection.
     *
     * @return the value as it was sent
     */
    public int massCancelRejectReasonRaw() {
        return Codec.getShortBE(buffer, offset + MASS_CANCEL_REJECT_REASON_OFFSET) & 0xFFFF;
    }

    /**
     * Cancel all orders on this EFID.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView efidOptional() {
        return efidOptionalView.wrap(buffer, offset + EFID_OPTIONAL_OFFSET);
    }

    /**
     * Cancel all orders on this EFID.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long efidOptionalRaw() {
        return (Codec.getIntBE(buffer, offset + EFID_OPTIONAL_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * If UnderlyingOrSeries is set to CancelAllOnSeries then OptionsSecurityID must be provided to denote the specific option series (root, put/call, expiration, and strike price) to cancel orders on. This option must be a series of the provided underlying symbol. If UnderlyingOrSeries is set to CancelAllOnUnderlying then all orders on that underlying that match the rest of the filter will be canceled.
     *
     * @return the value, or null when the protocol declares none for {@link #underlyingOrSeriesOptionalRaw()}
     */
    public UnderlyingOrSeriesOptional underlyingOrSeriesOptional() {
        return UnderlyingOrSeriesOptional.get(underlyingOrSeriesOptionalRaw());
    }

    /**
     * If UnderlyingOrSeries is set to CancelAllOnSeries then OptionsSecurityID must be provided to denote the specific option series (root, put/call, expiration, and strike price) to cancel orders on. This option must be a series of the provided underlying symbol. If UnderlyingOrSeries is set to CancelAllOnUnderlying then all orders on that underlying that match the rest of the filter will be canceled.
     *
     * @return the value as it was sent
     */
    public short underlyingOrSeriesOptionalRaw() {
        return (short) (buffer.getByte(offset + UNDERLYING_OR_SERIES_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * The Underlying symbol on which to cancel orders. If UnderlyingOrSeries is set to CancelAllOnSeries, cancels will be limited in scope for the OptionsSecurityID provided on this message.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlierOptional() {
        return underlierOptionalView.wrap(buffer, offset + UNDERLIER_OPTIONAL_OFFSET);
    }

    /**
     * The Underlying symbol on which to cancel orders. If UnderlyingOrSeries is set to CancelAllOnSeries, cancels will be limited in scope for the OptionsSecurityID provided on this message.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long underlierOptionalRaw() {
        return Codec.getUnsigned6BE(buffer, offset + UNDERLIER_OPTIONAL_OFFSET);
    }

    /**
     * The OptionsSecurityID of the tradable options product for the quote. The Underlier for all quotes in the repeating group must match the Underlier of the first quote in the repeating group.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView optionsSecurityIdOptional() {
        return optionsSecurityIdOptionalView.wrap(buffer, offset + OPTIONS_SECURITY_ID_OPTIONAL_OFFSET);
    }

    /**
     * The OptionsSecurityID of the tradable options product for the quote. The Underlier for all quotes in the repeating group must match the Underlier of the first quote in the repeating group.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long optionsSecurityIdOptionalRaw() {
        return Codec.getLongBE(buffer, offset + OPTIONS_SECURITY_ID_OPTIONAL_OFFSET);
    }

    /**
     * Unique identifier of custom cancel group.
     *
     * @return the value
     */
    public int cancelGroupId() {
        return Codec.getShortBE(buffer, offset + CANCEL_GROUP_ID_OFFSET) & 0xFFFF;
    }

    /**
     * MassCancelInstType bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte massCancelInst() {
        return buffer.getByte(offset + MASS_CANCEL_INST_OFFSET);
    }

    /**
     * Lockout
     *
     * @return bit 0 of {@link #massCancelInst()}
     */
    public boolean massCancelInstLockout() {
        return (massCancelInst() & 1L) != 0L;
    }

    /**
     * SendCancels
     *
     * @return bit 1 of {@link #massCancelInst()}
     */
    public boolean massCancelInstSendCancels() {
        return ((massCancelInst() >>> 1) & 1L) != 0L;
    }

    /**
     * CancelOrdersFromThisPortOnly
     *
     * @return bit 2 of {@link #massCancelInst()}
     */
    public boolean massCancelInstCancelOrdersFromThisPortOnly() {
        return ((massCancelInst() >>> 2) & 1L) != 0L;
    }

    /**
     * 5 reserved bits
     *
     * @return bits 3 through 7 of {@link #massCancelInst()}
     */
    public int massCancelInstReserved4To() {
        return (int) ((massCancelInst() >>> 3) & 0x1FL);
    }

    /**
     * Time of message transmission always expressed in UTC (Universal Time Coordinated, also known as GMT)
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongBE(buffer, offset + SENDING_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clordid=").append(clordid());
        MassCancelRejectReason massCancelRejectReason = massCancelRejectReason();
        if (massCancelRejectReason == null) {
            builder.append(", massCancelRejectReason=").append(massCancelRejectReasonRaw());
        }
        else {
            builder.append(", massCancelRejectReason=").append(massCancelRejectReason.name());
        }
        builder.append(", efidOptional=").append(efidOptional());
        UnderlyingOrSeriesOptional underlyingOrSeriesOptional = underlyingOrSeriesOptional();
        if (underlyingOrSeriesOptional == null) {
            builder.append(", underlyingOrSeriesOptional=").append(underlyingOrSeriesOptionalRaw());
        }
        else {
            builder.append(", underlyingOrSeriesOptional=").append(underlyingOrSeriesOptional.name());
        }
        builder.append(", underlierOptional=").append(underlierOptional());
        builder.append(", optionsSecurityIdOptional=").append(optionsSecurityIdOptional());
        builder.append(", cancelGroupId=").append(cancelGroupId());
        builder.append(", massCancelInst=").append(massCancelInst());
        builder.append(", sendingTime=").append(sendingTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
