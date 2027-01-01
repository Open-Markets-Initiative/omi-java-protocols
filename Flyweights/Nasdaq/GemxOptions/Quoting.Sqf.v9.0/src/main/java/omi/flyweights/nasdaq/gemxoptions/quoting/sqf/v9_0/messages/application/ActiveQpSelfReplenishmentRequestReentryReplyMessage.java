package omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.messages.application;

import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.enums.StatusCode;
import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.types.Codec;
import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.types.Flyweight;
import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.types.Message;
import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.types.TextView;

/**
 * Represents the ActiveQpSelfReplenishmentRequestReentryReplyMessage message from the Quoting protocol.
 *
 * <p>
 * Acknowledgement for the ActiveQP Request/Reentry Message. Unsequenced.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ActiveQpSelfReplenishmentRequestReentryReplyMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Active Qp Self Replenishment Request Reentry Reply Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 38;

    /**
     * Where {@link #badge()} starts, from the message's start.
     */
    public static final int BADGE_OFFSET = 0;

    /**
     * Where {@link #messageId()} starts, from the message's start.
     */
    public static final int MESSAGE_ID_OFFSET = 4;

    /**
     * Where {@link #underlyingSymbol()} starts, from the message's start.
     */
    public static final int UNDERLYING_SYMBOL_OFFSET = 12;

    /**
     * Where {@link #statusCode()} starts, from the message's start.
     */
    public static final int STATUS_CODE_OFFSET = 25;

    /**
     * Where {@link #requestedReplenishmentValue()} starts, from the message's start.
     */
    public static final int REQUESTED_REPLENISHMENT_VALUE_OFFSET = 26;

    /**
     * Where {@link #activeCounterValue()} starts, from the message's start.
     */
    public static final int ACTIVE_COUNTER_VALUE_OFFSET = 30;

    /**
     * Where {@link #setContractLimit()} starts, from the message's start.
     */
    public static final int SET_CONTRACT_LIMIT_OFFSET = 34;

    private final TextView badgeView = new TextView(4, (byte) ' ', false, true);

    private final TextView underlyingSymbolView = new TextView(13, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ActiveQpSelfReplenishmentRequestReentryReplyMessage() {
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
     * Participant identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView badge() {
        return badgeView.wrap(buffer, offset + BADGE_OFFSET);
    }

    /**
     * Participant identifier
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long badgeRaw() {
        return (Codec.getIntBE(buffer, offset + BADGE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Message ID. Binary data type: any combination of bits.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long messageId() {
        return Codec.getLongBE(buffer, offset + MESSAGE_ID_OFFSET);
    }

    /**
     * Denotes the unique underlying stock symbol for the option symbol. Normally matches the stock symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSymbol() {
        return underlyingSymbolView.wrap(buffer, offset + UNDERLYING_SYMBOL_OFFSET);
    }

    /**
     * See Status Code Appendix
     *
     * @return the value, or null when the protocol declares none for {@link #statusCodeRaw()}
     */
    public StatusCode statusCode() {
        return StatusCode.get(statusCodeRaw());
    }

    /**
     * See Status Code Appendix
     *
     * @return the value as it was sent
     */
    public char statusCodeRaw() {
        return (char) (buffer.getByte(offset + STATUS_CODE_OFFSET) & 0xFF);
    }

    /**
     * Echo requested replenishment value
     *
     * @return the value
     */
    public long requestedReplenishmentValue() {
        return Codec.getIntBE(buffer, offset + REQUESTED_REPLENISHMENT_VALUE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Risk counter value after processing replenishment request.
     *
     * @return the value
     */
    public long activeCounterValue() {
        return Codec.getIntBE(buffer, offset + ACTIVE_COUNTER_VALUE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Current Set Contract limit for triggering purge
     *
     * @return the value
     */
    public long setContractLimit() {
        return Codec.getIntBE(buffer, offset + SET_CONTRACT_LIMIT_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("badge=").append(badge());
        builder.append(", messageId=").append(Long.toUnsignedString(messageId()));
        builder.append(", underlyingSymbol=").append(underlyingSymbol());
        StatusCode statusCode = statusCode();
        if (statusCode == null) {
            builder.append(", statusCode=").append(statusCodeRaw());
        }
        else {
            builder.append(", statusCode=").append(statusCode.name());
        }
        builder.append(", requestedReplenishmentValue=").append(requestedReplenishmentValue());
        builder.append(", activeCounterValue=").append(activeCounterValue());
        builder.append(", setContractLimit=").append(setContractLimit());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
