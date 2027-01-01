package omi.flyweights.nseindia.nseix.recovery.tbt.v1_4.messages.application;

import omi.flyweights.nseindia.nseix.recovery.tbt.v1_4.enums.SessionIndc;
import omi.flyweights.nseindia.nseix.recovery.tbt.v1_4.enums.Status;
import omi.flyweights.nseindia.nseix.recovery.tbt.v1_4.types.Codec;
import omi.flyweights.nseindia.nseix.recovery.tbt.v1_4.types.Flyweight;
import omi.flyweights.nseindia.nseix.recovery.tbt.v1_4.types.Message;
import omi.flyweights.nseindia.nseix.recovery.tbt.v1_4.types.TextView;

/**
 * Represents the MarketStatusMessage message from the Recovery protocol.
 *
 * <p>
 * Sent whenever the status of the market is changed to preopen, preopen-end, open, closed, preclose and preclose-end, for both T and T+1 sessions (section 6.5).
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 18;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #instrument()} starts, from the message's start.
     */
    public static final int INSTRUMENT_OFFSET = 8;

    /**
     * Where {@link #status()} starts, from the message's start.
     */
    public static final int STATUS_OFFSET = 14;

    /**
     * Where {@link #sessionIndc()} starts, from the message's start.
     */
    public static final int SESSION_INDC_OFFSET = 16;

    private final TextView instrumentView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketStatusMessage() {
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
     * Time in nanoseconds from 01-Jan-1980 00:00:00
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Name of the instrument for which the status change message is being sent, e.g. FUTIDX, OPTIDX
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrument() {
        return instrumentView.wrap(buffer, offset + INSTRUMENT_OFFSET);
    }

    /**
     * Name of the instrument for which the status change message is being sent, e.g. FUTIDX, OPTIDX
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instrumentRaw() {
        return Codec.getUnsigned6BE(buffer, offset + INSTRUMENT_OFFSET);
    }

    /**
     * '0' Preopen, '1' Open, '2' Closed, '3' Preopen-end, '4' PreClose, '5' PreClose-end
     *
     * @return the value, or null when the protocol declares none for {@link #statusRaw()}
     */
    public Status status() {
        return Status.get(statusRaw());
    }

    /**
     * '0' Preopen, '1' Open, '2' Closed, '3' Preopen-end, '4' PreClose, '5' PreClose-end
     *
     * @return the value as it was sent
     */
    public short statusRaw() {
        return Codec.getShortLE(buffer, offset + STATUS_OFFSET);
    }

    /**
     * '1' T Session, '2' T+1 Session
     *
     * @return the value, or null when the protocol declares none for {@link #sessionIndcRaw()}
     */
    public SessionIndc sessionIndc() {
        return SessionIndc.get(sessionIndcRaw());
    }

    /**
     * '1' T Session, '2' T+1 Session
     *
     * @return the value as it was sent
     */
    public short sessionIndcRaw() {
        return Codec.getShortLE(buffer, offset + SESSION_INDC_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", instrument=").append(instrument());
        Status status = status();
        if (status == null) {
            builder.append(", status=").append(statusRaw());
        }
        else {
            builder.append(", status=").append(status.name());
        }
        SessionIndc sessionIndc = sessionIndc();
        if (sessionIndc == null) {
            builder.append(", sessionIndc=").append(sessionIndcRaw());
        }
        else {
            builder.append(", sessionIndc=").append(sessionIndc.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
