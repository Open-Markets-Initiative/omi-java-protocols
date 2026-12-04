package omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v1_49.messages.application;

import omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v1_49.enums.SeriesStatus;
import omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v1_49.enums.SuspensionIndicator;
import omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v1_49.types.Codec;
import omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v1_49.types.Flyweight;
import omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v1_49.types.Message;

/**
 * Represents the SeriesStatusMessage message from the StandardRefresh protocol.
 *
 * <p>
 * The Series Status message is generated whenever there is a change to suspension indicator or series status, or when the date/time of last trading is changed
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SeriesStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Series Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #orderbookId()} starts, from the message's start.
     */
    public static final int ORDERBOOK_ID_OFFSET = 0;

    /**
     * Where {@link #suspensionIndicator()} starts, from the message's start.
     */
    public static final int SUSPENSION_INDICATOR_OFFSET = 4;

    /**
     * Where {@link #seriesStatus()} starts, from the message's start.
     */
    public static final int SERIES_STATUS_OFFSET = 5;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SeriesStatusMessage() {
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
     * Uniquely identifies a series
     *
     * @return the value
     */
    public long orderbookId() {
        return Codec.getIntLE(buffer, offset + ORDERBOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates if the series is suspended
     *
     * @return the value, or null when the protocol declares none for {@link #suspensionIndicatorRaw()}
     */
    public SuspensionIndicator suspensionIndicator() {
        return SuspensionIndicator.get(suspensionIndicatorRaw());
    }

    /**
     * Indicates if the series is suspended
     *
     * @return the value as it was sent
     */
    public short suspensionIndicatorRaw() {
        return (short) (buffer.getByte(offset + SUSPENSION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * The actual status of the series
     *
     * @return the value, or null when the protocol declares none for {@link #seriesStatusRaw()}
     */
    public SeriesStatus seriesStatus() {
        return SeriesStatus.get(seriesStatusRaw());
    }

    /**
     * The actual status of the series
     *
     * @return the value as it was sent
     */
    public short seriesStatusRaw() {
        return (short) (buffer.getByte(offset + SERIES_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderbookId=").append(orderbookId());
        SuspensionIndicator suspensionIndicator = suspensionIndicator();
        if (suspensionIndicator == null) {
            builder.append(", suspensionIndicator=").append(suspensionIndicatorRaw());
        }
        else {
            builder.append(", suspensionIndicator=").append(suspensionIndicator.name());
        }
        SeriesStatus seriesStatus = seriesStatus();
        if (seriesStatus == null) {
            builder.append(", seriesStatus=").append(seriesStatusRaw());
        }
        else {
            builder.append(", seriesStatus=").append(seriesStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
