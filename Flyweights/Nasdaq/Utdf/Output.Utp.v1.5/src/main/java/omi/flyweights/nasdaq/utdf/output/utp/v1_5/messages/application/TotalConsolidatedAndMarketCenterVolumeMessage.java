package omi.flyweights.nasdaq.utdf.output.utp.v1_5.messages.application;

import omi.flyweights.nasdaq.utdf.output.utp.v1_5.enums.MarketCenterOriginatorId;
import omi.flyweights.nasdaq.utdf.output.utp.v1_5.enums.SubMarketCenterId;
import omi.flyweights.nasdaq.utdf.output.utp.v1_5.groups.MarketCenterVolumeAttachmentEntry;
import omi.flyweights.nasdaq.utdf.output.utp.v1_5.groups.MarketCenterVolumeAttachmentList;
import omi.flyweights.nasdaq.utdf.output.utp.v1_5.types.Codec;
import omi.flyweights.nasdaq.utdf.output.utp.v1_5.types.Flyweight;
import omi.flyweights.nasdaq.utdf.output.utp.v1_5.types.Message;

/**
 * Represents the TotalConsolidatedAndMarketCenterVolumeMessage message from the Output protocol.
 *
 * <p>
 * The Total Consolidated Market Center Volume message will be used to relay intraday values for the current total cumulative consolidated share volume and each active market center current cumulative volume activity as reported by all UTP participants in all NASDAQ issues
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TotalConsolidatedAndMarketCenterVolumeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Total Consolidated And Market Center Volume Message";

    /**
     * The least length of the message in bytes, with no Market Center Volume Attachment entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 36;

    /**
     * Where {@link #marketCenterOriginatorId()} starts, from the message's start.
     */
    public static final int MARKET_CENTER_ORIGINATOR_ID_OFFSET = 0;

    /**
     * Where {@link #subMarketCenterId()} starts, from the message's start.
     */
    public static final int SUB_MARKET_CENTER_ID_OFFSET = 1;

    /**
     * Where {@link #sipTimestamp()} starts, from the message's start.
     */
    public static final int SIP_TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #participantTimestamp()} starts, from the message's start.
     */
    public static final int PARTICIPANT_TIMESTAMP_OFFSET = 10;

    /**
     * Where {@link #participantToken()} starts, from the message's start.
     */
    public static final int PARTICIPANT_TOKEN_OFFSET = 18;

    /**
     * Where {@link #totalConsolidatedVolume()} starts, from the message's start.
     */
    public static final int TOTAL_CONSOLIDATED_VOLUME_OFFSET = 26;

    /**
     * The decimal places of {@link #totalConsolidatedVolume()}: its raw integer is the value times ten to this power.
     */
    public static final int TOTAL_CONSOLIDATED_VOLUME_DECIMALS = 6;

    /**
     * Where {@link #numberOfMarketCenterVolumes()} starts, from the message's start.
     */
    public static final int NUMBER_OF_MARKET_CENTER_VOLUMES_OFFSET = 34;

    /**
     * Where {@link #marketCenterVolumeAttachment()} starts, from the message's start.
     */
    public static final int MARKET_CENTER_VOLUME_ATTACHMENT_OFFSET = 36;

    private final MarketCenterVolumeAttachmentList marketCenterVolumeAttachmentList = new MarketCenterVolumeAttachmentList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TotalConsolidatedAndMarketCenterVolumeMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Market Center Volume Attachment entries as {@link #numberOfMarketCenterVolumes()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = MARKET_CENTER_VOLUME_ATTACHMENT_OFFSET + (long) numberOfMarketCenterVolumes() * MarketCenterVolumeAttachmentEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Market Center Originator ID
     *
     * @return the value, or null when the protocol declares none for {@link #marketCenterOriginatorIdRaw()}
     */
    public MarketCenterOriginatorId marketCenterOriginatorId() {
        return MarketCenterOriginatorId.get(marketCenterOriginatorIdRaw());
    }

    /**
     * Market Center Originator ID
     *
     * @return the value as it was sent
     */
    public char marketCenterOriginatorIdRaw() {
        return (char) (buffer.getByte(offset + MARKET_CENTER_ORIGINATOR_ID_OFFSET) & 0xFF);
    }

    /**
     * Sub Market Center ID
     *
     * @return the value, or null when the protocol declares none for {@link #subMarketCenterIdRaw()}
     */
    public SubMarketCenterId subMarketCenterId() {
        return SubMarketCenterId.get(subMarketCenterIdRaw());
    }

    /**
     * Sub Market Center ID
     *
     * @return the value as it was sent
     */
    public char subMarketCenterIdRaw() {
        return (char) (buffer.getByte(offset + SUB_MARKET_CENTER_ID_OFFSET) & 0xFF);
    }

    /**
     * SIP Timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sipTimestamp() {
        return Codec.getLongBE(buffer, offset + SIP_TIMESTAMP_OFFSET);
    }

    /**
     * Participant Timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long participantTimestamp() {
        return Codec.getLongBE(buffer, offset + PARTICIPANT_TIMESTAMP_OFFSET);
    }

    /**
     * Participant Token
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long participantToken() {
        return Codec.getLongBE(buffer, offset + PARTICIPANT_TOKEN_OFFSET);
    }

    /**
     * Total Consolidated Volume
     *
     * @return the raw integer, the value times ten to the power of TOTAL_CONSOLIDATED_VOLUME_DECIMALS
     */
    public long totalConsolidatedVolume() {
        return Codec.getLongBE(buffer, offset + TOTAL_CONSOLIDATED_VOLUME_OFFSET);
    }

    /**
     * Number of Market Center Volumes
     *
     * @return the value
     */
    public int numberOfMarketCenterVolumes() {
        return Codec.getShortBE(buffer, offset + NUMBER_OF_MARKET_CENTER_VOLUMES_OFFSET) & 0xFFFF;
    }

    /**
     * Market Center Volume Attachment
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfMarketCenterVolumes()} counts
     */
    public MarketCenterVolumeAttachmentList marketCenterVolumeAttachment() {
        return marketCenterVolumeAttachmentList.wrap(buffer, offset + MARKET_CENTER_VOLUME_ATTACHMENT_OFFSET, numberOfMarketCenterVolumes());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        MarketCenterOriginatorId marketCenterOriginatorId = marketCenterOriginatorId();
        if (marketCenterOriginatorId == null) {
            builder.append("marketCenterOriginatorId=").append(marketCenterOriginatorIdRaw());
        }
        else {
            builder.append("marketCenterOriginatorId=").append(marketCenterOriginatorId.name());
        }
        SubMarketCenterId subMarketCenterId = subMarketCenterId();
        if (subMarketCenterId == null) {
            builder.append(", subMarketCenterId=").append(subMarketCenterIdRaw());
        }
        else {
            builder.append(", subMarketCenterId=").append(subMarketCenterId.name());
        }
        builder.append(", sipTimestamp=").append(sipTimestamp());
        builder.append(", participantTimestamp=").append(participantTimestamp());
        builder.append(", participantToken=").append(Long.toUnsignedString(participantToken()));
        builder.append(", totalConsolidatedVolume=").append(Long.toUnsignedString(totalConsolidatedVolume()));
        builder.append(", numberOfMarketCenterVolumes=").append(numberOfMarketCenterVolumes());
        builder.append(", marketCenterVolumeAttachment=[");
        MarketCenterVolumeAttachmentList entries = marketCenterVolumeAttachment();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
