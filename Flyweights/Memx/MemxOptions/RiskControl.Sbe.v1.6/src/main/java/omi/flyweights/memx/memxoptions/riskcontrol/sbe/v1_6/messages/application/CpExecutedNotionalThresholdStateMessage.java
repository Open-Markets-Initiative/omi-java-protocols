package omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.application;

import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.types.Codec;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.types.Flyweight;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.types.Message;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.types.TextView;

/**
 * Represents the CpExecutedNotionalThresholdStateMessage message from the RiskControl protocol.
 *
 * <p>
 * CPExecutedNotionalThresholdStateMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CpExecutedNotionalThresholdStateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Cp Executed Notional Threshold State Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 44;

    /**
     * Where {@link #clordidOptional()} starts, from the message's start.
     */
    public static final int CLORDID_OPTIONAL_OFFSET = 0;

    /**
     * Where {@link #underlierOptional()} starts, from the message's start.
     */
    public static final int UNDERLIER_OPTIONAL_OFFSET = 20;

    /**
     * Where {@link #efidOptional()} starts, from the message's start.
     */
    public static final int EFID_OPTIONAL_OFFSET = 26;

    /**
     * Where {@link #riskGroupId()} starts, from the message's start.
     */
    public static final int RISK_GROUP_ID_OFFSET = 30;

    /**
     * Where {@link #priceInDollars()} starts, from the message's start.
     */
    public static final int PRICE_IN_DOLLARS_OFFSET = 32;

    /**
     * Where {@link #periodInMilliSeconds()} starts, from the message's start.
     */
    public static final int PERIOD_IN_MILLI_SECONDS_OFFSET = 40;

    private final TextView clordidOptionalView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView underlierOptionalView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView efidOptionalView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CpExecutedNotionalThresholdStateMessage() {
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
    public TextView clordidOptional() {
        return clordidOptionalView.wrap(buffer, offset + CLORDID_OPTIONAL_OFFSET);
    }

    /**
     * Underlier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlierOptional() {
        return underlierOptionalView.wrap(buffer, offset + UNDERLIER_OPTIONAL_OFFSET);
    }

    /**
     * Underlier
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
     * EFID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView efidOptional() {
        return efidOptionalView.wrap(buffer, offset + EFID_OPTIONAL_OFFSET);
    }

    /**
     * EFID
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
     * RiskGroupID
     *
     * @return the value
     */
    public int riskGroupId() {
        return Codec.getShortBE(buffer, offset + RISK_GROUP_ID_OFFSET) & 0xFFFF;
    }

    /**
     * PriceInDollars
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long priceInDollars() {
        return Codec.getLongBE(buffer, offset + PRICE_IN_DOLLARS_OFFSET);
    }

    /**
     * PeriodInMilliSeconds
     *
     * @return the value
     */
    public long periodInMilliSeconds() {
        return Codec.getIntBE(buffer, offset + PERIOD_IN_MILLI_SECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clordidOptional=").append(clordidOptional());
        builder.append(", underlierOptional=").append(underlierOptional());
        builder.append(", efidOptional=").append(efidOptional());
        builder.append(", riskGroupId=").append(riskGroupId());
        builder.append(", priceInDollars=").append(Long.toUnsignedString(priceInDollars()));
        builder.append(", periodInMilliSeconds=").append(periodInMilliSeconds());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
