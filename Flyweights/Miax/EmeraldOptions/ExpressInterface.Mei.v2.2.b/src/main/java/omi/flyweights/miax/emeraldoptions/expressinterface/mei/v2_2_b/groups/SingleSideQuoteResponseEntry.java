package omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_b.groups;

import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_b.enums.QuoteStatus;
import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_b.types.Codec;
import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_b.types.Flyweight;

/**
 * One entry of Single Side Quote Response.
 *
 * <p>
 * 1 to 50 single-side quote responses
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class SingleSideQuoteResponseEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #quoteStatus()} starts, from the entry's start.
     */
    public static final int QUOTE_STATUS_OFFSET = 0;

    /**
     * Where {@link #engineSequenceNumber()} starts, from the entry's start.
     */
    public static final int ENGINE_SEQUENCE_NUMBER_OFFSET = 1;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public SingleSideQuoteResponseEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Quote status
     *
     * @return the value, or null when the protocol declares none for {@link #quoteStatusRaw()}
     */
    public QuoteStatus quoteStatus() {
        return QuoteStatus.get(quoteStatusRaw());
    }

    /**
     * Quote status
     *
     * @return the value as it was sent
     */
    public char quoteStatusRaw() {
        return (char) (buffer.getByte(offset + QUOTE_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Emerald Engine sequence number of this cancel
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long engineSequenceNumber() {
        return Codec.getLongLE(buffer, offset + ENGINE_SEQUENCE_NUMBER_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        QuoteStatus quoteStatus = quoteStatus();
        if (quoteStatus == null) {
            builder.append("quoteStatus=").append(quoteStatusRaw());
        }
        else {
            builder.append("quoteStatus=").append(quoteStatus.name());
        }
        builder.append(", engineSequenceNumber=").append(Long.toUnsignedString(engineSequenceNumber()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
