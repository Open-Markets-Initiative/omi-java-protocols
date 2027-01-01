package omi.flyweights.nseindia.nseix.mtbtndal.tbt.v1_5.messages.application;

import omi.flyweights.nseindia.nseix.mtbtndal.tbt.v1_5.enums.SessionIndicator;
import omi.flyweights.nseindia.nseix.mtbtndal.tbt.v1_5.enums.Status;
import omi.flyweights.nseindia.nseix.mtbtndal.tbt.v1_5.types.Codec;
import omi.flyweights.nseindia.nseix.mtbtndal.tbt.v1_5.types.Flyweight;
import omi.flyweights.nseindia.nseix.mtbtndal.tbt.v1_5.types.Message;
import omi.flyweights.nseindia.nseix.mtbtndal.tbt.v1_5.types.TextView;

/**
 * Represents the MarketStatusMessage message from the MtbtNdal protocol.
 *
 * <p>
 * Sent whenever the status of the market is changed to pre-open, pre-open end, open, closed, pre-close or pre-close end, for both T and T+1 sessions.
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
     * Where {@link #sessionIndicator()} starts, from the message's start.
     */
    public static final int SESSION_INDICATOR_OFFSET = 16;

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
     * Security instrument, e.g. FUTIDX, FUTSTK; commodity instrument, e.g. FUTCOM
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrument() {
        return instrumentView.wrap(buffer, offset + INSTRUMENT_OFFSET);
    }

    /**
     * Security instrument, e.g. FUTIDX, FUTSTK; commodity instrument, e.g. FUTCOM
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
     * Market status
     *
     * @return the value, or null when the protocol declares none for {@link #statusRaw()}
     */
    public Status status() {
        return Status.get(statusRaw());
    }

    /**
     * Market status
     *
     * @return the value as it was sent
     */
    public short statusRaw() {
        return Codec.getShortLE(buffer, offset + STATUS_OFFSET);
    }

    /**
     * Trading session
     *
     * @return the value, or null when the protocol declares none for {@link #sessionIndicatorRaw()}
     */
    public SessionIndicator sessionIndicator() {
        return SessionIndicator.get(sessionIndicatorRaw());
    }

    /**
     * Trading session
     *
     * @return the value as it was sent
     */
    public short sessionIndicatorRaw() {
        return Codec.getShortLE(buffer, offset + SESSION_INDICATOR_OFFSET);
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
        SessionIndicator sessionIndicator = sessionIndicator();
        if (sessionIndicator == null) {
            builder.append(", sessionIndicator=").append(sessionIndicatorRaw());
        }
        else {
            builder.append(", sessionIndicator=").append(sessionIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
