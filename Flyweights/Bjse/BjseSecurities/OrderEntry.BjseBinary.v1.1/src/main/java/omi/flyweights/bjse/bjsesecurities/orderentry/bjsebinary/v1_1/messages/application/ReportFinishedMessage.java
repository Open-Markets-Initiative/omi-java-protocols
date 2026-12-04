package omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application;

import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.enums.PlatformId;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.types.Codec;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.types.Flyweight;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.types.Message;

/**
 * Represents the ReportFinishedMessage message from the OrderEntry protocol.
 *
 * <p>
 * Sent by the trading gateway when every report of the trading day for a platform partition has been sent; its record number continues the numbering of the partition's reports.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ReportFinishedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Report Finished Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 14;

    /**
     * Where {@link #partitionNo()} starts, from the message's start.
     */
    public static final int PARTITION_NO_OFFSET = 0;

    /**
     * Where {@link #reportIndex()} starts, from the message's start.
     */
    public static final int REPORT_INDEX_OFFSET = 4;

    /**
     * Where {@link #platformId()} starts, from the message's start.
     */
    public static final int PLATFORM_ID_OFFSET = 12;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ReportFinishedMessage() {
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
     * Platform partition number
     *
     * @return the value
     */
    public int partitionNo() {
        return Codec.getIntBE(buffer, offset + PARTITION_NO_OFFSET);
    }

    /**
     * Report record number, continuing the numbering of the partition's reports
     *
     * @return the value
     */
    public long reportIndex() {
        return Codec.getLongBE(buffer, offset + REPORT_INDEX_OFFSET);
    }

    /**
     * Platform number
     *
     * @return the value, or null when the protocol declares none for {@link #platformIdRaw()}
     */
    public PlatformId platformId() {
        return PlatformId.get(platformIdRaw());
    }

    /**
     * Platform number
     *
     * @return the value as it was sent
     */
    public int platformIdRaw() {
        return Codec.getShortBE(buffer, offset + PLATFORM_ID_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("partitionNo=").append(partitionNo());
        builder.append(", reportIndex=").append(reportIndex());
        PlatformId platformId = platformId();
        if (platformId == null) {
            builder.append(", platformId=").append(platformIdRaw());
        }
        else {
            builder.append(", platformId=").append(platformId.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
