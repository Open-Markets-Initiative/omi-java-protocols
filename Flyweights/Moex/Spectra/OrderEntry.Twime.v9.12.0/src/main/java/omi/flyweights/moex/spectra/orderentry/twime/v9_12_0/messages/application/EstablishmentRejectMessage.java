package omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.messages.application;

import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.enums.EstablishmentRejectCode;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.types.Codec;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.types.Flyweight;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.types.Message;

/**
 * Represents the EstablishmentRejectMessage message from the OrderEntry protocol.
 *
 * <p>
 * EstablishmentRejectMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EstablishmentRejectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Establishment Reject Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #requestTimestamp()} starts, from the message's start.
     */
    public static final int REQUEST_TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #establishmentRejectCode()} starts, from the message's start.
     */
    public static final int ESTABLISHMENT_REJECT_CODE_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EstablishmentRejectMessage() {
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
     * RequestTimestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestTimestamp() {
        return Codec.getLongLE(buffer, offset + REQUEST_TIMESTAMP_OFFSET);
    }

    /**
     * EstablishmentRejectCode
     *
     * @return the value, or null when the protocol declares none for {@link #establishmentRejectCodeRaw()}
     */
    public EstablishmentRejectCode establishmentRejectCode() {
        return EstablishmentRejectCode.get(establishmentRejectCodeRaw());
    }

    /**
     * EstablishmentRejectCode
     *
     * @return the value as it was sent
     */
    public short establishmentRejectCodeRaw() {
        return (short) (buffer.getByte(offset + ESTABLISHMENT_REJECT_CODE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("requestTimestamp=").append(requestTimestamp());
        EstablishmentRejectCode establishmentRejectCode = establishmentRejectCode();
        if (establishmentRejectCode == null) {
            builder.append(", establishmentRejectCode=").append(establishmentRejectCodeRaw());
        }
        else {
            builder.append(", establishmentRejectCode=").append(establishmentRejectCode.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
