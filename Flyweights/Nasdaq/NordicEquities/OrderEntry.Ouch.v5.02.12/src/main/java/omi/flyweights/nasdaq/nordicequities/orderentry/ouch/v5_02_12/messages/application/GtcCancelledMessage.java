package omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_12.messages.application;

import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_12.enums.Reason;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_12.types.Codec;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_12.types.Flyweight;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_12.types.Message;

/**
 * Represents the GtcCancelledMessage message from the OrderEntry protocol.
 *
 * <p>
 * A Gtc order could not be restated in the morning
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class GtcCancelledMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Gtc Cancelled Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 22;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #originalOrderEntryDateValue()} starts, from the message's start.
     */
    public static final int ORIGINAL_ORDER_ENTRY_DATE_VALUE_OFFSET = 8;

    /**
     * Where {@link #originalOrderReferenceNumberValue()} starts, from the message's start.
     */
    public static final int ORIGINAL_ORDER_REFERENCE_NUMBER_VALUE_OFFSET = 12;

    /**
     * Where {@link #reason()} starts, from the message's start.
     */
    public static final int REASON_OFFSET = 20;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public GtcCancelledMessage() {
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
     * Nanoseconds past midnight
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Original order entry date for a good till cancel order
     *
     * @return the value
     */
    public long originalOrderEntryDateValue() {
        return Codec.getIntBE(buffer, offset + ORIGINAL_ORDER_ENTRY_DATE_VALUE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Original order reference number for a good till cancel order
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long originalOrderReferenceNumberValue() {
        return Codec.getLongBE(buffer, offset + ORIGINAL_ORDER_REFERENCE_NUMBER_VALUE_OFFSET);
    }

    /**
     * The reason the Gtc order was cancelled
     *
     * @return the value, or null when the protocol declares none for {@link #reasonRaw()}
     */
    public Reason reason() {
        return Reason.get(reasonRaw());
    }

    /**
     * The reason the Gtc order was cancelled
     *
     * @return the value as it was sent
     */
    public int reasonRaw() {
        return Codec.getShortBE(buffer, offset + REASON_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", originalOrderEntryDateValue=").append(originalOrderEntryDateValue());
        builder.append(", originalOrderReferenceNumberValue=").append(Long.toUnsignedString(originalOrderReferenceNumberValue()));
        Reason reason = reason();
        if (reason == null) {
            builder.append(", reason=").append(reasonRaw());
        }
        else {
            builder.append(", reason=").append(reason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
